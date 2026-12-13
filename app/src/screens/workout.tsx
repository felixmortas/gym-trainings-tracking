import { useState } from 'preact/hooks'
import { ChoiceField, fromChoice, toChoice } from '../components/choice-field'
import { Confirm } from '../components/confirm'
import { ExercisePicker } from '../components/exercise-picker'
import { IconButton } from '../components/icon-button'
import { RestTimer } from '../components/rest-timer'
import { SetTypeField } from '../components/set-type-field'
import { TimingFields } from '../components/timing-fields'
import { useNow } from '../components/use-now'
import type {
  Exercise,
  Feeling,
  Values,
  Workout,
  WorkoutItem,
} from '../domain/app-data'
import { formatDecimal } from '../domain/decimal'
import {
  tempoPhases,
  timingFrom,
  timingText,
} from '../domain/exercise'
import {
  dateInputValue,
  estimateOf,
  feelingLabels,
  formatElapsed,
  lastTime,
  readValue,
  sideLabels,
  valueFields,
  valueLabels,
} from '../domain/workout'
import { closePage, isLeaving, openPage, pageHref, replacePage } from '../router'
import { store } from '../store'
import type { DeepReadonly } from '../store/create-store'

function Chrono({ startedAt }: { startedAt: number }) {
  return <span class="chrono">{formatElapsed(useNow() - startedAt)}</span>
}

function Location({ workoutId, location }: { workoutId: string; location: string }) {
  const locations = store.data.value.locations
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
      onCommit={() => store.saveLocation(workoutId)}
    />
  )
}

// Sert au réel comme à l'estimé.
function ValueInput(props: {
  notation: Exercise['notation']
  field: keyof Values
  value: number | undefined
  label: string
  placeholder?: number
  emptyText?: string // affiché sans valeur ni prévisionnel
  onValue: (value: number | null) => void
}) {
  const { notation, field, value = null, label, placeholder = null, emptyText, onValue } = props
  const [text, setText] = useState(() => formatDecimal(value))
  const [focused, setFocused] = useState(false)
  // Pendant la saisie, le texte tapé reste : un estimé effacé ne se re-remplit pas sous les
  // doigts. Ensuite, un texte partiel (« 12, », « - ») reste tant que rien d'autre n'est
  // enregistré.
  const shown =
    focused || readValue(notation, field, text) === value ? text : formatDecimal(value)

  return (
    <input
      type="text"
      inputMode="decimal"
      autocomplete="off"
      aria-label={label}
      placeholder={formatDecimal(placeholder) || emptyText}
      value={shown}
      onFocus={() => {
        setText(shown)
        setFocused(true)
      }}
      onBlur={() => setFocused(false)}
      onInput={(e) => {
        const input = e.currentTarget
        const read = readValue(notation, field, input.value)
        // Caractère invalide refusé à la frappe.
        if (read === undefined) input.value = shown
        else {
          setText(input.value)
          onValue(read)
        }
      }}
    />
  )
}

function Details({ exercise }: { exercise: DeepReadonly<Exercise> }) {
  const { equipment, brand, instructions } = exercise
  if (!equipment && !brand && !instructions) return null
  return (
    <details class="about">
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
  last: ReturnType<typeof lastTime>
  first: boolean
  final: boolean
}

function Item({ workoutId, item, last, first, final }: ItemProps) {
  const { exercise } = item
  const fields = valueFields[exercise.notation]
  const unilateral = exercise.laterality === 'unilateral'
  // Cases vides qui gardent les valeurs alignées sous les mêmes colonnes.
  const lead = (
    <>
      <span class="cell-remove" />
      <span class="cell-number" />
      <span class="cell-type" />
    </>
  )
  return (
    <li>
      <div class="title-row tinted">
        <IconButton
          icon="delete"
          label={`Retirer l’exercice ${exercise.name}`}
          onClick={() => store.removeExercise(workoutId, item.id)}
        />
        <h3>{exercise.name}</h3>
        <IconButton
          icon="up"
          label={`Monter ${exercise.name}`}
          disabled={first}
          onClick={() => store.moveExercise(workoutId, item.id, -1)}
        />
        <IconButton
          icon="down"
          label={`Descendre ${exercise.name}`}
          disabled={final}
          onClick={() => store.moveExercise(workoutId, item.id, 1)}
        />
      </div>
      {last && (
        <p class="last-time">
          Dernière fois : {new Date(last.startedAt).toLocaleDateString('fr-FR')}
          {last.feeling && (
            <>
              {' · '}
              <span class={`feeling ${last.feeling}`}>{feelingLabels[last.feeling]}</span>
            </>
          )}
        </p>
      )}
      <Details exercise={exercise} />
      <Timing workoutId={workoutId} item={item} />
      {item.sets.length > 0 && (
        <div class="workout-set workout-head" aria-hidden="true">
          {lead}
          {unilateral && <span class="cell-side" />}
          <span class="values">
            {fields.map((field) => (
              <span key={field}>{valueLabels[field]}</span>
            ))}
          </span>
          <span class="cell-done">Fait</span>
        </div>
      )}
      {item.sets.map((set, index) => (
        <div key={set.id} class="set-box" role="group" aria-label={`Série ${index + 1}`}>
          {last &&
            set.sides.map((_, sideIndex) => (
              <div key={`last-${sideIndex}`} class="workout-set past">
                <span class="cell-lead">{sideIndex === 0 && 'Dernière fois'}</span>
                {unilateral && <span class="cell-side">{sideLabels[sideIndex]}</span>}
                <span class="values">
                  {fields.map((field) => (
                    <span key={field}>
                      {formatDecimal(last.sets[index]?.[sideIndex]?.actual[field] ?? null) || '—'}
                    </span>
                  ))}
                </span>
                <span class="cell-done" />
              </div>
            ))}
          {set.sides.map((side, sideIndex) => {
            const ref = { workoutId, itemId: item.id, setId: set.id, side: sideIndex }
            const sideLabel = unilateral ? sideLabels[sideIndex] : ''
            const name = `Série ${index + 1} ${sideLabel}`.trim()
            const before = last?.sets[index]?.[sideIndex]
            const forecast = before && estimateOf(before)
            return (
              <div key={sideIndex} class="workout-set">
                {sideIndex === 0 ? (
                  <>
                    <span class="cell-remove">
                      <IconButton
                        icon="remove"
                        label={`Retirer la série ${index + 1}`}
                        onClick={() => store.removeSet(workoutId, item.id, set.id)}
                      />
                    </span>
                    <span class="cell-number">{index + 1}</span>
                    <span class="cell-type">
                      <SetTypeField
                        label={`Type de la série ${index + 1}`}
                        value={set.type}
                        onChange={(type) => store.setSetType(workoutId, item.id, set.id, type)}
                      />
                    </span>
                  </>
                ) : (
                  lead
                )}
                {unilateral && <span class="cell-side">{sideLabel}</span>}
                <span class="values">
                  {fields.map((field) => (
                    <ValueInput
                      key={field}
                      notation={exercise.notation}
                      field={field}
                      value={side.actual[field]}
                      placeholder={forecast?.[field]}
                      label={`${name} : ${valueLabels[field]}`}
                      onValue={(value) => store.setValue(ref, field, value)}
                    />
                  ))}
                </span>
                <label class="cell-done done">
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
          {set.sides.map((side, sideIndex) => {
            const ref = { workoutId, itemId: item.id, setId: set.id, side: sideIndex }
            const sideLabel = unilateral ? sideLabels[sideIndex] : ''
            const name = `Série ${index + 1} ${sideLabel}`.trim()
            const estimate = estimateOf(side)
            return (
              <div key={`next-${sideIndex}`} class="workout-set next">
                <span class="cell-lead">{sideIndex === 0 && 'Prochaine fois'}</span>
                {unilateral && <span class="cell-side">{sideLabel}</span>}
                <span class="values">
                  {fields.map((field) => (
                    <ValueInput
                      key={field}
                      notation={exercise.notation}
                      field={field}
                      value={estimate[field]}
                      emptyText="—"
                      label={`${name} : ${valueLabels[field]} prochaine fois`}
                      onValue={(value) => store.setEstimate(ref, field, value)}
                    />
                  ))}
                </span>
                <span class="cell-done" />
              </div>
            )
          })}
        </div>
      ))}
      <button type="button" class="add wide" onClick={() => store.addSet(workoutId, item.id)}>
        Ajouter une série
      </button>
      <div class="actions" role="group" aria-label="Ressenti">
        {(Object.keys(feelingLabels) as Feeling[]).map((feeling) => (
          <button
            key={feeling}
            type="button"
            class={`feeling ${feeling}`}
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

// En cours d'entraînement comme en correction.
function Exercises({
  workout,
  onCreate,
}: {
  workout: DeepReadonly<Workout>
  onCreate: () => void
}) {
  return (
    <>
      <ul class="list exercises">
        {workout.items.map((item, index) => (
          <Item
            key={item.id}
            workoutId={workout.id}
            item={item}
            last={lastTime(store.data.value.workouts, workout, item)}
            first={index === 0}
            final={index === workout.items.length - 1}
          />
        ))}
      </ul>
      <ExercisePicker
        onChoose={(exerciseId) => store.addExercise(workout.id, exerciseId)}
        onCreate={onCreate}
      />
    </>
  )
}

function Running({ workout }: { workout: DeepReadonly<Workout> }) {
  const [abandoning, setAbandoning] = useState(false)
  const readOnly = store.readOnly.value

  function finish() {
    if (isLeaving()) return
    store.finishWorkout(workout.id)
    replacePage(pageHref.report(workout.id))
  }

  return (
    <>
      {workout.rest && <RestTimer endsAt={workout.rest.endsAt} />}
      <h1>{workout.name}</h1>
      <p>
        <Chrono startedAt={workout.startedAt} />{' '}
        {new Date(workout.startedAt).toLocaleDateString('fr-FR')}
      </p>
      <fieldset disabled={readOnly}>
        <Location workoutId={workout.id} location={workout.location} />
        <Exercises
          workout={workout}
          onCreate={() => openPage(pageHref.exerciseForWorkout('templates', workout.id))}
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

/** Correction d'un entraînement terminé : chaque saisie est enregistrée, sans annulation. */
export function EditPage({ id }: { id: string }) {
  const workout = store.data.value.workouts.find((w) => w.id === id)

  if (!workout) {
    if (isLeaving()) return null
    return (
      <>
        <p>Entraînement introuvable.</p>
        <button type="button" onClick={closePage}>
          Retour
        </button>
      </>
    )
  }

  return (
    <>
      <h1>{workout.name}</h1>
      <fieldset disabled={store.readOnly.value}>
        <label class="field">
          Date
          <input
            type="date"
            value={dateInputValue(workout.startedAt)}
            onChange={(e) => {
              const input = e.currentTarget
              store.setWorkoutDate(workout.id, input.value)
              // Saisie refusée (champ effacé) : la date enregistrée revient.
              const saved = store.data.value.workouts.find((w) => w.id === id)
              if (saved) input.value = dateInputValue(saved.startedAt)
            }}
          />
        </label>
        <Location workoutId={workout.id} location={workout.location} />
        <Exercises
          workout={workout}
          onCreate={() => openPage(pageHref.exerciseForWorkout('activities', workout.id))}
        />
      </fieldset>
      <button type="button" class="primary wide" onClick={closePage}>
        Retour au compte-rendu
      </button>
    </>
  )
}
