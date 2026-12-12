import { useEffect, useState } from 'preact/hooks'
import { formatMass } from '../domain/decimal'
import { workoutReport } from '../domain/report'
import { activityStats } from '../domain/stats'
import { formatElapsed } from '../domain/workout'
import { openPage, pageHref } from '../router'
import { store } from '../store'

// L'app reprise après l'arrière-plan peut avoir changé de semaine ou de mois.
function useResumedAt() {
  const [now, setNow] = useState(Date.now)
  useEffect(() => {
    const refresh = () => setNow(Date.now())
    document.addEventListener('visibilitychange', refresh)
    return () => document.removeEventListener('visibilitychange', refresh)
  }, [])
  return now
}

export function Activities() {
  const { workouts } = store.data.value
  const { week, month, streak } = activityStats(workouts, useResumedAt())

  return (
    <>
      <h1>Activités</h1>
      <dl class="summary">
        <dt>Cette semaine</dt>
        <dd>{week}</dd>
        <dt>Ce mois-ci</dt>
        <dd>{month}</dd>
        <dt>Semaines consécutives</dt>
        <dd>{streak}</dd>
      </dl>

      <h2>Mes entraînements</h2>
      {workouts.length === 0 && <p>Aucun entraînement.</p>}
      <ul class="list">
        {[...workouts]
          .sort((a, b) => b.startedAt - a.startedAt)
          .map((workout) => {
            const report = workoutReport(workout)
            const href = pageHref.report(workout.id)
            return (
              <li key={workout.id}>
                <a
                  class="workout-link"
                  href={href}
                  onClick={(e) => {
                    // openPage marque l'entrée d'historique : « retour » revient ici.
                    e.preventDefault()
                    openPage(href)
                  }}
                >
                  <h3>{report.name}</h3>
                  <div>
                    {new Date(report.startedAt).toLocaleDateString('fr-FR')} ·{' '}
                    {formatElapsed(report.durationMs)}
                  </div>
                  <div>
                    {report.sets.done} série{report.sets.done > 1 ? 's' : ''} ·{' '}
                    {formatMass(report.massKg)}
                  </div>
                </a>
              </li>
            )
          })}
      </ul>
    </>
  )
}
