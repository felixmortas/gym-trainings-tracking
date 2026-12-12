/** Lundi 0 h, heure locale, de la semaine située `weeksBack` semaines avant celle de `time`. */
function weekStart(time: number, weeksBack = 0): number {
  const date = new Date(time)
  const sinceMonday = (date.getDay() + 6) % 7
  // Calcul par jours du calendrier : insensible au changement d'heure.
  return new Date(
    date.getFullYear(),
    date.getMonth(),
    date.getDate() - sinceMonday - 7 * weeksBack,
  ).getTime()
}

const monthKey = (time: number) => {
  const date = new Date(time)
  return `${date.getFullYear()}-${date.getMonth()}`
}

/**
 * Entraînements de la semaine et du mois de `now`, et nombre de semaines consécutives avec au
 * moins un entraînement. Une semaine en cours encore vide ne casse pas la série.
 */
export function activityStats(workouts: readonly { readonly startedAt: number }[], now: number) {
  const weeks = workouts.map((w) => weekStart(w.startedAt))
  const trained = new Set(weeks)
  const thisWeek = weekStart(now)
  const first = trained.has(thisWeek) ? 0 : 1
  let streak = 0
  while (trained.has(weekStart(now, first + streak))) streak++

  return {
    week: weeks.filter((week) => week === thisWeek).length,
    month: workouts.filter((w) => monthKey(w.startedAt) === monthKey(now)).length,
    streak,
  }
}
