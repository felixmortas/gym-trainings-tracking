import { expect, test } from 'vitest'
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

const json = (bodyweightKg: number | null, schemaVersion = 3) =>
  JSON.stringify({
    schemaVersion,
    profile: { bodyweightKg },
    exercises: [],
    templates: [],
    workouts: [],
    current: null,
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
  [json(70, 4), 'newer'],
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
  expect(load(3).profile.bodyweightKg).toBe(142)
  expect(load(4).profile.bodyweightKg).toBe(140)
  expect(load(5).profile.bodyweightKg).toBe(70)
})

test('document ancien : copié dans la sauvegarde avant la première écriture', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage, addNothing)
  expect(store.data.value.schemaVersion).toBe(4)
  expect([...storage.items]).toEqual([[storageKey, json(70)]])
  store.setBodyweight(71)
  expect(storage.items.get(backupKey)).toBe(json(70))
  expect(storage.items.get(storageKey)).toBe(json(71, 4))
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
  expect(storage.items.get(storageKey)).toBe(json(65, 4))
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
  schemaVersion: 3,
  workouts: [],
  current: null,
}

test('données de l’epic 1 : tout conservé, original copié avant l’écriture en version 3', () => {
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
  const side = { done: false, actual: {} }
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
    { done: false, actual: {} },
    { done: true, actual: { kg: 12.5, reps: 8 } },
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
  expect(sides()[1]).toEqual({ done: false, actual: { reps: 8 } })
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
  expect(done).toEqual({ ...running, endedAt: expect.any(Number) })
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
  expect(edited.items[0].sets[1].sides[1]).toEqual({ done: false, actual: {} })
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

const emptySide = { done: false, actual: {} }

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
