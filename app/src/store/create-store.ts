import { computed, signal, type ReadonlySignal } from '@preact/signals'
import {
  emptyDocument,
  type AppData,
  type Exercise,
  type Id,
  type Template,
} from '../domain/app-data'
import {
  currentVersion,
  migrations as appMigrations,
  parseDocument,
  type Migration,
  type ParsedDocument,
} from './parse-document'

export const storageKey = 'epilog'
export const backupKey = 'epilog.backup'

// Les textes d'abord : `string & {}` passerait sinon pour un objet.
export type DeepReadonly<T> = T extends string
  ? T
  : T extends object
    ? { readonly [K in keyof T]: DeepReadonly<T[K]> }
    : T

export type StoreError = 'unreadable' | 'newer' | 'write'
export type ValidDocument = Extract<ParsedDocument, { ok: true }>

// Sans id : création.
export type ExerciseInput = DeepReadonly<Omit<Exercise, 'id'> & { id?: Id }>
export type TemplateInput = DeepReadonly<Omit<Template, 'id'> & { id?: Id }>

const upsert = <T extends { id: Id }>(list: T[], item: T): T[] =>
  list.some((other) => other.id === item.id)
    ? list.map((other) => (other.id === item.id ? item : other))
    : [...list, item]

export function createStore(
  storage: Pick<Storage, 'getItem' | 'setItem'>,
  migrations: Migration[] = appMigrations,
) {
  const data = signal<AppData>(emptyDocument(currentVersion(migrations)))
  const loadError = signal<'unreadable' | 'newer' | null>(null)
  const writeFailed = signal(false)
  const readOnly = computed(() => loadError.value !== null)
  const error = computed<StoreError | null>(
    () => loadError.value ?? (writeFailed.value ? 'write' : null),
  )
  // Contenu stocké que l'on n'a pas su lire, gardé pour l'export brut.
  let raw = ''
  let pendingBackup: string | null = null

  function reload() {
    let text: string | null
    try {
      text = storage.getItem(storageKey)
    } catch {
      raw = ''
      loadError.value = 'unreadable'
      return
    }
    const parsed: ParsedDocument =
      text === null
        ? { ok: true, data: emptyDocument(currentVersion(migrations)), backup: null }
        : parseDocument(text, migrations)
    if (parsed.ok) {
      data.value = parsed.data
      pendingBackup = parsed.backup
      loadError.value = null
    } else {
      raw = text!
      loadError.value = parsed.reason
    }
  }

  function save() {
    try {
      if (pendingBackup !== null) storage.setItem(backupKey, pendingBackup)
      storage.setItem(storageKey, JSON.stringify(data.peek()))
      pendingBackup = null
      writeFailed.value = false
    } catch {
      writeFailed.value = true
    }
  }

  /** Toute modification passe par ici : sans effet en lecture seule, sinon enregistrée. */
  function change(modify: (current: AppData) => Partial<AppData>) {
    if (readOnly.peek()) return false
    const current = data.peek()
    data.value = { ...current, ...modify(current) }
    save()
    return true
  }

  reload()

  return {
    data: data as ReadonlySignal<DeepReadonly<AppData>>,
    error,
    readOnly,
    reload,

    setBodyweight(bodyweightKg: number | null) {
      change((current) => ({ profile: { ...current.profile, bodyweightKg } }))
    },

    /** Crée ou remplace un exercice et retourne son id. Sans nom : rien. */
    saveExercise(input: ExerciseInput): Id | undefined {
      const name = input.name.trim()
      if (name === '') return
      const exercise: Exercise = {
        id: input.id ?? crypto.randomUUID(),
        name,
        muscle: input.muscle,
        notation: input.notation,
        laterality: input.laterality,
        tempo: { ...input.tempo },
        restSec: input.restSec,
      }
      for (const key of ['equipment', 'brand', 'instructions'] as const) {
        const value = input[key]?.trim()
        if (value) exercise[key] = value
      }
      const saved = change((current) => ({ exercises: upsert(current.exercises, exercise) }))
      return saved ? exercise.id : undefined
    },

    /** Supprime l'exercice et le retire des séances, qui sont conservées. */
    deleteExercise(id: Id) {
      change((current) => ({
        exercises: current.exercises.filter((e) => e.id !== id),
        templates: current.templates.map((t) => ({
          ...t,
          items: t.items.filter((item) => item.exerciseId !== id),
        })),
      }))
    },

    /** Crée ou remplace une séance et retourne son id. Sans nom : rien. */
    saveTemplate(input: TemplateInput): Id | undefined {
      const name = input.name.trim()
      if (name === '') return
      const id = input.id ?? crypto.randomUUID()
      const saved = change((current) => {
        // Un exercice supprimé entre-temps (autre fenêtre) est écarté.
        const known = new Set(current.exercises.map((e) => e.id))
        const items = input.items
          .filter((item) => known.has(item.exerciseId))
          .map((item) => ({ ...item, setTypes: [...item.setTypes], tempo: { ...item.tempo } }))
        return { templates: upsert(current.templates, { id, name, items }) }
      })
      return saved ? id : undefined
    },

    deleteTemplate(id: Id) {
      change((current) => ({ templates: current.templates.filter((t) => t.id !== id) }))
    },

    /** Vérifie un fichier à importer, sans rien modifier. */
    parse: (text: string) => parseDocument(text, migrations),

    /** Import confirmé : remplace tout et lève la lecture seule. */
    replace(document: ValidDocument) {
      data.value = document.data
      pendingBackup = document.backup
      loadError.value = null
      save()
    },

    exportText: () => (readOnly.peek() ? raw : JSON.stringify(data.peek(), null, 2)),
  }
}
