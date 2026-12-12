import { useEffect, useState } from 'preact/hooks'
import { ChoiceField, fromChoice, toChoice } from '../components/choice-field'
import { Confirm } from '../components/confirm'
import { ExercisePicker } from '../components/exercise-picker'
import { TimingFields } from '../components/timing-fields'
import type {
  Exercise,
  Feeling,
  SetType,
  Values,
  Workout,
  WorkoutItem,
} from '../domain/app-data'
import { formatDecimal } from '../domain/decimal'
import {
  setTypeLabels,
  tempoPhases,
  timingFrom,
  timingText,
} from '../domain/exercise'
import {
  feelingLabels,
  formatElapsed,
  locations,
  readValue,
  sideLabels,
  valueFields,
  valueLabels,
} from '../domain/workout'
import { closePage, isLeaving, openPage, pageHref } from '../router'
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

function Timing({ workoutId, item }: { workoutId: string; item: DeepReadonly<WorkoutItem> }) {
  const { tempo, restSec } = item.exercise
  // Un champ laissé vide reprend la valeur qu'il avait à l'ouverture de la page.
  const [initial] = useState(() => ({ tempo, restSec }))
  const [text, setText] = useState(() => timingText(initial))
  const stored = timingText({ tempo, restSec })
  // La saisie reste affichée tant qu'elle correspond à ce qui est enregistré.
  const typed = timingText(timingFrom(text, initial))
  const shown = JSON.stringify(typed) === JSON.stringify(stored) ? text : stored

  return (
    <details>
      <summary>
        Tempo {tempoPhases.map((phase) => stored.tempo[phase]).join('-')} · Repos {stored.restSec} s
      </summary>
      <TimingFields
        value={shown}
        fallback={timingText(initial)}
        onChange={(value) => {
          setText(value)
          store.setTiming(workoutId, item.id, timingFrom(value, initial))
        }}
      />
    </details>
  )
}

type ItemProps = {
  workoutId: string
  item: DeepReadonly<WorkoutItem>
  first: boolean
  last: boolean
}

function Item({ workoutId, item, first, last }: ItemProps) {
  const { exercise } = item
  const fields = valueFields[exercise.notation]
  return (
    <li>
      <h3>{exercise.name}</h3>
      <Details exercise={exercise} />
      <Timing workoutId={workoutId} item={item} />
      {item.sets.length > 0 && (
        <div class="workout-set workout-head" aria-hidden="true">
          <span />
          <span class="values">
            {fields.map((field) => (
              <span key={field}>{valueLabels[field]}</span>
            ))}
          </span>
          <span>Fait</span>
        </div>
      )}
      {item.sets.map((set, index) => (
        <div key={set.id}>
          <div class="set">
            <span>Série {index + 1}</span>
            <select
              aria-label={`Type de la série ${index + 1}`}
              value={set.type}
              onChange={(e) =>
                store.setSetType(workoutId, item.id, set.id, e.currentTarget.value as SetType)
              }
            >
              {Object.entries(setTypeLabels).map(([type, label]) => (
                <option key={type} value={type}>
                  {label}
                </option>
              ))}
            </select>
            <button
              type="button"
              aria-label={`Retirer la série ${index + 1}`}
              onClick={() => store.removeSet(workoutId, item.id, set.id)}
            >
              ×
            </button>
          </div>
          {set.sides.map((side, sideIndex) => {
            const ref = { workoutId, itemId: item.id, setId: set.id, side: sideIndex }
            const sideLabel = set.sides.length > 1 ? sideLabels[sideIndex] : ''
            const name = `Série ${index + 1} ${sideLabel}`.trim()
            return (
              <div key={sideIndex} class="workout-set">
                <span>{sideLabel}</span>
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
          })}
        </div>
      ))}
      <button type="button" class="wide" onClick={() => store.addSet(workoutId, item.id)}>
        Ajouter une série
      </button>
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
      <div class="actions item-actions">
        <button
          type="button"
          disabled={first}
          onClick={() => store.moveExercise(workoutId, item.id, -1)}
        >
          Monter
        </button>
        <button
          type="button"
          disabled={last}
          onClick={() => store.moveExercise(workoutId, item.id, 1)}
        >
          Descendre
        </button>
        <button type="button" onClick={() => store.removeExercise(workoutId, item.id)}>
          Retirer l’exercice
        </button>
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
          {workout.items.map((item, index) => (
            <Item
              key={item.id}
              workoutId={workout.id}
              item={item}
              first={index === 0}
              last={index === workout.items.length - 1}
            />
          ))}
        </ul>
        <ExercisePicker
          onChoose={(exerciseId) => store.addExercise(workout.id, exerciseId)}
          onCreate={() => openPage(pageHref.exerciseForWorkout)}
        />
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

// L'affichage ne lit que l'entraînement : ni les séances, ni le profil. Les exercices ne
// servent qu'à la liste « Ajouter un exercice ».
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
