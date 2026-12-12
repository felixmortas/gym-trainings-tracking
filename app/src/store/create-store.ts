import { computed, signal, type ReadonlySignal } from '@preact/signals'
import {
  emptyDocument,
  type AppData,
  type Exercise,
  type Feeling,
  type Id,
  type Side,
  type Template,
  type Values,
  type Workout,
  type WorkoutItem,
} from '../domain/app-data'
import { isValidValue, workoutFromTemplate } from '../domain/workout'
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

// Un côté d'une série d'un entraînement. side : 0 (seul ou gauche) ou 1 (droit).
export type SideRef = { workoutId: Id; itemId: Id; setId: Id; side: number }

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

  /** Modifie en direct l'entraînement, en cours ou terminé. Id inconnu : sans effet. */
  function changeWorkout(workoutId: Id, modify: (workout: Workout) => Workout) {
    const { current, workouts } = data.peek()
    if (current?.id === workoutId) change(() => ({ current: modify(current) }))
    else if (workouts.some((w) => w.id === workoutId))
      change(() => ({ workouts: workouts.map((w) => (w.id === workoutId ? modify(w) : w)) }))
  }

  const changeItem = (workoutId: Id, itemId: Id, modify: (item: WorkoutItem) => WorkoutItem) =>
    changeWorkout(workoutId, (workout) => ({
      ...workout,
      items: workout.items.map((item) => (item.id === itemId ? modify(item) : item)),
    }))

  const changeSide = (
    { workoutId, itemId, setId, side }: SideRef,
    modify: (current: Side, exercise: Exercise) => Side,
  ) =>
    changeItem(workoutId, itemId, (item) => ({
      ...item,
      sets: item.sets.map((set) =>
        set.id === setId
          ? {
              ...set,
              sides: set.sides.map((s, index) => (index === side ? modify(s, item.exercise) : s)),
            }
          : set,
      ),
    }))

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

    /**
     * Démarre la séance et retourne l'id de l'entraînement en cours.
     * S'il y en a déjà un, rien n'est créé : c'est son id qui est retourné.
     */
    startWorkout(templateId: Id): Id | undefined {
      if (readOnly.peek()) return
      const { current, templates, exercises, profile } = data.peek()
      if (current) return current.id
      const template = templates.find((t) => t.id === templateId)
      if (!template) return
      const workout = workoutFromTemplate(
        template,
        exercises,
        profile.bodyweightKg,
        Date.now(),
        () => crypto.randomUUID(),
      )
      change(() => ({ current: workout }))
      return workout.id
    },

    setLocation(workoutId: Id, location: string) {
      changeWorkout(workoutId, (workout) => ({ ...workout, location }))
    },

    /** null : efface la valeur. Une valeur interdite par la notation est ignorée. */
    setValue(ref: SideRef, field: keyof Values, value: number | null) {
      changeSide(ref, (side, exercise) => {
        if (value !== null && !isValidValue(exercise.notation, field, value)) return side
        const actual = { ...side.actual }
        if (value === null) delete actual[field]
        else actual[field] = value
        return { ...side, actual }
      })
    },

    setDone(ref: SideRef, done: boolean) {
      changeSide(ref, (side) => ({ ...side, done }))
    },

    /** Choisir à nouveau le même ressenti l'efface. */
    toggleFeeling(workoutId: Id, itemId: Id, feeling: Feeling) {
      changeItem(workoutId, itemId, ({ feeling: previous, ...item }) =>
        previous === feeling ? item : { ...item, feeling },
      )
    },

    finishWorkout(workoutId: Id) {
      const { current, workouts } = data.peek()
      if (current?.id !== workoutId) return
      const finished = { ...current, endedAt: Date.now() }
      change(() => ({ workouts: [...workouts, finished], current: null }))
    },

    abandonWorkout(workoutId: Id) {
      if (data.peek().current?.id === workoutId) change(() => ({ current: null }))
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
