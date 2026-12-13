import type { brands, equipments, muscles, notationLabels, lateralityLabels, setTypeLabels } from './exercise'
import { defaultLocations, type feelingLabels } from './workout'

export type Id = string
export type Muscle = (typeof muscles)[number]
export type SetType = keyof typeof setTypeLabels
export type Tempo = { eccentric: number; bottom: number; concentric: number; top: number }

export type Exercise = {
  id: Id
  name: string
  muscle: Muscle
  // Valeur de la liste ou texte libre.
  equipment?: (typeof equipments)[number] | (string & {})
  brand?: (typeof brands)[number] | (string & {})
  instructions?: string
  notation: keyof typeof notationLabels
  laterality: keyof typeof lateralityLabels
  tempo: Tempo
  restSec: number
}

export type TemplateItem = { exerciseId: Id; setTypes: SetType[]; tempo: Tempo; restSec: number }
export type Template = { id: Id; name: string; items: TemplateItem[] }

export type Feeling = keyof typeof feelingLabels
// Propriété absente : rien de saisi.
export type Values = { kg?: number; reps?: number; durationSec?: number }
export type Side = { done: boolean; actual: Values; next: Values } // next : seulement ce qui est saisi
export type WorkoutSet = { id: Id; type: SetType; sides: Side[] } // 1 côté, ou [gauche, droit]
export type WorkoutItem = {
  id: Id
  exercise: Exercise // copie ; exercise.id relie à l'historique
  feeling?: Feeling
  sets: WorkoutSet[]
}
export type Workout = {
  id: Id
  templateId: Id
  name: string
  location: string // "" = non choisi
  startedAt: number
  endedAt: number | null
  bodyweightKg: number | null
  rest: { endsAt: number } | null // minuteur de pause
  items: WorkoutItem[] // l'ordre du tableau est l'ordre affiché
}

export type AppData = {
  schemaVersion: number
  profile: { bodyweightKg: number | null }
  exercises: Exercise[]
  templates: Template[]
  workouts: Workout[] // entraînements terminés
  current: Workout | null // entraînement en cours, endedAt = null
  locations: string[] // lieux proposés, modifiables depuis le Profil
}

export const emptyDocument = (schemaVersion: number): AppData => ({
  schemaVersion,
  profile: { bodyweightKg: null },
  exercises: [],
  templates: [],
  workouts: [],
  current: null,
  locations: [...defaultLocations],
})
