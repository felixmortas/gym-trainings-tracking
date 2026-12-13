import { expect, test } from 'vitest'
import type { Exercise, Template } from './app-data'
import {
  formatElapsed,
  itemForecast,
  lastTime,
  readValue,
  restRemaining,
  templateHistory,
  workoutFromTemplate,
} from './workout'

test.each([
  ['weight_reps', 'kg', '12,5', 12.5],
  ['weight_reps', 'kg', '12.5', 12.5],
  ['weight_reps', 'kg', '0', 0],
  ['weight_reps', 'kg', '', null],
  ['weight_reps', 'kg', '12,', 12],
  ['weight_reps', 'kg', ',5', 0.5],
  ['weight_reps', 'kg', ',', null],
  ['weight_reps', 'kg', '-', undefined],
  ['weight_reps', 'reps', '1a', undefined],
  ['bodyweight_reps', 'kg', '-10', -10],
  ['bodyweight_reps', 'kg', '-', null],
  ['bodyweight_reps', 'kg', '--1', undefined],
  ['bodyweight_reps', 'reps', '-1', undefined],
  ['duration', 'durationSec', '45', 45],
  ['duration_weight', 'kg', '0', null],
  ['duration_weight', 'kg', '0,5', 0.5],
  ['duration_weight', 'kg', '-5', undefined],
] as const)('saisie %s %s « %s » : %s', (notation, field, text, expected) => {
  expect(readValue(notation, field, text)).toBe(expected)
})

const lunge: Exercise = {
  id: 'e',
  name: 'Fente',
  muscle: 'Quadriceps',
  notation: 'weight_reps',
  laterality: 'unilateral',
  tempo: { eccentric: 3, bottom: 1, concentric: 1, top: 0 },
  restSec: 120,
}

const legs: Template = {
  id: 't',
  name: 'Jambes',
  items: [
    {
      exerciseId: 'e',
      setTypes: ['warmup', 'normal', 'normal', 'failure'],
      tempo: { eccentric: 4, bottom: 0, concentric: 2, top: 1 },
      restSec: 60,
    },
  ],
}

test('entraînement depuis une séance : copies, tempo et repos de la séance, deux côtés', () => {
  let next = 0
  const workout = workoutFromTemplate(legs, [lunge], 72, 1000, () => String(next++))
  expect(workout).toMatchObject({
    templateId: 't',
    name: 'Jambes',
    location: '',
    startedAt: 1000,
    endedAt: null,
    bodyweightKg: 72,
  })
  const [item] = workout.items
  expect(item.exercise).toEqual({ ...lunge, tempo: legs.items[0].tempo, restSec: 60 })
  expect(item.sets.map((set) => set.type)).toEqual(legs.items[0].setTypes)
  const side = { done: false, actual: {}, next: {} }
  expect(workout.rest).toBeNull()
  expect(item.sets.map((set) => set.sides)).toEqual(Array(4).fill([side, side]))
  expect(new Set([workout.id, item.id, ...item.sets.map((s) => s.id)]).size).toBe(6)
})

test('réalisations d’une séance : nombre et dernière, quel que soit l’ordre', () => {
  const workouts = [
    { templateId: 't', startedAt: 20 },
    { templateId: 'x', startedAt: 30 },
    { templateId: 't', startedAt: 10 },
  ]
  expect(templateHistory(workouts, 't')).toEqual({ count: 2, lastStartedAt: 20 })
  expect(templateHistory(workouts, 'y')).toEqual({ count: 0, lastStartedAt: null })
})

test('durée écoulée', () => {
  expect(formatElapsed(-5000)).toBe('00:00')
  expect(formatElapsed(65_900)).toBe('01:05')
  expect(formatElapsed(3_600_000 + 4 * 60_000 + 5000)).toBe('1:04:05')
})

test('prévisionnel : par rang dans le type et par côté, réel corrigé par l’estimé', () => {
  let id = 0
  const start = (now: number) =>
    workoutFromTemplate(legs, [lunge], 72, now, () => String(id++))
  const past = start(1000)
  const [, first, second] = past.items[0].sets
  first.sides[0] = { done: true, actual: { kg: 10, reps: 8 }, next: { reps: 9 } }
  second.sides[1] = { done: true, actual: { kg: 12 }, next: {} }
  const workout = { ...past, startedAt: 2000 }
  const none = [undefined, undefined]
  expect(itemForecast([past], workout, workout.items[0])).toEqual([
    none,
    [{ kg: 10, reps: 9 }, undefined],
    [undefined, { kg: 12 }],
    none,
  ])
  // Rien d'antérieur à l'entraînement lui-même.
  expect(itemForecast([past], past, past.items[0])).toEqual([none, none, none, none])
})

test('prévisionnel : le plus récent des entraînements antérieurs, quel que soit leur ordre', () => {
  let id = 0
  const start = (now: number, kg?: number) => {
    const workout = workoutFromTemplate(legs, [lunge], 72, now, () => String(id++))
    if (kg !== undefined)
      workout.items[0].sets[1].sides[0] = { done: true, actual: { kg }, next: {} }
    return workout
  }
  const older = start(1000, 10)
  const newer = start(2000, 20)
  const workout = start(3000)
  for (const history of [
    [older, newer],
    [newer, older],
  ])
    expect(itemForecast(history, workout, workout.items[0])[1][0]).toEqual({ kg: 20 })
})

test('pause restante : jamais négative', () => {
  expect(restRemaining({ endsAt: 5000 }, 2000)).toBe(3000)
  expect(restRemaining({ endsAt: 5000 }, 9000)).toBe(0)
})

test('dernière fois : réel sans la correction, ressenti, rien pour l’incomparable', () => {
  let id = 0
  const start = (now: number) =>
    workoutFromTemplate(legs, [lunge], 72, now, () => String(id++))
  const past = start(1000)
  past.items[0].feeling = 'hard'
  past.items[0].sets[1].sides[0] = { done: true, actual: { kg: 20 }, next: { kg: 22 } }
  const workout = start(2000)
  workout.items[0].sets.push({ ...workout.items[0].sets[1], id: 'extra' })
  const item = workout.items[0]

  const last = lastTime([past], workout, item)!
  expect(last).toMatchObject({ startedAt: 1000, feeling: 'hard' })
  expect(last.sets[1][0]?.actual).toEqual({ kg: 20 })
  expect(last.sets[1][1]).toBeUndefined()
  expect(last.sets[4]).toEqual([undefined, undefined])
  expect(itemForecast([past], workout, item)[1][0]).toEqual({ kg: 22 })

  item.exercise = { ...item.exercise, notation: 'bodyweight_reps' }
  const changed = lastTime([past], workout, item)!
  expect(changed.feeling).toBe('hard')
  expect(changed.sets.flat().every((side) => side === undefined)).toBe(true)

  expect(lastTime([], workout, item)).toBeUndefined()
})
