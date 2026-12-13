import type { Exercise, Id, Tempo, TemplateItem } from './app-data'
import { formatDecimal, parseNonNegative } from './decimal'

// Valeurs stockées telles qu'écrites dans la spec.
export const muscles = [
  'Pectoraux',
  'Dos',
  'Épaules',
  'Biceps',
  'Triceps',
  'Avant-bras',
  'Quadriceps',
  'Ischios',
  'Fessiers',
  'Mollets',
  'Abdos',
  'Lombaires',
  'Cardio',
  'Corps entier',
] as const

export const equipments = [
  'machine poulie',
  'poulie',
  'machine poids libre',
  'haltères',
  'barre libre',
  'barre guidée',
  'poids unique',
  'poids du corps',
  'banc',
] as const

export const brands = ['Technogym', 'Hammerstrenght'] as const

export const notationLabels = {
  weight_reps: 'Poids × reps',
  bodyweight_reps: 'Poids du corps ± charge × reps',
  duration: 'Durée',
  duration_weight: 'Durée + charge',
}

export const lateralityLabels = {
  bilateral: 'Bilatéral',
  unilateral: 'Unilatéral',
}

export const setTypeLabels = {
  normal: 'Normale',
  warmup: 'Échauffement',
  drop: 'Drop set',
  amrap: 'AMRAP',
  failure: 'Échec',
}

/** Lettre affichée sur le bouton du type de série. */
export const setTypeLetters: Record<keyof typeof setTypeLabels, string> = {
  normal: 'N',
  warmup: 'W',
  drop: 'D',
  amrap: 'A',
  failure: 'E',
}

export const tempoLabels: Record<keyof Tempo, string> = {
  eccentric: 'Excentrique',
  bottom: 'Pause en bas',
  concentric: 'Concentrique',
  top: 'Pause en haut',
}
export const tempoPhases = Object.keys(tempoLabels) as (keyof Tempo)[]

type Timing = { tempo: Tempo; restSec: number }

export const defaultTiming: Readonly<Timing> = {
  tempo: { eccentric: 4, bottom: 0, concentric: 2, top: 1 },
  restSec: 90,
}
export const defaultNotation: Exercise['notation'] = 'weight_reps'
export const defaultLaterality: Exercise['laterality'] = 'bilateral'

/** Tempo et repos tels que saisis. */
export type TimingText = { tempo: Record<keyof Tempo, string>; restSec: string }

export const timingText = ({ tempo, restSec }: Readonly<Timing>): TimingText => ({
  tempo: {
    eccentric: formatDecimal(tempo.eccentric),
    bottom: formatDecimal(tempo.bottom),
    concentric: formatDecimal(tempo.concentric),
    top: formatDecimal(tempo.top),
  },
  restSec: formatDecimal(restSec),
})

/** Un champ vide prend la valeur de repli. */
export function timingFrom(text: TimingText, fallback: Readonly<Timing>): Timing {
  const read = (value: string, other: number) => parseNonNegative(value) ?? other
  const tempo = { ...fallback.tempo }
  for (const phase of tempoPhases) tempo[phase] = read(text.tempo[phase], tempo[phase])
  return { tempo, restSec: read(text.restSec, fallback.restSec) }
}

/** Ligne de séance ajoutée pour un exercice : son tempo, son repos, 3 séries normales. */
export const templateItemFor = (exercise: Readonly<Timing> & { readonly id: Id }): TemplateItem => ({
  exerciseId: exercise.id,
  setTypes: ['normal', 'normal', 'normal'],
  tempo: { ...exercise.tempo },
  restSec: exercise.restSec,
})

export const templatesUsing = <T extends { readonly items: readonly { readonly exerciseId: Id }[] }>(
  templates: readonly T[],
  exerciseId: Id,
): T[] => templates.filter((t) => t.items.some((item) => item.exerciseId === exerciseId))
