/** Saisie d'un nombre > 0, virgule ou point. `null` : champ vide ; `undefined` : saisie invalide. */
export function parseDecimal(text: string): number | null | undefined {
  const trimmed = text.trim()
  if (trimmed === '') return null
  if (!/^\d+([.,]\d*)?$/.test(trimmed)) return undefined
  const value = Number(trimmed.replace(',', '.'))
  return Number.isFinite(value) && value > 0 ? value : undefined
}

export const formatDecimal = (value: number | null): string =>
  value === null ? '' : String(value).replace('.', ',')
