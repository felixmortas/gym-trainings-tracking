import type {
  AppData,
  Exercise,
  Side,
  Tempo,
  Template,
  TemplateItem,
  Values,
  Workout,
  WorkoutItem,
  WorkoutSet,
} from '../domain/app-data'
import {
  lateralityLabels,
  muscles,
  notationLabels,
  setTypeLabels,
  tempoPhases,
} from '../domain/exercise'
import {
  defaultLocations,
  feelingLabels,
  isValidValue,
  sideCount,
  valueKeys,
} from '../domain/workout'

type Json = Record<string, unknown>
export type Migration = (document: Json) => Json

// migrations[n] fait passer de la version n + 1 à la version n + 2.
export const migrations: Migration[] = [
  (document) => ({ ...document, exercises: [], templates: [] }),
  (document) => ({ ...document, workouts: [], current: null }),
  addRestAndEstimates,
  addLocations,
]

// Version 4 : le minuteur (`rest`) et la saisie de l'estimé (`next`), vides.
function addRestAndEstimates(document: Json): Json {
  const upgrade = (value: unknown) => {
    const source = object(value)
    const items = array(source.items).map((entry) => {
      const item = object(entry)
      const sets = array(item.sets).map((other) => {
        const set = object(other)
        return { ...set, sides: array(set.sides).map((side) => ({ ...object(side), next: {} })) }
      })
      return { ...item, sets }
    })
    return { ...source, rest: null, items }
  }
  return {
    ...document,
    workouts: array(document.workouts).map(upgrade),
    current: document.current === null ? null : upgrade(document.current),
  }
}

// Version 5 : la liste des lieux, avec ceux déjà saisis dans les entraînements.
function addLocations(document: Json): Json {
  const workouts = [...array(document.workouts), ...(document.current ? [document.current] : [])]
  const used = workouts.map((value) => {
    const { location } = object(value)
    check(typeof location === 'string')
    return location.trim()
  })
  const locations = [...new Set([...defaultLocations, ...used.filter((name) => name !== '')])]
  return { ...document, locations }
}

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

// Poids du corps : null tant qu'il n'est pas renseigné.
function bodyweight(value: unknown): number | null {
  if (value === null) return null
  check(amount(value) > 0)
  return value as number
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

function values(value: unknown, notation: Exercise['notation']): Values {
  const source = object(value)
  const result: Values = {}
  for (const key of valueKeys) {
    const entry = source[key]
    if (entry === undefined) continue
    check(typeof entry === 'number' && isValidValue(notation, key, entry))
    result[key] = entry
  }
  return result
}

function side(value: unknown, notation: Exercise['notation']): Side {
  const source = object(value)
  check(typeof source.done === 'boolean')
  return {
    done: source.done,
    actual: values(source.actual, notation),
    next: values(source.next, notation),
  }
}

function workoutSet(value: unknown, of: Exercise): WorkoutSet {
  const source = object(value)
  const sides = array(source.sides).map((entry) => side(entry, of.notation))
  check(sides.length === sideCount(of.laterality))
  return { id: text(source.id), type: oneOf(keys(setTypeLabels), source.type), sides }
}

function workoutItem(value: unknown): WorkoutItem {
  const source = object(value)
  const copy = exercise(source.exercise)
  const result: WorkoutItem = {
    id: text(source.id),
    exercise: copy,
    sets: uniqueIds(array(source.sets).map((set) => workoutSet(set, copy))),
  }
  if (source.feeling !== undefined) result.feeling = oneOf(keys(feelingLabels), source.feeling)
  return result
}

// La séance et les exercices d'origine peuvent avoir disparu : rien n'est recoupé avec eux.
function workout(value: unknown): Workout {
  const source = object(value)
  const { location, endedAt, rest } = source
  check(typeof location === 'string')
  return {
    id: text(source.id),
    templateId: text(source.templateId),
    name: text(source.name),
    location,
    startedAt: amount(source.startedAt),
    endedAt: endedAt === null ? null : amount(endedAt),
    bodyweightKg: bodyweight(source.bodyweightKg),
    rest: rest === null ? null : { endsAt: amount(object(rest).endsAt) },
    items: uniqueIds(array(source.items).map(workoutItem)),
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
    const bodyweightKg = bodyweight(profile.bodyweightKg)

    const exercises = uniqueIds(array((document as Json).exercises).map(exercise))
    const exerciseIds = new Set(exercises.map((e) => e.id))
    const templates = uniqueIds(
      array((document as Json).templates).map((value) => template(value, exerciseIds)),
    )

    const workouts = array((document as Json).workouts).map(workout)
    check(workouts.every((w) => w.endedAt !== null))
    const running = (document as Json).current
    const current = running === null ? null : workout(running)
    check(current === null || current.endedAt === null)
    uniqueIds(current ? [...workouts, current] : workouts)

    const locations = array((document as Json).locations).map(text)
    check(new Set(locations).size === locations.length)

    return {
      ok: true,
      data: {
        schemaVersion: target,
        profile: { bodyweightKg },
        exercises,
        templates,
        workouts,
        current,
        locations,
      },
      backup: version < target ? content : null,
    }
  } catch {
    return unreadable
  }
}
