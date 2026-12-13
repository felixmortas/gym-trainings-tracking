import { computed, signal, type ReadonlySignal } from '@preact/signals'
import {
  emptyDocument,
  type AppData,
  type Exercise,
  type Feeling,
  type Id,
  type SetType,
  type Side,
  type Tempo,
  type Template,
  type Values,
  type Workout,
  type WorkoutItem,
} from '../domain/app-data'
import { templateItemFor, tempoPhases } from '../domain/exercise'
import {
  emptySet,
  isValidValue,
  itemForecast,
  moveToDate,
  workoutFromTemplate,
  workoutItem,
} from '../domain/workout'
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

  const newId = () => crypto.randomUUID()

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

  /** null : efface la valeur. Une valeur interdite par la notation est ignorée. */
  const changeValue = (
    ref: SideRef,
    key: 'actual' | 'next',
    field: keyof Values,
    value: number | null,
  ) =>
    changeSide(ref, (side, exercise) => {
      if (value !== null && !isValidValue(exercise.notation, field, value)) return side
      const values = { ...side[key] }
      if (value === null) delete values[field]
      else values[field] = value
      return { ...side, [key]: values }
    })

  /** La liste complétée du lieu, sans espaces autour ; vide ou déjà connu : inchangée. */
  const withLocation = (locations: string[], name: string) =>
    name === '' || locations.includes(name) ? locations : [...locations, name]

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
        newId,
      )
      change(() => ({ current: workout }))
      return workout.id
    },

    setLocation(workoutId: Id, location: string) {
      changeWorkout(workoutId, (workout) => ({ ...workout, location }))
    },

    /** Saisie du lieu terminée : il rejoint la liste des lieux. */
    saveLocation(workoutId: Id) {
      const { current, workouts, locations } = data.peek()
      const workout = current?.id === workoutId ? current : workouts.find((w) => w.id === workoutId)
      if (!workout) return
      const name = workout.location.trim()
      if (name === workout.location && withLocation(locations, name) === locations) return
      changeWorkout(workoutId, (other) => ({ ...other, location: name }))
      change((document) => ({ locations: withLocation(document.locations, name) }))
    },

    /**
     * Renomme un lieu de la liste, et celui de l'entraînement en cours. Les entraînements
     * terminés ne changent pas. Nom vide ou déjà pris : rien.
     */
    renameLocation(from: string, to: string) {
      const name = to.trim()
      const { locations } = data.peek()
      if (name === '' || locations.includes(name) || !locations.includes(from)) return
      change((document) => ({
        locations: document.locations.map((other) => (other === from ? name : other)),
        current:
          document.current?.location === from
            ? { ...document.current, location: name }
            : document.current,
      }))
    },

    /** Retire un lieu de la liste, et de l'entraînement en cours. */
    deleteLocation(name: string) {
      change((document) => ({
        locations: document.locations.filter((other) => other !== name),
        current:
          document.current?.location === name
            ? { ...document.current, location: '' }
            : document.current,
      }))
    },

    /** Change le jour d'un entraînement terminé : même heure, même durée. */
    setWorkoutDate(workoutId: Id, day: string) {
      if (!data.peek().workouts.some((w) => w.id === workoutId)) return
      changeWorkout(workoutId, (workout) => {
        const startedAt = moveToDate(workout.startedAt, day)
        if (startedAt === null) return workout
        const endedAt = workout.endedAt! + startedAt - workout.startedAt
        return { ...workout, startedAt, endedAt }
      })
    },

    setValue(ref: SideRef, field: keyof Values, value: number | null) {
      changeValue(ref, 'actual', field, value)
    },

    /** Saisie de l'estimé : ce qui est prévu pour la fois suivante. */
    setEstimate(ref: SideRef, field: keyof Values, value: number | null) {
      changeValue(ref, 'next', field, value)
    },

    /**
     * Cocher copie le prévisionnel dans les champs vides et, pour l'entraînement en cours,
     * relance le minuteur. Décocher n'efface rien.
     */
    setDone(ref: SideRef, done: boolean) {
      changeWorkout(ref.workoutId, (workout) => {
        const item = workout.items.find((other) => other.id === ref.itemId)
        const setIndex = item?.sets.findIndex((set) => set.id === ref.setId) ?? -1
        const side = item?.sets[setIndex]?.sides[ref.side]
        if (!item || !side) return workout

        const forecast = done
          ? itemForecast(data.peek().workouts, workout, item)[setIndex][ref.side]
          : undefined
        const checked: Side = { ...side, done, actual: { ...forecast, ...side.actual } }
        const sets = item.sets.map((set, index) =>
          index === setIndex
            ? { ...set, sides: set.sides.map((s, i) => (i === ref.side ? checked : s)) }
            : set,
        )
        const armed = done && workout.endedAt === null
        return {
          ...workout,
          rest: armed ? { endsAt: Date.now() + item.exercise.restSec * 1000 } : workout.rest,
          items: workout.items.map((other) => (other === item ? { ...item, sets } : other)),
        }
      })
    },

    /** Choisir à nouveau le même ressenti l'efface. */
    toggleFeeling(workoutId: Id, itemId: Id, feeling: Feeling) {
      changeItem(workoutId, itemId, ({ feeling: previous, ...item }) =>
        previous === feeling ? item : { ...item, feeling },
      )
    },

    /** Ajoute l'exercice en dernier, avec 3 séries normales. Exercice inconnu : sans effet. */
    addExercise(workoutId: Id, exerciseId: Id) {
      const exercise = data.peek().exercises.find((e) => e.id === exerciseId)
      if (!exercise) return
      const added = workoutItem(exercise, templateItemFor(exercise), newId)
      changeWorkout(workoutId, (workout) => ({ ...workout, items: [...workout.items, added] }))
    },

    removeExercise(workoutId: Id, itemId: Id) {
      changeWorkout(workoutId, (workout) => ({
        ...workout,
        items: workout.items.filter((item) => item.id !== itemId),
      }))
    },

    /** Monte (-1) ou descend (1) d'un rang. Au bout de la liste : sans effet. */
    moveExercise(workoutId: Id, itemId: Id, offset: -1 | 1) {
      changeWorkout(workoutId, (workout) => {
        const from = workout.items.findIndex((item) => item.id === itemId)
        const to = from + offset
        if (from < 0 || to < 0 || to >= workout.items.length) return workout
        const items = [...workout.items]
        items[from] = workout.items[to]
        items[to] = workout.items[from]
        return { ...workout, items }
      })
    },

    addSet(workoutId: Id, itemId: Id) {
      changeItem(workoutId, itemId, (item) => ({
        ...item,
        sets: [...item.sets, emptySet('normal', item.exercise.laterality, newId)],
      }))
    },

    removeSet(workoutId: Id, itemId: Id, setId: Id) {
      changeItem(workoutId, itemId, (item) => ({
        ...item,
        sets: item.sets.filter((set) => set.id !== setId),
      }))
    },

    setSetType(workoutId: Id, itemId: Id, setId: Id, type: SetType) {
      changeItem(workoutId, itemId, (item) => ({
        ...item,
        sets: item.sets.map((set) => (set.id === setId ? { ...set, type } : set)),
      }))
    },

    /** Tempo et repos de cet entraînement seulement. Une durée négative est ignorée. */
    setTiming(workoutId: Id, itemId: Id, { tempo, restSec }: { tempo: Tempo; restSec: number }) {
      const durations = [restSec, ...tempoPhases.map((phase) => tempo[phase])]
      if (!durations.every((value) => Number.isFinite(value) && value >= 0)) return
      changeItem(workoutId, itemId, (item) => ({
        ...item,
        exercise: { ...item.exercise, tempo: { ...tempo }, restSec },
      }))
    },

    finishWorkout(workoutId: Id) {
      const { current, workouts } = data.peek()
      if (current?.id !== workoutId) return
      const location = current.location.trim()
      const finished = { ...current, location, endedAt: Date.now(), rest: null }
      change((document) => ({
        workouts: [...workouts, finished],
        current: null,
        locations: withLocation(document.locations, location),
      }))
    },

    abandonWorkout(workoutId: Id) {
      if (data.peek().current?.id === workoutId) change(() => ({ current: null }))
    },

    /** Supprime un entraînement terminé. */
    deleteWorkout(id: Id) {
      if (!data.peek().workouts.some((w) => w.id === id)) return
      change((current) => ({ workouts: current.workouts.filter((w) => w.id !== id) }))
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
