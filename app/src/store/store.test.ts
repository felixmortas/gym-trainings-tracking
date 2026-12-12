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

const json = (bodyweightKg: number | null, schemaVersion = 2) =>
  JSON.stringify({ schemaVersion, profile: { bodyweightKg }, exercises: [], templates: [] })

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
  const text =
    '{"schemaVersion":2,"profile":{"bodyweightKg":70,"x":1},"exercises":[],"templates":[],"y":2}'
  const store = createStore(fakeStorage({ [storageKey]: text }))
  expect(JSON.parse(store.exportText())).toEqual(JSON.parse(json(70)))
})

test.each([
  ['{', 'unreadable'],
  ['null', 'unreadable'],
  ['{"schemaVersion":1}', 'unreadable'],
  ['{"schemaVersion":2,"profile":{"bodyweightKg":70}}', 'unreadable'],
  ['{"profile":{"bodyweightKg":70}}', 'unreadable'],
  [json(70, 0), 'unreadable'],
  [json(70, 1.5), 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":0}}', 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":"72"}}', 'unreadable'],
  [json(70, 3), 'newer'],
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
  expect(load(2).profile.bodyweightKg).toBe(142)
  expect(load(3).profile.bodyweightKg).toBe(140)
  expect(load(4).profile.bodyweightKg).toBe(70)
})

test('document ancien : copié dans la sauvegarde avant la première écriture', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage, addNothing)
  expect(store.data.value.schemaVersion).toBe(3)
  expect([...storage.items]).toEqual([[storageKey, json(70)]])
  store.setBodyweight(71)
  expect(storage.items.get(backupKey)).toBe(json(70))
  expect(storage.items.get(storageKey)).toBe(json(71, 3))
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
  expect(storage.items.get(storageKey)).toBe(json(65, 3))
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
