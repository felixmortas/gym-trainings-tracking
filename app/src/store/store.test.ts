import { afterEach, expect, test, vi } from 'vitest'
import { workoutReport } from '../domain/report'
import { defaultLocations } from '../domain/workout'
import {
  backupKey,
  createStore,
  storageKey,
  type ExerciseInput,
  type TemplateInput,
} from './create-store'
import { migrations, type Migration } from './parse-document'

function fakeStorage(initial: Record<string, string> = {}) {
  const items = new Map(Object.entries(initial))
  const refused = new Set<string>()
  return {
    items,
    refused,
    getItem: (key: string) => items.get(key) ?? null,
    setItem(key: string, value: string) {
      if (refused.has(key)) throw new Error('quota')
      items.set(key, value)
    },
  }
}

const json = (bodyweightKg: number | null, schemaVersion = 5) =>
  JSON.stringify({
    schemaVersion,
    profile: { bodyweightKg },
    exercises: [],
    templates: [],
    workouts: [],
    current: null,
    locations: [...defaultLocations],
  })

const jsonV1 = (bodyweightKg: number) =>
  JSON.stringify({ schemaVersion: 1, profile: { bodyweightKg } })

// Une version de plus que l'app, pour éprouver le mécanisme de migration.
const addNothing: Migration[] = [...migrations, (document) => document]

function importText(store: ReturnType<typeof createStore>, text: string) {
  const parsed = store.parse(text)
  if (parsed.ok) store.replace(parsed)
  return parsed
}

test('premier lancement : document vide, rien n’est écrit', () => {
  const storage = fakeStorage()
  const store = createStore(storage)
  expect(store.data.value).toEqual(JSON.parse(json(null)))
  expect(store.error.value).toBeNull()
  expect(storage.items.size).toBe(0)
})

test('le poids est enregistré et relu', () => {
  const storage = fakeStorage()
  createStore(storage).setBodyweight(72.5)
  expect(storage.items.get(storageKey)).toBe(json(72.5))
  expect(createStore(storage).data.value.profile.bodyweightKg).toBe(72.5)
  createStore(storage).setBodyweight(null)
  expect(storage.items.get(storageKey)).toBe(json(null))
})

test('les champs inconnus sont écartés', () => {
  const text = JSON.stringify({
    ...JSON.parse(json(70)),
    profile: { bodyweightKg: 70, x: 1 },
    y: 2,
  })
  const store = createStore(fakeStorage({ [storageKey]: text }))
  expect(JSON.parse(store.exportText())).toEqual(JSON.parse(json(70)))
})

test.each([
  ['{', 'unreadable'],
  ['null', 'unreadable'],
  ['{"schemaVersion":1}', 'unreadable'],
  ['{"schemaVersion":3,"profile":{"bodyweightKg":70}}', 'unreadable'],
  ['{"schemaVersion":3,"profile":{"bodyweightKg":70},"exercises":[],"templates":[]}', 'unreadable'],
  ['{"profile":{"bodyweightKg":70}}', 'unreadable'],
  [json(70, 0), 'unreadable'],
  [json(70, 1.5), 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":0}}', 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":"72"}}', 'unreadable'],
  [json(70, 6), 'newer'],
])('stockage %s : lecture seule, aucune écriture', (text, reason) => {
  const storage = fakeStorage({ [storageKey]: text })
  const store = createStore(storage)
  store.setBodyweight(80)
  expect(store.readOnly.value).toBe(true)
  expect(store.error.value).toBe(reason)
  expect(store.exportText()).toBe(text)
  expect([...storage.items]).toEqual([[storageKey, text]])
})

test('écriture refusée : modification gardée, erreur jusqu’à une écriture réussie', () => {
  const storage = fakeStorage()
  const store = createStore(storage)
  storage.refused.add(storageKey)
  store.setBodyweight(80)
  expect(store.data.value.profile.bodyweightKg).toBe(80)
  expect(store.error.value).toBe('write')

  // Un rechargement venu d'une autre fenêtre ne masque pas l'erreur.
  storage.items.set(storageKey, json(75))
  store.reload()
  expect(store.data.value.profile.bodyweightKg).toBe(75)
  expect(store.error.value).toBe('write')

  storage.refused.clear()
  store.setBodyweight(81)
  expect(store.error.value).toBeNull()
})

test('autre fenêtre : rechargement, puis lecture seule si le contenu est cassé', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage)
  storage.items.set(storageKey, json(71))
  store.reload()
  expect(store.data.value.profile.bodyweightKg).toBe(71)
  storage.items.set(storageKey, '{')
  store.reload()
  expect(store.readOnly.value).toBe(true)
  expect(store.exportText()).toBe('{')
})

test('migrations : appliquées dans l’ordre, à partir de la version du document', () => {
  const change = (f: (kg: number) => number): Migration => (document) => ({
    ...document,
    profile: { bodyweightKg: f((document.profile as { bodyweightKg: number }).bodyweightKg) },
  })
  const list = [...migrations, change((kg) => kg + 1), change((kg) => kg * 2)]
  const load = (version: number) =>
    createStore(fakeStorage({ [storageKey]: json(70, version) }), list).data.value
  expect(load(5).profile.bodyweightKg).toBe(142)
  expect(load(6).profile.bodyweightKg).toBe(140)
  expect(load(7).profile.bodyweightKg).toBe(70)
})

test('document ancien : copié dans la sauvegarde avant la première écriture', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage, addNothing)
  expect(store.data.value.schemaVersion).toBe(6)
  expect([...storage.items]).toEqual([[storageKey, json(70)]])
  store.setBodyweight(71)
  expect(storage.items.get(backupKey)).toBe(json(70))
  expect(storage.items.get(storageKey)).toBe(json(71, 6))
})

test('document ancien : copie refusée, rien n’est écrit', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  storage.refused.add(backupKey)
  const store = createStore(storage, addNothing)
  store.setBodyweight(71)
  store.setBodyweight(72)
  expect([...storage.items]).toEqual([[storageKey, json(70)]])
  expect(store.data.value.profile.bodyweightKg).toBe(72)
  expect(store.error.value).toBe('write')
})

test('import valide : remplace tout et lève la lecture seule', () => {
  const storage = fakeStorage({ [storageKey]: '{' })
  const store = createStore(storage)
  importText(store, json(65))
  expect(store.readOnly.value).toBe(false)
  expect(store.error.value).toBeNull()
  expect(storage.items.get(storageKey)).toBe(json(65))
})

test('import d’un fichier ancien : migré, texte d’origine copié', () => {
  const storage = fakeStorage()
  importText(createStore(storage, addNothing), json(65))
  expect(storage.items.get(backupKey)).toBe(json(65))
  expect(storage.items.get(storageKey)).toBe(json(65, 6))
})

test('import vérifié mais non confirmé, ou invalide : rien ne change', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage)
  expect(store.parse(json(65)).ok).toBe(true)
  expect(importText(store, 'abc')).toEqual({ ok: false, reason: 'unreadable' })
  expect(importText(store, json(65, 9))).toEqual({ ok: false, reason: 'newer' })
  expect(store.data.value.profile.bodyweightKg).toBe(70)
  expect(storage.items.get(storageKey)).toBe(json(70))
})

// Export produit par la version 1.2 de l'application, tel quel.
const export12 = `{
  "schemaVersion": 1,
  "profile": {
    "bodyweightKg": 72.5
  }
}`

test('données 1.2 : poids conservé, listes vides, original copié avant l’écriture', () => {
  const storage = fakeStorage({ [storageKey]: export12 })
  const store = createStore(storage)
  expect(store.data.value).toEqual(JSON.parse(json(72.5)))
  expect([...storage.items]).toEqual([[storageKey, export12]])
  store.setBodyweight(73)
  expect(storage.items.get(backupKey)).toBe(export12)
  expect(storage.items.get(storageKey)).toBe(json(73))
})

test('export 1.2 importé : migré, original copié', () => {
  const storage = fakeStorage()
  importText(createStore(storage), export12)
  expect(storage.items.get(backupKey)).toBe(export12)
  expect(storage.items.get(storageKey)).toBe(json(72.5))
})

test('données 1.2, copie refusée : rien n’est écrit', () => {
  const storage = fakeStorage({ [storageKey]: jsonV1(70) })
  storage.refused.add(backupKey)
  const store = createStore(storage)
  store.saveExercise(press)
  expect([...storage.items]).toEqual([[storageKey, jsonV1(70)]])
  expect(store.error.value).toBe('write')
})

const press: ExerciseInput = {
  name: 'Développé couché',
  muscle: 'Pectoraux',
  notation: 'weight_reps',
  laterality: 'bilateral',
  tempo: { eccentric: 3, bottom: 1, concentric: 1, top: 0 },
  restSec: 120,
}

const item = (exerciseId: string): TemplateInput['items'][number] => ({
  exerciseId,
  setTypes: ['warmup', 'normal', 'failure'],
  tempo: { eccentric: 4, bottom: 0, concentric: 2, top: 1 },
  restSec: 60,
})

function withTemplate() {
  const storage = fakeStorage()
  const store = createStore(storage)
  const pressId = store.saveExercise(press)!
  const rowId = store.saveExercise({ ...press, name: 'Rowing', muscle: 'Dos' })!
  const templateId = store.saveTemplate({ name: 'Haut', items: [item(pressId), item(rowId)] })!
  return { storage, store, pressId, rowId, templateId }
}

test('exercice et séance enregistrés puis relus à l’identique', () => {
  const { storage, store } = withTemplate()
  const optional = {
    equipment: 'Kettlebell',
    brand: 'Technogym',
    instructions: 'Coudes rentrés\nPieds au sol',
  }
  store.saveExercise({ ...press, ...optional })
  expect(store.data.value.exercises.at(-1)).toMatchObject(optional)
  expect(createStore(storage).data.value).toEqual(store.data.value)
  expect(createStore(storage).readOnly.value).toBe(false)
})

test('nom vide : rien ; champs facultatifs vides : propriétés absentes', () => {
  const store = createStore(fakeStorage())
  expect(store.saveExercise({ ...press, name: '  ' })).toBeUndefined()
  expect(store.saveTemplate({ name: ' ', items: [] })).toBeUndefined()
  const id = store.saveExercise({ ...press, equipment: ' ', brand: '', instructions: '\n' })
  expect(store.data.value.exercises).toEqual([{ ...press, id }])
  expect(store.data.value.templates).toEqual([])
})

test('modifier un exercice : la séance garde ses tempo et repos', () => {
  const { store, pressId } = withTemplate()
  const before = store.data.value.templates
  store.saveExercise({ ...press, id: pressId, name: 'Développé', restSec: 10 })
  expect(store.data.value.exercises.map((e) => e.name)).toEqual(['Développé', 'Rowing'])
  expect(store.data.value.templates).toEqual(before)
})

test('supprimer un exercice le retire des séances, conservées', () => {
  const { store, pressId, rowId } = withTemplate()
  store.saveTemplate({ name: 'Pecs', items: [item(pressId), item(pressId)] })
  store.deleteExercise(pressId)
  expect(store.data.value.exercises.map((e) => e.id)).toEqual([rowId])
  expect(store.data.value.templates.map((t) => t.items)).toEqual([[item(rowId)], []])
})

test('séance : remplacée par son id, exercices disparus écartés, supprimée', () => {
  const { store, pressId, templateId } = withTemplate()
  store.saveTemplate({ id: templateId, name: 'Bas', items: [item('disparu'), item(pressId)] })
  expect(store.data.value.templates).toEqual([
    { id: templateId, name: 'Bas', items: [item(pressId)] },
  ])
  store.deleteTemplate(templateId)
  expect(store.data.value.templates).toEqual([])
})

test('lecture seule : exercices et séances sans effet', () => {
  const storage = fakeStorage({ [storageKey]: '{' })
  const store = createStore(storage)
  expect(store.saveExercise(press)).toBeUndefined()
  expect(store.saveTemplate({ name: 'Haut', items: [] })).toBeUndefined()
  store.deleteExercise('x')
  store.deleteTemplate('x')
  expect(store.data.value.exercises).toEqual([])
  expect([...storage.items]).toEqual([[storageKey, '{']])
})

const broken: [string, (document: any) => void][] = [
  ['muscle inconnu', (d) => (d.exercises[0].muscle = 'Cou')],
  ['exerciseId orphelin', (d) => (d.templates[0].items[0].exerciseId = 'x')],
  ['id d’exercice en double', (d) => d.exercises.push(d.exercises[0])],
  ['id de séance en double', (d) => d.templates.push(d.templates[0])],
  ['tempo négatif', (d) => (d.exercises[0].tempo.top = -1)],
  ['repos non numérique', (d) => (d.templates[0].items[0].restSec = '60')],
  ['type de série inconnu', (d) => (d.templates[0].items[0].setTypes = ['x'])],
  ['notation inconnue', (d) => (d.exercises[0].notation = 'x')],
  ['équipement vide', (d) => (d.exercises[0].equipment = '')],
]

test.each(broken)('%s : import refusé, lecture seule au chargement', (_, damage) => {
  const { storage, store } = withTemplate()
  const document = JSON.parse(store.exportText())
  damage(document)
  const text = JSON.stringify(document)

  const before = storage.items.get(storageKey)
  expect(importText(store, text)).toEqual({ ok: false, reason: 'unreadable' })
  expect(storage.items.get(storageKey)).toBe(before)

  const other = fakeStorage({ [storageKey]: text })
  expect(createStore(other).error.value).toBe('unreadable')
  expect([...other.items]).toEqual([[storageKey, text]])
})

// Document tel qu'écrit par la version 2, en texte littéral.
const document2 =
  '{"schemaVersion":2,"profile":{"bodyweightKg":72.5},"exercises":[{"id":"e1","name":"Tractions","muscle":"Dos","notation":"bodyweight_reps","laterality":"bilateral","tempo":{"eccentric":4,"bottom":0,"concentric":2,"top":1},"restSec":90,"equipment":"poids du corps"}],"templates":[{"id":"t1","name":"Dos","items":[{"exerciseId":"e1","setTypes":["warmup","normal"],"tempo":{"eccentric":3,"bottom":0,"concentric":1,"top":0},"restSec":60}]}]}'

const migrated2 = {
  ...JSON.parse(document2),
  schemaVersion: 5,
  workouts: [],
  current: null,
  locations: [...defaultLocations],
}

test('données de l’epic 1 : tout conservé, original copié avant l’écriture', () => {
  const storage = fakeStorage({ [storageKey]: document2 })
  const store = createStore(storage)
  expect(store.data.value).toEqual(migrated2)
  expect([...storage.items]).toEqual([[storageKey, document2]])
  store.setBodyweight(72.5)
  expect(storage.items.get(backupKey)).toBe(document2)
  expect(JSON.parse(storage.items.get(storageKey)!)).toEqual(migrated2)
})

test('export de l’epic 1 importé : migré, original copié ; copie refusée : rien', () => {
  const storage = fakeStorage()
  importText(createStore(storage), document2)
  expect(storage.items.get(backupKey)).toBe(document2)
  expect(JSON.parse(storage.items.get(storageKey)!)).toEqual(migrated2)

  const refusing = fakeStorage({ [storageKey]: document2 })
  refusing.refused.add(backupKey)
  createStore(refusing).startWorkout('t1')
  expect([...refusing.items]).toEqual([[storageKey, document2]])
})

const squat: ExerciseInput = { ...press, name: 'Fente', laterality: 'unilateral' }

// Un entraînement démarré, d'une séance à un exercice unilatéral de 4 séries.
function withWorkout() {
  const storage = fakeStorage()
  const store = createStore(storage)
  store.setBodyweight(70)
  const exerciseId = store.saveExercise(squat)!
  const templateId = store.saveTemplate({
    name: 'Jambes',
    items: [{ ...item(exerciseId), setTypes: ['warmup', 'normal', 'normal', 'normal'] }],
  })!
  const workoutId = store.startWorkout(templateId)!
  const current = () => store.data.value.current!
  const ref = (side = 0) => ({
    workoutId,
    itemId: current().items[0].id,
    setId: current().items[0].sets[1].id,
    side,
  })
  const sides = () => current().items[0].sets[1].sides
  return { storage, store, exerciseId, templateId, workoutId, current, ref, sides }
}

test('démarrage : 4 séries de 2 côtés, rien de saisi, lieu vide', () => {
  const { current, workoutId, templateId } = withWorkout()
  expect(current()).toMatchObject({
    id: workoutId,
    templateId,
    name: 'Jambes',
    location: '',
    endedAt: null,
    bodyweightKg: 70,
  })
  const side = { done: false, actual: {}, next: {} }
  expect(current().items[0].sets.map((s) => s.sides)).toEqual(Array(4).fill([side, side]))
})

test('démarrage en double ou d’une séance inconnue : rien n’est créé', () => {
  const { store, workoutId } = withWorkout()
  const other = store.saveTemplate({ name: 'Autre', items: [] })!
  const before = store.data.value.current
  expect(store.startWorkout(other)).toBe(workoutId)
  expect(store.data.value.current).toBe(before)

  store.abandonWorkout(workoutId)
  expect(store.startWorkout('inconnue')).toBeUndefined()
  expect(store.data.value.current).toBeNull()
})

test('saisies enregistrées à chaque fois, reprises après relecture du stockage', () => {
  const { storage, store, workoutId, current, ref, sides } = withWorkout()
  const itemId = current().items[0].id
  store.setValue(ref(1), 'kg', 12.5)
  store.setValue(ref(1), 'reps', 8)
  store.setDone(ref(1), true)
  store.setLocation(workoutId, 'Chez moi')
  store.toggleFeeling(workoutId, itemId, 'hard')
  expect(sides()).toEqual([
    { done: false, actual: {}, next: {} },
    { done: true, actual: { kg: 12.5, reps: 8 }, next: {} },
  ])
  expect(current().location).toBe('Chez moi')
  expect(current().items[0].feeling).toBe('hard')

  const reread = createStore(storage)
  expect(reread.readOnly.value).toBe(false)
  expect(reread.data.value).toEqual(store.data.value)

  store.setValue(ref(1), 'kg', null)
  store.setValue(ref(1), 'reps', -1)
  store.setDone(ref(1), false)
  store.toggleFeeling(workoutId, itemId, 'ok')
  expect(sides()[1]).toEqual({ done: false, actual: { reps: 8 }, next: {} })
  expect(current().items[0].feeling).toBe('ok')
  store.toggleFeeling(workoutId, itemId, 'ok')
  expect('feeling' in current().items[0]).toBe(false)
})

test('autonomie : exercice, séance et poids modifiés ou supprimés sans effet', () => {
  const { store, exerciseId, templateId, workoutId } = withWorkout()
  const check = () => {
    const before = JSON.stringify([store.data.value.current, store.data.value.workouts])
    store.saveExercise({ ...squat, id: exerciseId, name: 'Autre', restSec: 1 })
    store.saveTemplate({ id: templateId, name: 'Autre', items: [] })
    store.setBodyweight(90)
    store.deleteExercise(exerciseId)
    store.deleteTemplate(templateId)
    expect(JSON.stringify([store.data.value.current, store.data.value.workouts])).toBe(before)
  }
  check()
  store.finishWorkout(workoutId)
  check()
  // Séance et exercice disparus : le document reste lisible.
  expect(store.parse(store.exportText()).ok).toBe(true)
})

test('terminer : déplacé dans les entraînements, encore modifiable par son id', () => {
  const { storage, store, workoutId, current, ref } = withWorkout()
  const side = ref()
  const running = current()
  store.finishWorkout('inconnu')
  expect(store.data.value.current).toBe(running)

  store.finishWorkout(workoutId)
  expect(store.data.value.current).toBeNull()
  const [done] = store.data.value.workouts
  expect(done).toEqual({ ...running, endedAt: expect.any(Number), rest: null })
  expect(done.endedAt).toBeGreaterThanOrEqual(done.startedAt)

  store.setValue(side, 'reps', 10)
  expect(store.data.value.workouts[0].items[0].sets[1].sides[0].actual).toEqual({ reps: 10 })
  expect(store.data.value.current).toBeNull()
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

test('historique conservé ; une saisie ne touche que sa série et son entraînement', () => {
  const { storage, store, templateId, workoutId, current, ref } = withWorkout()
  const first = ref()
  store.finishWorkout(workoutId)
  const secondId = store.startWorkout(templateId)!
  store.finishWorkout(secondId)
  expect(store.data.value.workouts.map((w) => w.id)).toEqual([workoutId, secondId])

  const [done, other] = store.data.value.workouts
  store.setValue(first, 'reps', 10)
  const [edited, untouched] = store.data.value.workouts
  expect(untouched).toBe(other)
  expect(edited.items[0].sets.filter((s, i) => s !== done.items[0].sets[i])).toHaveLength(1)
  expect(edited.items[0].sets[1].sides[1]).toEqual({ done: false, actual: {}, next: {} })
  expect(current()).toBeNull()
  expect(createStore(storage).data.value.workouts).toEqual(store.data.value.workouts)
})

test('charge assistée et durée : enregistrées puis relues', () => {
  const storage = fakeStorage()
  const store = createStore(storage)
  const items = (['bodyweight_reps', 'duration'] as const).map((notation) =>
    item(store.saveExercise({ ...press, name: notation, notation })!),
  )
  const workoutId = store.startWorkout(store.saveTemplate({ name: 'Dos', items })!)!
  const ref = (index: number) => {
    const { id, sets } = store.data.value.current!.items[index]
    return { workoutId, itemId: id, setId: sets[0].id, side: 0 }
  }
  store.setValue(ref(0), 'kg', -10)
  store.setValue(ref(1), 'durationSec', 45)

  const reread = createStore(storage)
  expect(reread.readOnly.value).toBe(false)
  expect(reread.data.value.current!.items.map((i) => i.sets[0].sides[0].actual)).toEqual([
    { kg: -10 },
    { durationSec: 45 },
  ])
})

test('abandonner : supprimé, rien dans les entraînements', () => {
  const { storage, store, workoutId, current } = withWorkout()
  const running = current()
  store.abandonWorkout('inconnu')
  expect(store.data.value.current).toBe(running)
  store.abandonWorkout(workoutId)
  expect(store.data.value.current).toBeNull()
  expect(store.data.value.workouts).toEqual([])
  expect(createStore(storage).data.value.current).toBeNull()
})

test('lecture seule : démarrer et saisir sans effet', () => {
  const { storage, store, templateId, workoutId, current, ref } = withWorkout()
  const side = ref()
  storage.items.set(storageKey, '{')
  store.reload()
  const before = current()
  expect(store.startWorkout(templateId)).toBeUndefined()
  store.setValue(side, 'reps', 3)
  store.setEstimate(side, 'reps', 4)
  store.setDone(side, true)
  store.setLocation(workoutId, 'x')
  store.toggleFeeling(workoutId, before.items[0].id, 'ok')
  store.finishWorkout(workoutId)
  store.abandonWorkout(workoutId)
  expect(current()).toBe(before)
  expect([...storage.items]).toEqual([[storageKey, '{']])
})

const brokenWorkouts: [string, (document: any) => void][] = [
  ['ressenti inconnu', (d) => (d.current.items[0].feeling = 'x')],
  ['un seul côté en unilatéral', (d) => d.current.items[0].sets[0].sides.pop()],
  ['id d’entraînement en double', (d) => d.workouts.push({ ...d.current, endedAt: 1 })],
  ['id d’exercice de l’entraînement en double', (d) => d.current.items.push(d.current.items[0])],
  ['id de série en double', (d) => d.current.items[0].sets.push(d.current.items[0].sets[0])],
  ['en cours avec une fin', (d) => (d.current.endedAt = 1)],
  ['terminé sans fin', (d) => d.workouts.push({ ...d.current, id: 'autre' })],
  ['charge négative', (d) => (d.current.items[0].sets[0].sides[0].actual.kg = -1)],
  ['reps non numériques', (d) => (d.current.items[0].sets[0].sides[0].actual.reps = '8')],
  ['lieu absent', (d) => delete d.current.location],
  ['poids du corps non numérique', (d) => (d.current.bodyweightKg = '70')],
  ['minuteur absent', (d) => delete d.current.rest],
  ['minuteur sans échéance', (d) => (d.current.rest = {})],
  ['estimé absent', (d) => delete d.current.items[0].sets[0].sides[0].next],
  ['estimé négatif', (d) => (d.current.items[0].sets[0].sides[0].next.kg = -1)],
]

test.each(brokenWorkouts)('%s : import refusé, lecture seule au chargement', (_, damage) => {
  const { storage, store } = withWorkout()
  const document = JSON.parse(store.exportText())
  damage(document)
  const text = JSON.stringify(document)

  const before = storage.items.get(storageKey)
  expect(importText(store, text)).toEqual({ ok: false, reason: 'unreadable' })
  expect(storage.items.get(storageKey)).toBe(before)

  const other = fakeStorage({ [storageKey]: text })
  expect(createStore(other).error.value).toBe('unreadable')
  expect([...other.items]).toEqual([[storageKey, text]])
})

// Ce que la séance et les exercices contiennent : un entraînement n'y touche jamais.
const library = (store: ReturnType<typeof createStore>) =>
  JSON.stringify([store.data.value.templates, store.data.value.exercises])

const emptySide = { done: false, actual: {}, next: {} }

test('ajouter un exercice : en dernier, 3 séries normales, son tempo et son repos', () => {
  const { storage, store, workoutId, current } = withWorkout()
  const tempo = { eccentric: 2, bottom: 1, concentric: 1, top: 0 }
  const addedId = store.saveExercise({ ...press, tempo, restSec: 45 })!
  const before = library(store)
  store.addExercise(workoutId, addedId)

  const added = current().items[1]
  expect(added.exercise).toMatchObject({ id: addedId, tempo, restSec: 45 })
  expect(added.sets.map((s) => [s.type, s.sides])).toEqual(Array(3).fill(['normal', [emptySide]]))
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)

  const unchanged = store.data.value
  store.addExercise(workoutId, 'inconnu')
  store.addExercise('inconnu', addedId)
  expect(store.data.value).toBe(unchanged)
})

test('séries : ajoutée vide à 2 côtés, retirée avec ses saisies, jusqu’à la dernière', () => {
  const { storage, store, workoutId, current, ref } = withWorkout()
  const itemId = current().items[0].id
  const before = library(store)
  store.addSet(workoutId, itemId)
  const added = current().items[0].sets.at(-1)!
  expect(current().items[0].sets).toHaveLength(5)
  expect(added).toMatchObject({ type: 'normal', sides: [emptySide, emptySide] })

  store.setValue(ref(1), 'reps', 8)
  store.setDone(ref(1), true)
  const kept = current().items[0].sets[1]
  store.removeSet(workoutId, itemId, added.id)
  store.removeSet(workoutId, itemId, current().items[0].sets[0].id)
  store.removeSet(workoutId, itemId, 'inconnue')
  expect(current().items[0].sets).toHaveLength(3)
  expect(current().items[0].sets[0]).toBe(kept)

  for (const set of current().items[0].sets) store.removeSet(workoutId, itemId, set.id)
  expect(current().items[0].sets).toEqual([])
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

// Les côtés suivent la copie : une série en trop d'un côté rendrait le document illisible.
test('latéralité : celle de l’exercice à l’ajout, puis celle de la copie', () => {
  const { storage, store, exerciseId, workoutId, current } = withWorkout()
  const pressId = store.saveExercise(press)!
  store.addExercise(workoutId, pressId)
  store.addExercise(workoutId, exerciseId)
  const [, bilateral, unilateral] = current().items
  expect(unilateral.sets.map((s) => s.sides.length)).toEqual([2, 2, 2])

  store.saveExercise({ ...press, id: pressId, laterality: 'unilateral' })
  store.addSet(workoutId, bilateral.id)
  expect(current().items[1].sets.map((s) => s.sides.length)).toEqual([1, 1, 1, 1])
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

test('déplacer : saisies et ressenti suivent ; au bout de la liste, sans effet', () => {
  const { storage, store, exerciseId, workoutId, current, ref } = withWorkout()
  store.addExercise(workoutId, exerciseId)
  store.setValue(ref(), 'reps', 8)
  store.toggleFeeling(workoutId, current().items[0].id, 'hard')
  const [first, second] = current().items
  const before = library(store)

  store.moveExercise(workoutId, first.id, -1)
  store.moveExercise(workoutId, second.id, 1)
  store.moveExercise(workoutId, 'inconnu', 1)
  expect(current().items).toEqual([first, second])

  store.moveExercise(workoutId, first.id, 1)
  expect(current().items).toEqual([second, first])
  expect(createStore(storage).data.value).toEqual(store.data.value)
  store.moveExercise(workoutId, first.id, -1)
  expect(current().items).toEqual([first, second])

  store.removeExercise(workoutId, first.id)
  expect(current().items).toEqual([second])
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

test('type, tempo, repos : seul l’entraînement change, le suivant reprend la séance', () => {
  const { storage, store, templateId, workoutId, current, ref } = withWorkout()
  const { itemId, setId } = ref()
  const initial = current().items[0].exercise
  const tempo = { eccentric: 1.5, bottom: 1, concentric: 1, top: 0 }
  const before = library(store)
  store.setSetType(workoutId, itemId, setId, 'drop')
  store.setTiming(workoutId, itemId, { tempo, restSec: 30 })
  store.setTiming(workoutId, itemId, { tempo, restSec: -1 })
  store.setTiming(workoutId, itemId, { tempo: { ...tempo, top: NaN }, restSec: 5 })
  expect(current().items[0].sets.map((s) => s.type)).toEqual(['warmup', 'drop', 'normal', 'normal'])
  expect(current().items[0].exercise).toEqual({ ...initial, tempo, restSec: 30 })
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)

  store.finishWorkout(workoutId)
  store.startWorkout(templateId)
  expect(current().items[0].exercise).toEqual(initial)
  expect(current().items[0].sets.map((s) => s.type)).toEqual([
    'warmup',
    'normal',
    'normal',
    'normal',
  ])
})

test('un entraînement terminé se modifie par son id, sans toucher à celui en cours', () => {
  const { store, exerciseId, templateId, workoutId } = withWorkout()
  store.finishWorkout(workoutId)
  store.startWorkout(templateId)
  const running = store.data.value.current
  store.addExercise(workoutId, exerciseId)
  store.addSet(workoutId, store.data.value.workouts[0].items[0].id)
  expect(store.data.value.workouts[0].items.map((i) => i.sets.length)).toEqual([5, 3])
  expect(store.data.value.current).toBe(running)
})

test('lecture seule : adapter un entraînement sans effet', () => {
  const { storage, store, exerciseId, workoutId, current, ref } = withWorkout()
  store.addExercise(workoutId, exerciseId)
  const { itemId, setId } = ref()
  storage.items.set(storageKey, '{')
  store.reload()
  const before = current()
  store.addExercise(workoutId, exerciseId)
  store.removeExercise(workoutId, itemId)
  store.moveExercise(workoutId, itemId, 1)
  store.addSet(workoutId, itemId)
  store.removeSet(workoutId, itemId, setId)
  store.setSetType(workoutId, itemId, setId, 'drop')
  store.setTiming(workoutId, itemId, { tempo: before.items[0].exercise.tempo, restSec: 1 })
  expect(current()).toBe(before)
  expect([...storage.items]).toEqual([[storageKey, '{']])
})

// Document tel qu'écrit par la version 3, en texte littéral.
const running3 = (id: string, endedAt: number | null) =>
  `{"id":"${id}","templateId":"t1","name":"Dos","location":"","startedAt":10,"endedAt":${endedAt},"bodyweightKg":72.5,"items":[{"id":"i1","exercise":{"id":"e1","name":"Rowing","muscle":"Dos","notation":"weight_reps","laterality":"unilateral","tempo":{"eccentric":4,"bottom":0,"concentric":2,"top":1},"restSec":90},"feeling":"ok","sets":[{"id":"s1","type":"normal","sides":[{"done":true,"actual":{"kg":20,"reps":8}},{"done":false,"actual":{}}]}]}]}`
const document3 = `{"schemaVersion":3,"profile":{"bodyweightKg":72.5},"exercises":[],"templates":[],"workouts":[${running3('w1', 20)}],"current":${running3('w2', null)}}`

test('données en version 3 : tout conservé, minuteur et estimé vides, original copié', () => {
  const migrated = JSON.parse(document3)
  migrated.schemaVersion = 5
  migrated.locations = [...defaultLocations]
  for (const workout of [...migrated.workouts, migrated.current]) {
    workout.rest = null
    for (const side of workout.items[0].sets[0].sides) side.next = {}
  }
  const storage = fakeStorage({ [storageKey]: document3 })
  const store = createStore(storage)
  expect(store.data.value).toEqual(migrated)
  expect([...storage.items]).toEqual([[storageKey, document3]])
  store.setBodyweight(72.5)
  expect(storage.items.get(backupKey)).toBe(document3)
  expect(JSON.parse(storage.items.get(storageKey)!)).toEqual(migrated)
})

afterEach(() => {
  vi.useRealTimers()
})

type Store = ReturnType<typeof createStore>

/** Un côté de l'entraînement en cours : ligne, série, côté. */
function target(store: Store, itemIndex: number, setIndex: number, side = 0) {
  const workout = store.data.value.current!
  const { id, sets } = workout.items[itemIndex]
  return { workoutId: workout.id, itemId: id, setId: sets[setIndex].id, side }
}

/** Coche un côté et retourne ce qu'il contient alors. */
function tick(store: Store, itemIndex: number, setIndex: number, side = 0) {
  store.setDone(target(store, itemIndex, setIndex, side), true)
  return store.data.value.current!.items[itemIndex].sets[setIndex].sides[side].actual
}

function note(store: Store, itemIndex: number, setIndex: number, kg: number, side = 0) {
  store.setValue(target(store, itemIndex, setIndex, side), 'kg', kg)
  store.setDone(target(store, itemIndex, setIndex, side), true)
}

// Un exercice unilatéral dans une séance, et l'horloge maîtrisée.
function withHistory() {
  vi.useFakeTimers({ now: 1_000_000 })
  const storage = fakeStorage()
  const store = createStore(storage)
  const exerciseId = store.saveExercise(squat)!
  const template = (name: string, ...setTypes: TemplateInput['items'][number]['setTypes'][]) =>
    store.saveTemplate({
      name,
      items: setTypes.map((types) => ({ ...item(exerciseId), setTypes: types })),
    })!
  const start = (templateId: string) => {
    vi.advanceTimersByTime(1000)
    return store.startWorkout(templateId)!
  }
  return { storage, store, exerciseId, template, start }
}

test('prévisionnel : autre séance et autre lieu, par type, rang et côté sur tout l’entraînement', () => {
  const { store, template, start } = withHistory()
  // L'exercice figure deux fois : les rangs continuent d'une ligne à l'autre.
  const first = start(template('A', ['warmup', 'normal'], ['normal', 'drop']))
  store.setLocation(first, 'Chez moi')
  note(store, 0, 0, 10)
  note(store, 0, 1, 20)
  note(store, 0, 1, 21, 1)
  note(store, 1, 0, 30)
  note(store, 1, 1, 40)
  store.finishWorkout(first)

  start(template('B', ['drop', 'normal', 'normal', 'normal', 'warmup'], ['warmup']))
  expect(tick(store, 0, 0)).toEqual({ kg: 40 })
  expect(tick(store, 0, 1)).toEqual({ kg: 20 })
  expect(tick(store, 0, 1, 1)).toEqual({ kg: 21 })
  expect(tick(store, 0, 2)).toEqual({ kg: 30 })
  expect(tick(store, 0, 3)).toEqual({}) // série en plus
  expect(tick(store, 0, 4)).toEqual({ kg: 10 })
  expect(tick(store, 0, 4, 1)).toEqual({}) // côté non réalisé
  expect(tick(store, 1, 0)).toEqual({}) // second échauffement : aucun à ce rang
})

test('prévisionnel : un passage sans série de travail réalisée est ignoré', () => {
  const { store, template, start } = withHistory()
  const id = template('A', ['warmup', 'normal'])
  const first = start(id)
  note(store, 0, 1, 20)
  store.finishWorkout(first)
  const second = start(id)
  store.setValue(target(store, 0, 0), 'kg', 5)
  store.setDone(target(store, 0, 0), true)
  store.setValue(target(store, 0, 1), 'kg', 99) // saisie sans cocher
  store.setDone(target(store, 0, 1), false)
  store.finishWorkout(second)

  start(id)
  expect(tick(store, 0, 1)).toEqual({ kg: 20 })
})

test.each([
  ['notation', { notation: 'bodyweight_reps' }],
  ['latéralité', { laterality: 'bilateral' }],
] as const)('%s changée : pas de prévisionnel', (_, changes) => {
  const { store, exerciseId, template, start } = withHistory()
  const id = template('A', ['normal'])
  const first = start(id)
  note(store, 0, 0, 20)
  store.finishWorkout(first)
  store.saveExercise({ ...squat, ...changes, id: exerciseId })
  start(id)
  expect(tick(store, 0, 0)).toEqual({})
})

test('cocher : champs vides seulement, estimé avant réel, minuteur relancé', () => {
  const { storage, store, template, start } = withHistory()
  const id = template('A', ['warmup', 'normal'])
  const first = start(id)
  store.setValue(target(store, 0, 1), 'kg', 20)
  store.setValue(target(store, 0, 1), 'reps', 8)
  store.setEstimate(target(store, 0, 1), 'reps', 10)
  store.setDone(target(store, 0, 1), true)
  store.finishWorkout(first)

  start(id)
  expect(store.data.value.current!.rest).toBeNull()
  store.setValue(target(store, 0, 1), 'kg', 22)
  expect(tick(store, 0, 1)).toEqual({ kg: 22, reps: 10 })
  const armed = { endsAt: Date.now() + 60_000 }
  expect(store.data.value.current!.rest).toEqual(armed)
  expect(createStore(storage).data.value.current!.rest).toEqual(armed)

  vi.advanceTimersByTime(5000)
  store.setDone(target(store, 0, 1), false)
  expect(store.data.value.current!.rest).toEqual(armed)
  expect(store.data.value.current!.items[0].sets[1].sides[0]).toEqual({
    done: false,
    actual: { kg: 22, reps: 10 },
    next: {},
  })

  // Un échauffement relance aussi le minuteur.
  tick(store, 0, 0)
  expect(store.data.value.current!.rest).toEqual({ endsAt: Date.now() + 60_000 })
})

test('estimé : la saisie seule est gardée, effacée ou interdite', () => {
  const { storage, store, template, start } = withHistory()
  start(template('A', ['normal']))
  const ref = target(store, 0, 0)
  const side = () => store.data.value.current!.items[0].sets[0].sides[0]
  store.setValue(ref, 'reps', 8)
  store.setEstimate(ref, 'reps', 10)
  store.setEstimate(ref, 'reps', -1)
  expect(side()).toEqual({ done: false, actual: { reps: 8 }, next: { reps: 10 } })
  expect(createStore(storage).data.value).toEqual(store.data.value)
  store.setEstimate(ref, 'reps', null)
  expect(side()).toEqual({ done: false, actual: { reps: 8 }, next: {} })
})

test('terminer arrête le minuteur en cours', () => {
  const { store, template, start } = withHistory()
  const id = start(template('A', ['normal']))
  tick(store, 0, 0)
  expect(store.data.value.current!.rest).not.toBeNull()
  store.finishWorkout(id)
  expect(store.data.value.workouts[0].rest).toBeNull()
})

test('entraînement terminé : prévisionnel d’un antérieur seulement, minuteur intact', () => {
  const { store, template, start } = withHistory()
  const id = template('A', ['normal'])
  const first = start(id)
  note(store, 0, 0, 20)
  store.finishWorkout(first)
  const second = start(id)
  const secondSide = target(store, 0, 0)
  store.finishWorkout(second)
  const third = start(id)
  note(store, 0, 0, 30)
  store.finishWorkout(third)

  store.setDone(secondSide, true)
  const edited = store.data.value.workouts[1]
  expect(edited.items[0].sets[0].sides[0].actual).toEqual({ kg: 20 })
  expect(edited.rest).toBeNull()
})

// Un entraînement terminé avec un côté noté, et un autre en cours, minuteur armé.
function withFinished() {
  const context = withWorkout()
  const { store, templateId, workoutId, ref } = context
  const side = ref()
  store.setValue(side, 'reps', 8)
  store.setDone(side, true)
  store.finishWorkout(workoutId)
  store.startWorkout(templateId)
  store.setDone(
    {
      workoutId: context.current().id,
      itemId: context.current().items[0].id,
      setId: context.current().items[0].sets[1].id,
      side: 0,
    },
    true,
  )
  const finished = () => store.data.value.workouts[0]
  return { ...context, side, finished }
}

test('corriger un terminé : totaux recalculés ; séance, en cours et minuteur intacts', () => {
  const { storage, store, side, finished, current } = withFinished()
  const running = current()
  const before = library(store)
  expect(running.rest).not.toBeNull()
  expect(workoutReport(finished()).massKg).toBe(0)

  store.setValue(side, 'kg', 10)
  expect(workoutReport(finished()).massKg).toBe(80)
  store.addSet(side.workoutId, side.itemId)
  expect(workoutReport(finished()).sets).toEqual({ done: 1, total: 4 })
  store.setDone({ ...side, setId: finished().items[0].sets.at(-1)!.id }, true)
  expect(workoutReport(finished()).sets).toEqual({ done: 2, total: 4 })
  store.removeSet(side.workoutId, side.itemId, side.setId)
  expect(workoutReport(finished()).massKg).toBe(0)

  expect(finished().rest).toBeNull()
  expect(current()).toBe(running)
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

test('supprimer un terminé : lui seul ; id inconnu sans effet', () => {
  const { storage, store, workoutId, current } = withFinished()
  const running = current()
  const before = library(store)
  const { workouts } = store.data.value
  store.deleteWorkout('inconnu')
  store.deleteWorkout(running.id)
  expect(store.data.value.workouts).toBe(workouts)

  store.deleteWorkout(workoutId)
  expect(store.data.value.workouts).toEqual([])
  expect(current()).toBe(running)
  expect(library(store)).toBe(before)
  expect(createStore(storage).data.value).toEqual(store.data.value)
})

test('lecture seule : supprimer un entraînement sans effet', () => {
  const { storage, store, workoutId } = withFinished()
  storage.items.set(storageKey, '{')
  store.reload()
  const { workouts } = store.data.value
  store.deleteWorkout(workoutId)
  expect(store.data.value.workouts).toBe(workouts)
  expect([...storage.items]).toEqual([[storageKey, '{']])
})

// Document tel qu'écrit par la version 4, avec des lieux saisis à la main.
function document4() {
  const workout = (id: string, location: string, endedAt: number | null) => ({
    ...JSON.parse(running3(id, endedAt)),
    location,
    rest: null,
    items: [],
  })
  return JSON.stringify({
    schemaVersion: 4,
    profile: { bodyweightKg: 70 },
    exercises: [],
    templates: [],
    workouts: [
      workout('w1', 'Salle X', 20),
      workout('w2', defaultLocations[0], 20),
      workout('w3', '  Salle X ', 20),
      workout('w4', '', 20),
    ],
    current: workout('w5', 'Chez moi', null),
  })
}

test('données en version 4 : lieux déjà saisis repris une fois, original copié', () => {
  const text = document4()
  const storage = fakeStorage({ [storageKey]: text })
  const store = createStore(storage)
  expect(store.data.value.locations).toEqual([...defaultLocations, 'Salle X', 'Chez moi'])
  const { locations, schemaVersion, ...kept } = JSON.parse(store.exportText())
  const { schemaVersion: _, ...original } = JSON.parse(text)
  expect(kept).toEqual(original)
  store.setBodyweight(70)
  expect(storage.items.get(backupKey)).toBe(text)
})

test.each([
  ['absente', undefined],
  ['nom vide', ['']],
  ['doublon', ['A', 'A']],
])('liste des lieux %s : illisible', (_, locations) => {
  const store = createStore(fakeStorage())
  const text = JSON.stringify({ ...JSON.parse(json(70)), locations })
  expect(store.parse(text)).toEqual({ ok: false, reason: 'unreadable' })
})

test('lieu libre : mémorisé une fois validé, pas à la frappe', () => {
  const { store, workoutId, current } = withWorkout()
  const list = () => store.data.value.locations
  for (const typed of ['S', 'Sa', ' Salle X ']) store.setLocation(workoutId, typed)
  expect(list()).toEqual(defaultLocations)
  store.saveLocation(workoutId)
  store.saveLocation(workoutId)
  expect(list()).toEqual([...defaultLocations, 'Salle X'])
  expect(current().location).toBe('Salle X')
  store.setLocation(workoutId, '   ')
  store.saveLocation(workoutId)
  expect(list()).toHaveLength(3)

  // Sans validation du champ, la fin de l'entraînement le mémorise.
  store.setLocation(workoutId, 'Salle Y')
  store.finishWorkout(workoutId)
  expect(list().at(-1)).toBe('Salle Y')
  store.deleteWorkout(workoutId)
  expect(list()).toContain('Salle Y')
})

test('lieu renommé ou supprimé : entraînement en cours suivi, terminés inchangés', () => {
  const { store, workoutId, templateId } = withWorkout()
  const [chelles, neuilly] = defaultLocations
  store.setLocation(workoutId, chelles)
  store.finishWorkout(workoutId)
  const running = store.startWorkout(templateId)!
  store.setLocation(running, chelles)

  store.renameLocation(chelles, '  ')
  store.renameLocation(chelles, neuilly)
  expect(store.data.value.locations).toEqual(defaultLocations)
  store.renameLocation(chelles, ' Chelles ')
  expect(store.data.value.locations).toEqual(['Chelles', neuilly])
  expect(store.data.value.current!.location).toBe('Chelles')

  store.deleteLocation('Chelles')
  expect(store.data.value.locations).toEqual([neuilly])
  expect(store.data.value.current!.location).toBe('')
  expect(store.data.value.workouts[0].location).toBe(chelles)
})

test('date corrigée : même heure, même durée ; saisie vide ou impossible ignorée', () => {
  vi.useFakeTimers()
  vi.setSystemTime(new Date(2026, 11, 10, 18, 30))
  const { store, workoutId } = withWorkout()
  store.setWorkoutDate(workoutId, '2026-12-01')
  expect(store.data.value.current!.startedAt).toBe(new Date(2026, 11, 10, 18, 30).getTime())
  vi.setSystemTime(new Date(2026, 11, 10, 19, 45))
  store.finishWorkout(workoutId)

  store.setWorkoutDate(workoutId, '2026-10-02')
  const moved = store.data.value.workouts[0]
  expect(moved.startedAt).toBe(new Date(2026, 9, 2, 18, 30).getTime())
  expect(moved.endedAt! - moved.startedAt).toBe(75 * 60_000)
  for (const day of ['', '2026-02-30', '0202-01-01'])
    store.setWorkoutDate(workoutId, day)
  expect(store.data.value.workouts[0]).toEqual(moved)
})
