import { useEffect, useState } from 'preact/hooks';
import type { DB, Exercise, Routine, SetLog, Workout } from './types.ts';
import { MEASURES } from './types.ts';
import { exerciseHistory } from './calc.ts';

const KEY = 'muscu-db-v1';
const empty = (): DB => ({ version: 1, exercises: [], routines: [], workouts: [], active: null });
function load(): DB {
  try { const raw = localStorage.getItem(KEY); if (raw) return { ...empty(), ...JSON.parse(raw) }; } catch { /* base corrompue : on repart de zéro, l'export JSON sert de sauvegarde */ }
  return empty();
}
let db = load();
const subs = new Set<() => void>();
export const uid = () => Math.random().toString(36).slice(2, 10) + Date.now().toString(36);
export const get = () => db;
export function update(fn: (d: DB) => void) {
  const next = structuredClone(db); fn(next); db = next;
  localStorage.setItem(KEY, JSON.stringify(db));
  subs.forEach(s => s());
}
export function replaceAll(d: DB) { update(x => Object.assign(x, empty(), d)); }
export function useDB() {
  const [, tick] = useState(0);
  useEffect(() => { const f = () => tick(n => n + 1); subs.add(f); return () => void subs.delete(f); }, []);
  return db;
}
navigator.storage?.persist?.(); // demande que le navigateur ne purge pas les données

export const exById = (d: DB, id: string): Exercise | undefined => d.exercises.find(e => e.id === id);

/** Séries pré-remplies depuis la dernière séance de cet exercice (poids/reps de la même série). */
export function prefillSets(d: DB, exerciseId: string, count: number): SetLog[] {
  const last = exerciseHistory(d, exerciseId).at(-1)?.sets.filter(s => s.type !== 'warmup') ?? [];
  return Array.from({ length: count }, (_, i) => {
    const p = last[Math.min(i, last.length - 1)];
    return { type: 'normal' as const, kg: p?.kg, reps: p?.reps, durationSec: p?.durationSec, distanceM: p?.distanceM, calories: p?.calories, done: false };
  });
}
export function startWorkout(routine?: Routine) {
  update(d => {
    if (d.active) return;
    d.active = {
      id: uid(), name: routine?.name ?? 'Séance libre', routineId: routine?.id, startedAt: Date.now(), pausedMs: 0,
      exercises: (routine?.items ?? []).filter(i => exById(d, i.exerciseId)).map(i => ({ exerciseId: i.exerciseId, sets: prefillSets(d, i.exerciseId, i.sets) })),
    };
  });
}
export const emptySet = (): SetLog => ({ type: 'normal', done: false });
export function finishWorkout() {
  update(d => {
    const w = d.active; if (!w) return;
    if (w.pausedAt) { w.pausedMs += Date.now() - w.pausedAt; w.pausedAt = undefined; }
    w.endedAt = Date.now(); w.restSince = undefined;
    // on ne garde que les séries faites ; les exercices vides disparaissent
    w.exercises = w.exercises.map(e => ({ ...e, sets: e.sets.filter(s => s.done) })).filter(e => e.sets.length);
    d.workouts.push(w); d.active = null;
  });
}
export const measureCols = (d: DB, exerciseId: string) => MEASURES[exById(d, exerciseId)?.measure ?? 'reps-kg'].cols;
export type { Workout };
