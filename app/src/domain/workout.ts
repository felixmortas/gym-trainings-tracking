import type {
  Exercise,
  Id,
  SetType,
  Template,
  TemplateItem,
  Values,
  Workout,
  WorkoutItem,
  WorkoutSet,
} from './app-data'

export const locations = ['Fitnesspark Chelles', 'Fitnesspark Neuilly-Plaisance'] as const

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
  if (!/\d$/.test(trimmed)) return null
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
  sides: Array.from({ length: sideCount(laterality) }, () => ({ done: false, actual: {} })),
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
