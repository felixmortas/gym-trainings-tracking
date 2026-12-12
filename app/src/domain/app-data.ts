import type { brands, equipments, muscles, notationLabels, lateralityLabels, setTypeLabels } from './exercise'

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

export type AppData = {
  schemaVersion: number
  profile: { bodyweightKg: number | null }
  exercises: Exercise[]
  templates: Template[]
}

export const emptyDocument = (schemaVersion: number): AppData => ({
  schemaVersion,
  profile: { bodyweightKg: null },
  exercises: [],
  templates: [],
})
