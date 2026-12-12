import { expect, test } from 'vitest'
import { defaultTiming, templateItemFor, templatesUsing, timingFrom, timingText } from './exercise'

const exercise = { id: 'e1', tempo: { eccentric: 3, bottom: 1, concentric: 1, top: 0 }, restSec: 120 }

test('ligne de séance : tempo et repos de l’exercice, 3 séries normales', () => {
  expect(templateItemFor(exercise)).toEqual({
    exerciseId: 'e1',
    setTypes: ['normal', 'normal', 'normal'],
    tempo: exercise.tempo,
    restSec: 120,
  })
})

test('tempo ou repos vidé : valeur de repli ; 0 est une valeur', () => {
  const text = timingText(exercise)
  text.tempo.eccentric = ''
  text.tempo.bottom = '0'
  text.restSec = ''
  expect(timingFrom(text, defaultTiming)).toEqual({
    tempo: { eccentric: 4, bottom: 0, concentric: 1, top: 0 },
    restSec: 90,
  })
  // Dans une séance, le repli est l'exercice, pas les valeurs par défaut.
  expect(timingFrom(text, exercise)).toEqual({
    tempo: { eccentric: 3, bottom: 0, concentric: 1, top: 0 },
    restSec: 120,
  })
})

test('séances qui utilisent un exercice', () => {
  const used = { items: [{ exerciseId: 'e1' }] }
  expect(templatesUsing([used, { items: [] }], 'e1')).toEqual([used])
})
