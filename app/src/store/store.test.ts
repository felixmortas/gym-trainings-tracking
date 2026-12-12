import { expect, test } from 'vitest'
import { backupKey, createStore, storageKey } from './create-store'
import type { Migration } from './parse-document'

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

const json = (bodyweightKg: number | null, schemaVersion = 1) =>
  JSON.stringify({ schemaVersion, profile: { bodyweightKg } })

const addNothing: Migration[] = [(document) => document]

function importText(store: ReturnType<typeof createStore>, text: string) {
  const parsed = store.parse(text)
  if (parsed.ok) store.replace(parsed)
  return parsed
}

test('premier lancement : document vide, rien n’est écrit', () => {
  const storage = fakeStorage()
  const store = createStore(storage)
  expect(store.data.value).toEqual({ schemaVersion: 1, profile: { bodyweightKg: null } })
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
  const text = '{"schemaVersion":1,"profile":{"bodyweightKg":70,"x":1},"y":2}'
  const store = createStore(fakeStorage({ [storageKey]: text }))
  expect(JSON.parse(store.exportText())).toEqual(JSON.parse(json(70)))
})

test.each([
  ['{', 'unreadable'],
  ['null', 'unreadable'],
  ['{"schemaVersion":1}', 'unreadable'],
  ['{"profile":{"bodyweightKg":70}}', 'unreadable'],
  [json(70, 0), 'unreadable'],
  [json(70, 1.5), 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":0}}', 'unreadable'],
  ['{"schemaVersion":1,"profile":{"bodyweightKg":"72"}}', 'unreadable'],
  [json(70, 2), 'newer'],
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
  const list = [change((kg) => kg + 1), change((kg) => kg * 2)]
  const load = (version: number) =>
    createStore(fakeStorage({ [storageKey]: json(70, version) }), list).data.value
  expect(load(1).profile.bodyweightKg).toBe(142)
  expect(load(2).profile.bodyweightKg).toBe(140)
  expect(load(3).profile.bodyweightKg).toBe(70)
})

test('document ancien : copié dans la sauvegarde avant la première écriture', () => {
  const storage = fakeStorage({ [storageKey]: json(70) })
  const store = createStore(storage, addNothing)
  expect(store.data.value.schemaVersion).toBe(2)
  expect([...storage.items]).toEqual([[storageKey, json(70)]])
  store.setBodyweight(71)
  expect(storage.items.get(backupKey)).toBe(json(70))
  expect(storage.items.get(storageKey)).toBe(json(71, 2))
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
  expect(storage.items.get(storageKey)).toBe(json(65, 2))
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
