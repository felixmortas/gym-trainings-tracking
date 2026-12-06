import type { DB, Exercise, SetLog, Workout } from './types.ts';

/** 1RM estimé (Epley). 1 rep = poids soulevé. */
export const e1rm = (kg: number, reps: number) => (reps <= 0 || kg <= 0 ? 0 : reps === 1 ? kg : kg * (1 + reps / 30));
export const isWork = (s: SetLog) => s.done && s.type !== 'warmup';
export const setVolume = (s: SetLog) => (isWork(s) ? (s.kg ?? 0) * (s.reps ?? 0) : 0);
export const workoutVolume = (w: Workout) => w.exercises.reduce((a, e) => a + e.sets.reduce((b, s) => b + setVolume(s), 0), 0);
export const workingSets = (w: Workout) => w.exercises.reduce((a, e) => a + e.sets.filter(isWork).length, 0);
export const activeMs = (w: Workout, now = Date.now()) => Math.max(0, (w.endedAt ?? w.pausedAt ?? now) - w.startedAt - w.pausedMs);

export interface Best { weight: number; e1rm: number; volume: number }
export const bestOf = (sets: SetLog[]): Best => sets.filter(isWork).reduce<Best>((b, s) => ({
  weight: Math.max(b.weight, s.kg ?? 0),
  e1rm: Math.max(b.e1rm, e1rm(s.kg ?? 0, s.reps ?? 0)),
  volume: Math.max(b.volume, setVolume(s)),
}), { weight: 0, e1rm: 0, volume: 0 });

/** Historique d'un exercice : une entrée par séance terminée, chronologique. */
export function exerciseHistory(db: DB, id: string) {
  return db.workouts.filter(w => w.endedAt).sort((a, b) => a.startedAt - b.startedAt).flatMap(w => {
    const sets = w.exercises.filter(e => e.exerciseId === id).flatMap(e => e.sets);
    return sets.some(isWork) ? [{ date: w.startedAt, workoutId: w.id, best: bestOf(sets), sets }] : [];
  });
}
/** PR battus par la séance `w` par rapport aux séances précédentes. */
export function newRecords(db: DB, w: Workout) {
  const prev = db.workouts.filter(x => x.endedAt && x.id !== w.id && x.startedAt < w.startedAt);
  const out: { exerciseId: string; kind: 'poids' | '1RM' | 'volume'; value: number }[] = [];
  for (const e of w.exercises) {
    const before = bestOf(prev.flatMap(x => x.exercises.filter(y => y.exerciseId === e.exerciseId).flatMap(y => y.sets)));
    const now = bestOf(e.sets);
    if (before.volume === 0 && before.weight === 0) continue; // première fois : pas de « record »
    if (now.weight > before.weight) out.push({ exerciseId: e.exerciseId, kind: 'poids', value: now.weight });
    if (now.e1rm > before.e1rm + 1e-9) out.push({ exerciseId: e.exerciseId, kind: '1RM', value: now.e1rm });
    if (now.volume > before.volume) out.push({ exerciseId: e.exerciseId, kind: 'volume', value: now.volume });
  }
  return out;
}

const DAY = 86400000;
/** Lundi 00:00 (local) de la semaine contenant `t`. */
export function weekStart(t: number) { const d = new Date(t); d.setHours(0, 0, 0, 0); d.setDate(d.getDate() - ((d.getDay() + 6) % 7)); return d.getTime(); }
/** Série de semaines consécutives avec ≥ 1 séance, qui finit cette semaine ou la précédente. */
export function weeklyStreak(workouts: Workout[], now = Date.now()) {
  const weeks = new Set(workouts.filter(w => w.endedAt).map(w => weekStart(w.startedAt)));
  let w = weekStart(now); if (!weeks.has(w)) w -= 7 * DAY;
  let n = 0; while (weeks.has(w)) { n++; const d = new Date(w); d.setDate(d.getDate() - 7); w = d.getTime(); }
  return n;
}
/** Séries de travail par muscle sur les `days` derniers jours (carte de chaleur). */
export function muscleHeat(db: DB, days = 7, now = Date.now()) {
  const byId = new Map<string, Exercise>(db.exercises.map(e => [e.id, e]));
  const heat: Record<string, number> = {};
  for (const w of db.workouts) if (w.endedAt && now - w.startedAt <= days * DAY)
    for (const e of w.exercises) { const m = byId.get(e.exerciseId)?.muscle; if (m) heat[m] = (heat[m] ?? 0) + e.sets.filter(isWork).length; }
  return heat;
}
export const fmtDur = (ms: number) => { const s = Math.floor(ms / 1000), h = Math.floor(s / 3600), m = Math.floor(s / 60) % 60; return (h ? h + ':' + String(m).padStart(2, '0') : String(m)) + ':' + String(s % 60).padStart(2, '0'); };
export const fmtNum = (n: number) => String(Math.round(n * 10) / 10).replace('.', ',');
