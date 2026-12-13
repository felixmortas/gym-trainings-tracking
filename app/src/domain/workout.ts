import type {
  Exercise,
  Feeling,
  Id,
  SetType,
  Side,
  Template,
  TemplateItem,
  Values,
  Workout,
  WorkoutItem,
  WorkoutSet,
} from './app-data'

/** Lieux d'un document neuf. */
export const defaultLocations = ['Fitnesspark Chelles', 'Fitnesspark Neuilly-Plaisance'] as const

/**
 * Même heure locale, au jour saisi (« AAAA-MM-JJ »). `null` : saisie vide, incomplète ou
 * impossible.
 */
export function moveToDate(instant: number, day: string): number | null {
  const match = /^(\d{4})-(\d{2})-(\d{2})$/.exec(day)
  if (!match) return null
  const [year, month, date] = match.slice(1).map(Number)
  if (year! < 2000) return null
  const moved = new Date(instant)
  moved.setFullYear(year!, month! - 1, date!)
  return moved.getDate() === date && moved.getMonth() === month! - 1 ? moved.getTime() : null
}

/** Jour local d'un instant, tel qu'un champ date l'attend. */
export function dateInputValue(instant: number): string {
  const day = new Date(instant)
  const two = (n: number) => String(n).padStart(2, '0')
  return `${day.getFullYear()}-${two(day.getMonth() + 1)}-${two(day.getDate())}`
}

export const feelingLabels = { easy: 'Facile', ok: 'OK', hard: 'Difficile' }

/** Gauche, droit : l'ordre des deux côtés d'un exercice unilatéral. */
export const sideLabels = ['G', 'D'] as const

export const sideCount = (laterality: Exercise['laterality']) =>
  laterality === 'unilateral' ? 2 : 1

export const valueLabels: Record<keyof Values, string> = {
  kg: 'kg',
  reps: 'Reps',
  durationSec: 'Durée (s)',
}
export const valueKeys = Object.keys(valueLabels) as (keyof Values)[]

/** Champs saisis pour chaque notation, dans l'ordre d'affichage. */
export const valueFields: Record<Exercise['notation'], readonly (keyof Values)[]> = {
  weight_reps: ['kg', 'reps'],
  bodyweight_reps: ['kg', 'reps'],
  duration: ['durationSec'],
  duration_weight: ['durationSec', 'kg'],
}

// Charge ajoutée au poids du corps : négative si l'exercice est assisté.
const isSigned = (notation: Exercise['notation'], field: keyof Values) =>
  notation === 'bodyweight_reps' && field === 'kg'

export function isValidValue(
  notation: Exercise['notation'],
  field: keyof Values,
  value: number,
): boolean {
  if (!Number.isFinite(value)) return false
  if (isSigned(notation, field)) return true
  return notation === 'duration_weight' && field === 'kg' ? value > 0 : value >= 0
}

/**
 * Saisie d'une valeur, virgule ou point. `null` : rien à enregistrer (vide, incomplet ou
 * pas encore permis) ; `undefined` : caractère invalide.
 */
export function readValue(
  notation: Exercise['notation'],
  field: keyof Values,
  text: string,
): number | null | undefined {
  const trimmed = text.trim()
  const unsigned = isSigned(notation, field) ? trimmed.replace(/^-/, '') : trimmed
  if (!/^(\d+([.,]\d*)?|[.,]\d*)?$/.test(unsigned)) return undefined
  // « 12, » vaut 12 : le séparateur final ne fait pas perdre la valeur.
  if (!/\d[.,]?$/.test(trimmed)) return null
  const value = Number(trimmed.replace(',', '.'))
  if (!Number.isFinite(value)) return undefined
  // `|| 0` : « -0 » s'enregistre 0.
  return isValidValue(notation, field, value) ? value || 0 : null
}

/** Série vide, à deux côtés si l'exercice est unilatéral. */
export const emptySet = (
  type: SetType,
  laterality: Exercise['laterality'],
  newId: () => Id,
): WorkoutSet => ({
  id: newId(),
  type,
  sides: Array.from({ length: sideCount(laterality) }, () => ({
    done: false,
    actual: {},
    next: {},
  })),
})

/** Ligne d'entraînement : copie de l'exercice, avec les séries, le tempo et le repos voulus. */
export function workoutItem(
  exercise: Exercise,
  { setTypes, tempo, restSec }: Omit<TemplateItem, 'exerciseId'>,
  newId: () => Id,
): WorkoutItem {
  return {
    id: newId(),
    exercise: { ...exercise, tempo: { ...tempo }, restSec },
    sets: setTypes.map((type) => emptySet(type, exercise.laterality, newId)),
  }
}

/**
 * Entraînement neuf, autonome : copie le nom de la séance, ses exercices (avec le tempo et le
 * repos de la séance) et le poids du corps.
 */
export function workoutFromTemplate(
  template: Template,
  exercises: readonly Exercise[],
  bodyweightKg: number | null,
  now: number,
  newId: () => Id,
): Workout {
  return {
    id: newId(),
    templateId: template.id,
    name: template.name,
    location: '',
    startedAt: now,
    endedAt: null,
    bodyweightKg,
    rest: null,
    items: template.items.flatMap((item) => {
      const exercise = exercises.find((e) => e.id === item.exerciseId)
      return exercise ? [workoutItem(exercise, item, newId)] : []
    }),
  }
}

/** Nombre de réalisations d'une séance et début de la dernière. */
export function templateHistory(
  workouts: readonly { readonly templateId: Id; readonly startedAt: number }[],
  templateId: Id,
) {
  const starts = workouts.filter((w) => w.templateId === templateId).map((w) => w.startedAt)
  return {
    count: starts.length,
    lastStartedAt: starts.length > 0 ? Math.max(...starts) : null,
  }
}

/** Durée écoulée : « 04:05 », puis « 1:04:05 » au-delà d'une heure. */
export function formatElapsed(ms: number): string {
  const total = Math.max(0, Math.floor(ms / 1000))
  const two = (n: number) => String(n).padStart(2, '0')
  const hours = Math.floor(total / 3600)
  const rest = `${two(Math.floor(total / 60) % 60)}:${two(total % 60)}`
  return hours > 0 ? `${hours}:${rest}` : rest
}

type ReadonlySide = {
  readonly done: boolean
  readonly actual: Readonly<Values>
  readonly next: Readonly<Values>
}

// Ce que le prévisionnel lit d'un entraînement.
type PastWorkout = {
  readonly startedAt: number
  readonly items: readonly {
    readonly id: Id
    readonly feeling?: Feeling
    readonly exercise: {
      readonly id: Id
      readonly notation: Exercise['notation']
      readonly laterality: Exercise['laterality']
    }
    readonly sets: readonly { readonly type: SetType; readonly sides: readonly ReadonlySide[] }[]
  }[]
}

/** L'estimé d'un côté : le réel, corrigé par ce qui a été saisi pour la fois suivante. */
export const estimateOf = (side: Pick<Side, 'actual' | 'next'> | ReadonlySide): Values => ({
  ...side.actual,
  ...side.next,
})

/** Séries d'un exercice sur tout un entraînement, avec leur rang dans leur type. */
function rankedSets(workout: PastWorkout, exerciseId: Id) {
  const counts: Partial<Record<SetType, number>> = {}
  return workout.items
    .filter((item) => item.exercise.id === exerciseId)
    .flatMap((item) =>
      item.sets.map((set) => {
        const rank = counts[set.type] ?? 0
        counts[set.type] = rank + 1
        return { item, set, rank }
      }),
    )
}

/**
 * La dernière fois d'une ligne d'entraînement : le dernier entraînement antérieur où
 * l'exercice a été réalisé hors échauffement. `sets` suit les séries de la ligne, puis leurs
 * côtés ; `undefined` : pas de côté réalisé qui corresponde.
 */
export function lastTime(
  history: readonly PastWorkout[],
  workout: PastWorkout,
  item: { readonly id: Id },
) {
  const own = workout.items.find((other) => other.id === item.id)
  if (!own) return
  const { id, notation, laterality } = own.exercise

  let source: PastWorkout | undefined
  for (const past of history) {
    if (past.startedAt >= workout.startedAt) continue
    if (source && past.startedAt <= source.startedAt) continue
    const performed = rankedSets(past, id).some(
      ({ set }) => set.type !== 'warmup' && set.sides.some((side) => side.done),
    )
    if (performed) source = past
  }
  if (!source) return

  const before = rankedSets(source, id)
  return {
    startedAt: source.startedAt,
    feeling: source.items.find((other) => other.exercise.id === id && other.feeling)?.feeling,
    sets: rankedSets(workout, id)
      .filter((ranked) => ranked.item === own)
      .map(({ set, rank }) => {
        const match = before.find((other) => other.set.type === set.type && other.rank === rank)
        const comparable =
          match?.item.exercise.notation === notation &&
          match.item.exercise.laterality === laterality
        return set.sides.map((_, index) => {
          const side = comparable ? match.set.sides[index] : undefined
          return side?.done ? side : undefined
        })
      }),
  }
}

/** Prévisionnel d'une ligne d'entraînement, par série puis par côté. */
export function itemForecast(
  history: readonly PastWorkout[],
  workout: PastWorkout,
  item: { readonly id: Id },
): (Values | undefined)[][] {
  const last = lastTime(history, workout, item)
  const sets = last?.sets ?? workout.items
    .find((other) => other.id === item.id)
    ?.sets.map((set) => set.sides.map(() => undefined))
  return (sets ?? []).map((sides) => sides.map((side) => side && estimateOf(side)))
}

/** Temps de pause restant : calculé depuis l'échéance, jamais négatif. */
export const restRemaining = (rest: { readonly endsAt: number }, now: number) =>
  Math.max(0, rest.endsAt - now)
