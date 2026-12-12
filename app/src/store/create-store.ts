import { computed, signal, type ReadonlySignal } from '@preact/signals'
import { emptyDocument, type AppData } from '../domain/app-data'
import {
  currentVersion,
  migrations as appMigrations,
  parseDocument,
  type Migration,
  type ParsedDocument,
} from './parse-document'

export const storageKey = 'epilog'
export const backupKey = 'epilog.backup'

type DeepReadonly<T> = T extends object ? { readonly [K in keyof T]: DeepReadonly<T[K]> } : T

export type StoreError = 'unreadable' | 'newer' | 'write'
export type ValidDocument = Extract<ParsedDocument, { ok: true }>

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

  reload()

  return {
    data: data as ReadonlySignal<DeepReadonly<AppData>>,
    error,
    readOnly,
    reload,

    setBodyweight(bodyweightKg: number | null) {
      if (readOnly.peek()) return
      const current = data.peek()
      data.value = { ...current, profile: { ...current.profile, bodyweightKg } }
      save()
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
