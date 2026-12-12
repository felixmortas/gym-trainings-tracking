import { expect, test } from 'vitest'
import { formatDecimal, parseDecimal, parseNonNegative } from './decimal'

test('accepte la virgule et le point', () => {
  expect(parseDecimal('72,5')).toBe(72.5)
  expect(parseDecimal('72.5')).toBe(72.5)
  expect(parseDecimal('72,')).toBe(72)
})

test('accepte une saisie qui commence par le séparateur', () => {
  expect(parseNonNegative(',')).toBeNull()
  expect(parseNonNegative(',5')).toBe(0.5)
  expect(parseDecimal('.5')).toBe(0.5)
})

test('champ vide = null, jamais 0', () => {
  expect(parseDecimal('')).toBeNull()
})

test('refuse le texte, les négatifs et zéro', () => {
  for (const text of ['abc', '-1', '0', '1,2,3', '1e3']) expect(parseDecimal(text)).toBeUndefined()
})

test('tempo et repos : 0 accepté, négatif refusé', () => {
  expect(parseNonNegative('0')).toBe(0)
  expect(parseNonNegative('-1')).toBeUndefined()
})

test('formate avec une virgule', () => {
  expect(formatDecimal(72.5)).toBe('72,5')
  expect(formatDecimal(null)).toBe('')
})
