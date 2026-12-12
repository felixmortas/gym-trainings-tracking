import { expect, test } from 'vitest'
import type { Exercise, SetType, Values, Workout, WorkoutItem } from './app-data'
import { workoutReport } from './report'

const press: Exercise = {
  id: 'e',
  name: 'Développé',
  muscle: 'Pectoraux',
  notation: 'weight_reps',
  laterality: 'bilateral',
  tempo: { eccentric: 3, bottom: 1, concentric: 1, top: 0 },
  restSec: 90,
}

// Un côté : valeurs s'il est réalisé, null sinon.
const item = (
  changes: Partial<Exercise>,
  ...sets: [SetType, ...(Values | null)[]][]
): WorkoutItem => ({
  id: 'i',
  exercise: { ...press, ...changes },
  sets: sets.map(([type, ...sides], index) => ({
    id: String(index),
    type,
    sides: sides.map((values) => ({ done: values !== null, actual: values ?? {}, next: {} })),
  })),
})

const report = (items: WorkoutItem[], bodyweightKg: number | null = 80) => {
  const workout: Workout = {
    id: 'w',
    templateId: 't',
    name: 'Haut',
    location: '',
    startedAt: 1000,
    endedAt: 61_000,
    bodyweightKg,
    rest: null,
    items,
  }
  return workoutReport(workout)
}

test('échauffement : hors tonnage et compteurs, visible dans le détail', () => {
  const result = report([
    item(
      {},
      ['warmup', { kg: 20, reps: 10 }],
      ['normal', { kg: 50, reps: 8 }],
      ['drop', { kg: 40, reps: 5 }],
      ['amrap', { kg: 30, reps: 10 }],
      ['failure', { kg: 20, reps: 5 }],
      ['normal', null],
    ),
    item({ muscle: 'Dos' }, ['warmup', { kg: 20, reps: 10 }]),
  ])
  expect(result).toMatchObject({
    name: 'Haut',
    startedAt: 1000,
    durationMs: 60_000,
    massKg: 1000,
    exercises: { done: 1, total: 2 },
    sets: { done: 4, total: 5 },
  })
  expect(result.muscles).toEqual([{ muscle: 'Pectoraux', sets: 4 }])
  expect(result.details.map((i) => i.sets.map((s) => s.type))).toEqual([
    ['warmup', 'normal', 'drop', 'amrap', 'failure'],
    ['warmup'],
  ])
})

test('unilatéral : une série, tonnage des côtés réalisés, jamais doublé', () => {
  const side = { kg: 10, reps: 8 }
  const result = report([
    item(
      { equipment: 'haltères', laterality: 'unilateral' },
      ['normal', side, side],
      ['normal', null, side],
    ),
  ])
  expect(result.massKg).toBe(240)
  expect(result.sets).toEqual({ done: 2, total: 2 })
  expect(result.details[0]!.sets[1]!.sides).toEqual([{ index: 1, values: side }])
})

test.each([
  ['haltères bilatéraux', { equipment: 'haltères' }, { kg: 10, reps: 8 }, 80, 160],
  ['poids unique', { equipment: 'poids unique' }, { kg: 10, reps: 8 }, 80, 80],
  ['assisté', { notation: 'bodyweight_reps' }, { kg: -10, reps: 10 }, 80, 700],
  ['poids du corps seul', { notation: 'bodyweight_reps' }, { kg: 0, reps: 10 }, 80, 800],
  ['charge absente', { notation: 'bodyweight_reps' }, { reps: 10 }, 80, 800],
  ['assistance excessive', { notation: 'bodyweight_reps' }, { kg: -90, reps: 10 }, 80, 0],
  ['poids inconnu', { notation: 'bodyweight_reps' }, { kg: 5, reps: 10 }, null, 50],
  [
    'haltères au poids du corps',
    { notation: 'bodyweight_reps', equipment: 'haltères' },
    { kg: 5, reps: 10 },
    80,
    900,
  ],
  ['durée', { notation: 'duration' }, { durationSec: 45 }, 80, 0],
  ['durée + charge', { notation: 'duration_weight' }, { durationSec: 45, kg: 20 }, 80, 0],
  ['sans reps', {}, { kg: 50 }, 80, 0],
  ['sans kg', {}, { reps: 8 }, 80, 0],
] as const)('tonnage, %s', (_, changes, values, bodyweightKg, mass) => {
  const result = report([item(changes, ['normal', values])], bodyweightKg)
  expect(result.massKg).toBe(mass)
  expect(result.sets).toEqual({ done: 1, total: 1 })
})

test('rien de réalisé : 0 sur le total, aucun muscle, détail vide', () => {
  expect(report([item({}, ['normal', null], ['normal', null])])).toMatchObject({
    massKg: 0,
    exercises: { done: 0, total: 1 },
    sets: { done: 0, total: 2 },
    muscles: [],
    details: [],
  })
})

test('séries par muscle : cumulées, dans l’ordre de la liste', () => {
  const done: [SetType, Values] = ['normal', { kg: 1, reps: 1 }]
  const result = report([
    item({ muscle: 'Dos' }, done),
    { ...item({}, done), feeling: 'hard' },
    item({ muscle: 'Dos' }, done, done),
  ])
  expect(result.details.map((i) => [i.massKg, i.feeling])).toEqual([
    [1, undefined],
    [1, 'hard'],
    [2, undefined],
  ])
  expect(result.muscles).toEqual([
    { muscle: 'Pectoraux', sets: 1 },
    { muscle: 'Dos', sets: 3 },
  ])
})
