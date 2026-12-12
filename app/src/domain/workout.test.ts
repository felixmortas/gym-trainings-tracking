import { expect, test } from 'vitest'
import type { Exercise, Template } from './app-data'
import { formatElapsed, readValue, templateHistory, workoutFromTemplate } from './workout'

test.each([
  ['weight_reps', 'kg', '12,5', 12.5],
  ['weight_reps', 'kg', '12.5', 12.5],
  ['weight_reps', 'kg', '0', 0],
  ['weight_reps', 'kg', '', null],
  ['weight_reps', 'kg', '12,', null],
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
  const side = { done: false, actual: {} }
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
