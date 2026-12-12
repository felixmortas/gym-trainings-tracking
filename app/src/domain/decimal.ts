/** Saisie d'un nombre ≥ 0, virgule ou point. `null` : champ vide ou sans chiffre ; `undefined` : saisie invalide. */
export function parseNonNegative(text: string): number | null | undefined {
  const trimmed = text.trim()
  if (trimmed === '') return null
  if (!/^\d*([.,]\d*)?$/.test(trimmed)) return undefined
  // Un séparateur seul : saisie commencée, rien à enregistrer.
  if (!/\d/.test(trimmed)) return null
  const value = Number(trimmed.replace(',', '.'))
  return Number.isFinite(value) ? value : undefined
}

/** Saisie d'un nombre > 0. */
export function parseDecimal(text: string): number | null | undefined {
  const value = parseNonNegative(text)
  return value === 0 ? undefined : value
}

export const formatDecimal = (value: number | null): string =>
  value === null ? '' : String(value).replace('.', ',')

export const formatMass = (kg: number) => `${formatDecimal(Math.round(kg * 100) / 100)} kg`
