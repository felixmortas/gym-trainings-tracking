import { Fragment } from 'preact'
import { useState } from 'preact/hooks'
import { Confirm } from '../components/confirm'
import { IconButton } from '../components/icon-button'
import { formatDecimal, formatMass } from '../domain/decimal'
import { setTypeLabels } from '../domain/exercise'
import { workoutReport } from '../domain/report'
import {
  feelingLabels,
  formatElapsed,
  sideLabels,
  valueFields,
  valueLabels,
} from '../domain/workout'
import { closePage, isLeaving, openPage, pageHref } from '../router'
import { store } from '../store'

export function Report({ id }: { id: string }) {
  const [deleting, setDeleting] = useState(false)
  const workout = store.data.value.workouts.find((w) => w.id === id)
  const readOnly = store.readOnly.value

  function remove() {
    if (isLeaving()) return
    setDeleting(false)
    // Passé en lecture seule entre-temps (autre fenêtre) : rien n'est supprimé, on reste là.
    if (store.readOnly.peek()) return
    store.deleteWorkout(id)
    closePage()
  }

  if (!workout) {
    // Supprimé, le retour est en route.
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

  const report = workoutReport(workout)
  return (
    <>
      <h1>{report.name}</h1>
      <p>
        {new Date(report.startedAt).toLocaleDateString('fr-FR')}
        {workout.location && ` · ${workout.location}`}
      </p>
      <dl class="summary">
        <dt>Durée</dt>
        <dd>{formatElapsed(report.durationMs)}</dd>
        <dt>Exercices</dt>
        <dd>
          {report.exercises.done} / {report.exercises.total}
        </dd>
        <dt>Séries</dt>
        <dd>
          {report.sets.done} / {report.sets.total}
        </dd>
        <dt>Masse totale</dt>
        <dd>{formatMass(report.massKg)}</dd>
      </dl>

      {report.muscles.length > 0 && (
        <>
          <h2>Séries par muscle</h2>
          <dl class="summary">
            {report.muscles.map(({ muscle, sets }) => (
              <Fragment key={muscle}>
                <dt>{muscle}</dt>
                <dd>{sets}</dd>
              </Fragment>
            ))}
          </dl>
        </>
      )}

      {report.details.length > 0 && <h2>Détail</h2>}
      <ul class="list">
        {report.details.map((item) => {
          const fields = valueFields[item.exercise.notation]
          return (
            <li key={item.id}>
              <h3>{item.exercise.name}</h3>
              <div>
                {item.feeling && (
                  <>
                    <span class={`feeling ${item.feeling}`}>{feelingLabels[item.feeling]}</span>
                    {' · '}
                  </>
                )}
                {formatMass(item.massKg)}
              </div>
              <table class="report-sets">
                <thead>
                  <tr>
                    <th scope="col">Série</th>
                    {fields.map((field) => (
                      <th key={field} scope="col">
                        {valueLabels[field]}
                      </th>
                    ))}
                  </tr>
                </thead>
                <tbody>
                  {item.sets.flatMap((set) =>
                    set.sides.map((side) => (
                      <tr key={`${set.id}-${side.index}`}>
                        <td>
                          {setTypeLabels[set.type]}
                          {item.exercise.laterality === 'unilateral' &&
                            ` ${sideLabels[side.index]}`}
                        </td>
                        {fields.map((field) => (
                          <td key={field}>{formatDecimal(side.values[field] ?? null) || '—'}</td>
                        ))}
                      </tr>
                    )),
                  )}
                </tbody>
              </table>
            </li>
          )
        })}
      </ul>

      <div class="actions end">
        <IconButton
          icon="edit"
          label="Modifier l’entraînement"
          disabled={readOnly}
          onClick={() => openPage(pageHref.edit(id))}
        />
        <IconButton
          icon="delete"
          label="Supprimer l’entraînement"
          disabled={readOnly}
          onClick={() => setDeleting(true)}
        />
      </div>
      {deleting && (
        <Confirm
          message={`Supprimer l’entraînement « ${report.name} » ?`}
          confirmLabel="Supprimer"
          danger
          onConfirm={remove}
          onCancel={() => setDeleting(false)}
        />
      )}
    </>
  )
}
