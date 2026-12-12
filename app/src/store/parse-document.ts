import type { AppData, Exercise, Tempo, Template, TemplateItem } from '../domain/app-data'
import {
  lateralityLabels,
  muscles,
  notationLabels,
  setTypeLabels,
  tempoPhases,
} from '../domain/exercise'

type Json = Record<string, unknown>
export type Migration = (document: Json) => Json

// migrations[n] fait passer de la version n + 1 à la version n + 2.
export const migrations: Migration[] = [
  (document) => ({ ...document, exercises: [], templates: [] }),
]

export const currentVersion = (list: Migration[]) => 1 + list.length

export type ParsedDocument =
  // backup : texte d'origine à copier avant d'écrire, si le document a été migré.
  | { ok: true; data: AppData; backup: string | null }
  | { ok: false; reason: 'unreadable' | 'newer' }

const unreadable: ParsedDocument = { ok: false, reason: 'unreadable' }

const isObject = (value: unknown): value is Json =>
  typeof value === 'object' && value !== null && !Array.isArray(value)

// Les lecteurs lèvent une erreur sur toute forme inattendue : parseDocument répond « illisible ».
function check(condition: boolean): asserts condition {
  if (!condition) throw new Error('forme invalide')
}

function object(value: unknown): Json {
  check(isObject(value))
  return value
}

function array(value: unknown): unknown[] {
  check(Array.isArray(value))
  return value
}

function text(value: unknown): string {
  check(typeof value === 'string' && value.trim() !== '')
  return value
}

function amount(value: unknown): number {
  check(typeof value === 'number' && Number.isFinite(value) && value >= 0)
  return value
}

function oneOf<T extends string>(values: readonly T[], value: unknown): T {
  check(values.includes(value as T))
  return value as T
}

const keys = <K extends string>(record: Record<K, unknown>) => Object.keys(record) as K[]

function tempo(value: unknown): Tempo {
  const source = object(value)
  return Object.fromEntries(tempoPhases.map((phase) => [phase, amount(source[phase])])) as Tempo
}

function uniqueIds<T extends { id: string }>(list: T[]): T[] {
  check(new Set(list.map((item) => item.id)).size === list.length)
  return list
}

function exercise(value: unknown): Exercise {
  const source = object(value)
  const result: Exercise = {
    id: text(source.id),
    name: text(source.name),
    muscle: oneOf(muscles, source.muscle),
    notation: oneOf(keys(notationLabels), source.notation),
    laterality: oneOf(keys(lateralityLabels), source.laterality),
    tempo: tempo(source.tempo),
    restSec: amount(source.restSec),
  }
  for (const key of ['equipment', 'brand', 'instructions'] as const)
    if (source[key] !== undefined) result[key] = text(source[key])
  return result
}

function templateItem(value: unknown, exerciseIds: Set<string>): TemplateItem {
  const source = object(value)
  const exerciseId = text(source.exerciseId)
  check(exerciseIds.has(exerciseId))
  return {
    exerciseId,
    setTypes: array(source.setTypes).map((type) => oneOf(keys(setTypeLabels), type)),
    tempo: tempo(source.tempo),
    restSec: amount(source.restSec),
  }
}

function template(value: unknown, exerciseIds: Set<string>): Template {
  const source = object(value)
  return {
    id: text(source.id),
    name: text(source.name),
    items: array(source.items).map((item) => templateItem(item, exerciseIds)),
  }
}

export function parseDocument(content: string, list: Migration[] = migrations): ParsedDocument {
  try {
    let document: unknown = JSON.parse(content)
    if (!isObject(document)) return unreadable

    const version = document.schemaVersion
    if (typeof version !== 'number' || !Number.isInteger(version) || version < 1) return unreadable
    const target = currentVersion(list)
    if (version > target) return { ok: false, reason: 'newer' }

    for (const migrate of list.slice(version - 1)) document = migrate(document as Json)

    const profile = (document as Json).profile
    if (!isObject(profile)) return unreadable
    const { bodyweightKg } = profile
    if (
      bodyweightKg !== null &&
      !(typeof bodyweightKg === 'number' && Number.isFinite(bodyweightKg) && bodyweightKg > 0)
    )
      return unreadable

    const exercises = uniqueIds(array((document as Json).exercises).map(exercise))
    const exerciseIds = new Set(exercises.map((e) => e.id))
    const templates = uniqueIds(
      array((document as Json).templates).map((value) => template(value, exerciseIds)),
    )

    return {
      ok: true,
      data: { schemaVersion: target, profile: { bodyweightKg }, exercises, templates },
      backup: version < target ? content : null,
    }
  } catch {
    return unreadable
  }
}
