import type { Exercise, Feeling, Id, SetType, Values } from './app-data'
import { muscles } from './exercise'

type ReportedExercise = {
  readonly name: string
  readonly muscle: Exercise['muscle']
  readonly equipment?: string
  readonly notation: Exercise['notation']
  readonly laterality: Exercise['laterality']
}

// Ce que le compte-rendu lit d'un entraînement, et rien d'autre.
type ReportedWorkout = {
  readonly name: string
  readonly startedAt: number
  readonly endedAt: number | null
  readonly bodyweightKg: number | null
  readonly items: readonly {
    readonly id: Id
    readonly exercise: ReportedExercise
    readonly feeling?: Feeling
    readonly sets: readonly {
      readonly id: Id
      readonly type: SetType
      readonly sides: readonly { readonly done: boolean; readonly actual: Readonly<Values> }[]
    }[]
  }[]
}

/** Tonnage d'un côté réalisé, en kg. Valeur absente = 0. */
function sideMass(
  { notation, equipment, laterality }: ReportedExercise,
  { kg = 0, reps = 0 }: Readonly<Values>,
  bodyweightKg: number | null,
): number {
  // Deux haltères : `kg` est la charge d'un seul.
  const m = equipment === 'haltères' && laterality === 'bilateral' ? 2 : 1
  if (notation === 'weight_reps') return kg * reps * m
  if (notation === 'bodyweight_reps') return Math.max(0, (bodyweightKg ?? 0) + kg * m) * reps
  return 0
}

const sum = (values: number[]) => values.reduce((total, value) => total + value, 0)

/**
 * Compte-rendu d'un entraînement. L'échauffement est hors tonnage et hors compteurs, mais
 * reste dans le détail, qui ne montre que les côtés réalisés.
 */
export function workoutReport(workout: ReportedWorkout) {
  const items = workout.items.map((item) => {
    const sets = item.sets.map(({ id, type, sides }) => ({
      id,
      type,
      // index : gauche ou droit, conservé quand l'autre côté n'est pas réalisé.
      sides: sides.flatMap((side, index) =>
        side.done ? [{ index, values: side.actual }] : [],
      ),
    }))
    const counted = sets.filter((set) => set.type !== 'warmup')
    const performed = counted.filter((set) => set.sides.length > 0)
    return {
      id: item.id,
      exercise: item.exercise,
      feeling: item.feeling,
      totalSets: counted.length,
      doneSets: performed.length,
      massKg: sum(
        performed.flatMap((set) =>
          set.sides.map((side) => sideMass(item.exercise, side.values, workout.bodyweightKg)),
        ),
      ),
      sets: sets.filter((set) => set.sides.length > 0),
    }
  })

  return {
    name: workout.name,
    startedAt: workout.startedAt,
    durationMs: (workout.endedAt ?? workout.startedAt) - workout.startedAt,
    massKg: sum(items.map((item) => item.massKg)),
    exercises: { done: items.filter((item) => item.doneSets > 0).length, total: items.length },
    sets: {
      done: sum(items.map((item) => item.doneSets)),
      total: sum(items.map((item) => item.totalSets)),
    },
    muscles: muscles.flatMap((muscle) => {
      const sets = sum(
        items.filter((item) => item.exercise.muscle === muscle).map((item) => item.doneSets),
      )
      return sets > 0 ? [{ muscle, sets }] : []
    }),
    // Un échauffement seul suffit à figurer dans le détail.
    details: items.filter((item) => item.sets.length > 0),
  }
}
