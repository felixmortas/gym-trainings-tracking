import { useState } from 'preact/hooks'
import { ChoiceField, fromChoice, toChoice } from '../components/choice-field'
import { TimingFields } from '../components/timing-fields'
import type { Muscle } from '../domain/app-data'
import {
  brands,
  defaultLaterality,
  defaultNotation,
  defaultTiming,
  equipments,
  lateralityLabels,
  muscles,
  notationLabels,
  timingFrom,
  timingText,
} from '../domain/exercise'
import { closePage, isLeaving, type Page } from '../router'
import { store } from '../store'
import { addToDraft } from './template-editor'

function LabelledSelect<T extends string>(props: {
  label: string
  labels: Record<T, string>
  value: T
  onChange: (value: T) => void
}) {
  return (
    <label class="field">
      {props.label}
      <select value={props.value} onChange={(e) => props.onChange(e.currentTarget.value as T)}>
        {(Object.keys(props.labels) as T[]).map((key) => (
          <option key={key} value={key}>
            {props.labels[key]}
          </option>
        ))}
      </select>
    </label>
  )
}

export function ExerciseForm({ id, addTo }: Omit<Extract<Page, { kind: 'exercise' }>, 'kind'>) {
  const [exercise] = useState(() => store.data.peek().exercises.find((e) => e.id === id))
  const [name, setName] = useState(exercise?.name ?? '')
  const [muscle, setMuscle] = useState<Muscle | ''>(exercise?.muscle ?? '')
  const [equipment, setEquipment] = useState(() => toChoice(equipments, exercise?.equipment))
  const [brand, setBrand] = useState(() => toChoice(brands, exercise?.brand))
  const [notation, setNotation] = useState(exercise?.notation ?? defaultNotation)
  const [laterality, setLaterality] = useState(exercise?.laterality ?? defaultLaterality)
  const [timing, setTiming] = useState(() => timingText(exercise ?? defaultTiming))
  const [instructions, setInstructions] = useState(exercise?.instructions ?? '')
  const [incomplete, setIncomplete] = useState(false)
  const readOnly = store.readOnly.value

  function save() {
    if (isLeaving()) return
    if (name.trim() === '' || muscle === '') {
      setIncomplete(true)
      return
    }
    const savedId = store.saveExercise({
      id: exercise?.id,
      name,
      muscle,
      equipment: fromChoice(equipment),
      brand: fromChoice(brand),
      instructions,
      notation,
      laterality,
      ...timingFrom(timing, defaultTiming),
    })
    if (savedId === undefined) return
    if (addTo === 'template') addToDraft(savedId)
    const running = store.data.peek().current
    if (addTo === 'workout' && running) store.addExercise(running.id, savedId)
    closePage()
  }

  // Exercice disparu (supprimé ailleurs, adresse périmée) : l'enregistrer le recréerait.
  const missing =
    id !== null && (!exercise || !store.data.value.exercises.some((e) => e.id === id))

  return (
    <>
      <h1>{id === null ? 'Nouvel exercice' : 'Modifier l’exercice'}</h1>
      {missing ? (
        <p>Exercice introuvable.</p>
      ) : (
        <fieldset disabled={readOnly}>
          <label class="field">
            Nom
            <input
              type="text"
              autocomplete="off"
              value={name}
              onInput={(e) => setName(e.currentTarget.value)}
            />
          </label>
          <label class="field">
            Muscle principal
            <select value={muscle} onChange={(e) => setMuscle(e.currentTarget.value as Muscle | '')}>
              <option value="" disabled>
                Choisir…
              </option>
              {muscles.map((m) => (
                <option key={m} value={m}>
                  {m}
                </option>
              ))}
            </select>
          </label>
          <ChoiceField
            label="Équipement"
            emptyLabel="Aucun"
            list={equipments}
            value={equipment}
            onChange={setEquipment}
          />
          <ChoiceField
            label="Marque"
            emptyLabel="Aucun"
            list={brands}
            value={brand}
            onChange={setBrand}
          />
          <LabelledSelect
            label="Type de notation"
            labels={notationLabels}
            value={notation}
            onChange={setNotation}
          />
          <LabelledSelect
            label="Latéralité"
            labels={lateralityLabels}
            value={laterality}
            onChange={setLaterality}
          />
          <TimingFields value={timing} fallback={timingText(defaultTiming)} onChange={setTiming} />
          <label class="field">
            Instructions
            <textarea
              rows={4}
              value={instructions}
              onInput={(e) => setInstructions(e.currentTarget.value)}
            />
          </label>
        </fieldset>
      )}
      {incomplete && (
        <p class="error" role="alert">
          Le nom et le muscle principal sont obligatoires.
        </p>
      )}
      <div class="actions">
        <button type="button" onClick={closePage}>
          Annuler
        </button>
        <button type="button" class="primary" disabled={readOnly || missing} onClick={save}>
          Enregistrer
        </button>
      </div>
    </>
  )
}
