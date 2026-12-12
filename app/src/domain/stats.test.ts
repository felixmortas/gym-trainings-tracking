import { afterAll, expect, test, vi } from 'vitest'
import { activityStats } from './stats'

// Fuseau avec changement d'heure, quel que soit celui du poste.
// Posé avant tout calcul de date, `now` compris.
vi.stubEnv('TZ', 'Europe/Paris')
afterAll(() => {
  vi.unstubAllEnvs()
})

// month : 1 à 12, en heure locale.
const at = (year: number, month: number, day: number, hour = 12, minute = 0) =>
  new Date(year, month - 1, day, hour, minute).getTime()

const stats = (now: number, ...starts: number[]) =>
  activityStats(
    starts.map((startedAt) => ({ startedAt })),
    now,
  )

// Jeudi 17 décembre 2026 : la semaine commence le lundi 14.
const now = at(2026, 12, 17)

test('aucun entraînement : zéro partout', () => {
  expect(stats(now)).toEqual({ week: 0, month: 0, streak: 0 })
})

test('série : semaine en cours vide tolérée, un trou l’arrête', () => {
  expect(stats(now, at(2026, 12, 8), at(2026, 12, 1))).toEqual({ week: 0, month: 2, streak: 2 })
  expect(stats(now, at(2026, 12, 1)).streak).toBe(0)
  expect(stats(now, at(2026, 12, 15), at(2026, 12, 1)).streak).toBe(1)
})

test('plusieurs entraînements dans la semaine : tous comptés', () => {
  expect(stats(now, at(2026, 12, 14), at(2026, 12, 15), at(2026, 12, 15, 18))).toEqual({
    week: 3,
    month: 3,
    streak: 1,
  })
})

test('dimanche 23 h 59 et lundi 0 h : deux semaines', () => {
  expect(stats(now, at(2026, 12, 13, 23, 59), at(2026, 12, 14, 0))).toEqual({
    week: 1,
    month: 2,
    streak: 2,
  })
})

test('mois à cheval : la semaine compte le mois précédent, pas le mois', () => {
  // Lundi 30 novembre, pour une semaine vue le jeudi 3 décembre.
  expect(stats(at(2026, 12, 3), at(2026, 11, 30), at(2025, 12, 3))).toEqual({
    week: 1,
    month: 0,
    streak: 1,
  })
})

test('changement d’heure et d’année : série non interrompue', () => {
  // Passage à l'heure d'été le 29 mars 2026, à l'heure d'hiver le 25 octobre.
  const spring = [at(2026, 3, 23, 0), at(2026, 3, 30, 0), at(2026, 4, 6, 0)]
  expect(stats(at(2026, 4, 8), ...spring).streak).toBe(3)
  const autumn = [at(2026, 10, 19, 0), at(2026, 10, 25, 23, 59), at(2026, 10, 26, 0)]
  expect(stats(at(2026, 10, 28), ...autumn).streak).toBe(2)
  expect(stats(at(2027, 1, 6), at(2026, 12, 29), at(2027, 1, 5)).streak).toBe(2)
})
