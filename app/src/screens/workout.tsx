import { useEffect, useState } from 'preact/hooks'
import { ChoiceField, fromChoice, toChoice } from '../components/choice-field'
import { Confirm } from '../components/confirm'
import type { Exercise, Feeling, Values, Workout, WorkoutItem } from '../domain/app-data'
import { formatDecimal } from '../domain/decimal'
import { setTypeLabels } from '../domain/exercise'
import {
  feelingLabels,
  formatElapsed,
  locations,
  readValue,
  sideLabels,
  valueFields,
  valueLabels,
} from '../domain/workout'
import { closePage, isLeaving } from '../router'
import { store } from '../store'
import type { DeepReadonly, SideRef } from '../store/create-store'

// L'intervalle ne fait que rafraîchir : la durée se calcule depuis le départ.
function Chrono({ startedAt }: { startedAt: number }) {
  const [, setNow] = useState(Date.now)
  useEffect(() => {
    const timer = setInterval(() => setNow(Date.now()), 500)
    return () => clearInterval(timer)
  }, [])
  return <span class="chrono">{formatElapsed(Date.now() - startedAt)}</span>
}

function Location({ workoutId, location }: { workoutId: string; location: string }) {
  const [choice, setChoice] = useState(() => toChoice(locations, location))
  // Le choix en cours reste tant qu'il correspond au lieu enregistré ; sinon le store reprend la main.
  const shown = fromChoice(choice) === location ? choice : toChoice(locations, location)
  return (
    <ChoiceField
      label="Lieu"
      emptyLabel="Choisir…"
      list={locations}
      value={shown}
      onChange={(value) => {
        setChoice(value)
        store.setLocation(workoutId, fromChoice(value))
      }}
    />
  )
}

function ValueInput(props: {
  side: SideRef
  notation: Exercise['notation']
  field: keyof Values
  value: number | undefined
  label: string
}) {
  const { side, notation, field, value = null, label } = props
  const [text, setText] = useState(() => formatDecimal(value))
  // Un texte partiel (« 12, », « - ») reste affiché tant que rien d'autre n'est enregistré.
  const shown = readValue(notation, field, text) === value ? text : formatDecimal(value)

  return (
    <input
      type="text"
      inputMode="decimal"
      autocomplete="off"
      aria-label={label}
      value={shown}
      onInput={(e) => {
        const input = e.currentTarget
        const read = readValue(notation, field, input.value)
        // Caractère invalide refusé à la frappe.
        if (read === undefined) input.value = shown
        else {
          setText(input.value)
          store.setValue(side, field, read)
        }
      }}
    />
  )
}

function Details({ exercise }: { exercise: DeepReadonly<Exercise> }) {
  const { equipment, brand, instructions } = exercise
  if (!equipment && !brand && !instructions) return null
  return (
    <details>
      <summary>Détails</summary>
      {equipment && <p>Équipement : {equipment}</p>}
      {brand && <p>Marque : {brand}</p>}
      {instructions && <p class="instructions">{instructions}</p>}
    </details>
  )
}

function Item({ workoutId, item }: { workoutId: string; item: DeepReadonly<WorkoutItem> }) {
  const { exercise } = item
  const fields = valueFields[exercise.notation]
  return (
    <li>
      <h3>{exercise.name}</h3>
      <Details exercise={exercise} />
      <div class="workout-set workout-head" aria-hidden="true">
        <span />
        <span>Type</span>
        <span class="values">
          {fields.map((field) => (
            <span key={field}>{valueLabels[field]}</span>
          ))}
        </span>
        <span>Fait</span>
      </div>
      {item.sets.map((set, index) =>
        set.sides.map((side, sideIndex) => {
          const ref = { workoutId, itemId: item.id, setId: set.id, side: sideIndex }
          const sideLabel = set.sides.length > 1 ? sideLabels[sideIndex] : ''
          const name = `Série ${index + 1} ${sideLabel}`.trim()
          return (
            <div key={`${set.id}-${sideIndex}`} class="workout-set">
              <span>
                {index + 1} {sideLabel}
              </span>
              <span class="type">{setTypeLabels[set.type]}</span>
              <span class="values">
                {fields.map((field) => (
                  <ValueInput
                    key={field}
                    side={ref}
                    notation={exercise.notation}
                    field={field}
                    value={side.actual[field]}
                    label={`${name} : ${valueLabels[field]}`}
                  />
                ))}
              </span>
              <label class="done">
                <input
                  type="checkbox"
                  aria-label={`${name} : réalisé`}
                  checked={side.done}
                  onChange={(e) => store.setDone(ref, e.currentTarget.checked)}
                />
              </label>
            </div>
          )
        }),
      )}
      <div class="actions" role="group" aria-label="Ressenti">
        {(Object.keys(feelingLabels) as Feeling[]).map((feeling) => (
          <button
            key={feeling}
            type="button"
            aria-pressed={item.feeling === feeling}
            onClick={() => store.toggleFeeling(workoutId, item.id, feeling)}
          >
            {feelingLabels[feeling]}
          </button>
        ))}
      </div>
    </li>
  )
}

function Running({ workout }: { workout: DeepReadonly<Workout> }) {
  const [abandoning, setAbandoning] = useState(false)
  const readOnly = store.readOnly.value

  function finish() {
    if (isLeaving()) return
    store.finishWorkout(workout.id)
    closePage()
  }

  return (
    <>
      <h1>{workout.name}</h1>
      <p>
        <Chrono startedAt={workout.startedAt} />{' '}
        {new Date(workout.startedAt).toLocaleDateString('fr-FR')}
      </p>
      <fieldset disabled={readOnly}>
        <Location workoutId={workout.id} location={workout.location} />
        <ul class="list">
          {workout.items.map((item) => (
            <Item key={item.id} workoutId={workout.id} item={item} />
          ))}
        </ul>
      </fieldset>
      <div class="actions">
        <button type="button" disabled={readOnly} onClick={() => setAbandoning(true)}>
          Abandonner
        </button>
        <button type="button" class="primary" disabled={readOnly} onClick={finish}>
          Terminer
        </button>
      </div>
      {abandoning && (
        <Confirm
          message="Abandonner l’entraînement ? Les saisies seront perdues."
          confirmLabel="Abandonner"
          onConfirm={() => {
            setAbandoning(false)
            store.abandonWorkout(workout.id)
            closePage()
          }}
          onCancel={() => setAbandoning(false)}
        />
      )}
    </>
  )
}

// Ne lit que l'entraînement : ni les exercices, ni les séances, ni le profil.
export function WorkoutPage() {
  const workout = store.data.value.current
  if (workout) return <Running key={workout.id} workout={workout} />
  // Terminé ou abandonné, le retour aux séances est en route.
  if (isLeaving()) return null
  return (
    <>
      <p>Aucun entraînement en cours.</p>
      <button type="button" onClick={closePage}>
        Retour
      </button>
    </>
  )
}
