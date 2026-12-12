import type { AppData } from '../domain/app-data'

type Json = Record<string, unknown>
export type Migration = (document: Json) => Json

// migrations[n] fait passer de la version n + 1 à la version n + 2.
export const migrations: Migration[] = []

export const currentVersion = (list: Migration[]) => 1 + list.length

export type ParsedDocument =
  // backup : texte d'origine à copier avant d'écrire, si le document a été migré.
  | { ok: true; data: AppData; backup: string | null }
  | { ok: false; reason: 'unreadable' | 'newer' }

const unreadable: ParsedDocument = { ok: false, reason: 'unreadable' }

const isObject = (value: unknown): value is Json =>
  typeof value === 'object' && value !== null && !Array.isArray(value)

export function parseDocument(text: string, list: Migration[] = migrations): ParsedDocument {
  try {
    let document: unknown = JSON.parse(text)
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

    return {
      ok: true,
      data: { schemaVersion: target, profile: { bodyweightKg } },
      backup: version < target ? text : null,
    }
  } catch {
    return unreadable
  }
}
