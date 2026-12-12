import { Fragment } from 'preact'
import { formatDecimal } from '../domain/decimal'
import { setTypeLabels } from '../domain/exercise'
import { workoutReport } from '../domain/report'
import {
  feelingLabels,
  formatElapsed,
  sideLabels,
  valueFields,
  valueLabels,
} from '../domain/workout'
import { closePage } from '../router'
import { store } from '../store'

const formatMass = (kg: number) => `${formatDecimal(Math.round(kg * 100) / 100)} kg`

export function Report({ id }: { id: string }) {
  const workout = store.data.value.workouts.find((w) => w.id === id)

  if (!workout) {
    return (
      <>
        <p>Entraînement introuvable.</p>
        <button type="button" onClick={closePage}>
          Retour aux séances
        </button>
      </>
    )
  }

  const report = workoutReport(workout)
  return (
    <>
      <h1>{report.name}</h1>
      <p>{new Date(report.startedAt).toLocaleDateString('fr-FR')}</p>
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
                {item.feeling && `Ressenti : ${feelingLabels[item.feeling]} · `}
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
    </>
  )
}
