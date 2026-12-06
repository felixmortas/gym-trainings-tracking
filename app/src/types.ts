export type SetType = 'normal' | 'warmup' | 'drop' | 'cluster' | 'amrap' | 'emom' | 'failure';
export const SET_TYPES: Record<SetType, { badge: string; label: string }> = {
  normal: { badge: 'N', label: 'Normale' }, warmup: { badge: 'W', label: 'Échauffement' },
  drop: { badge: 'D', label: 'Drop set' }, cluster: { badge: 'C', label: 'Cluster' },
  amrap: { badge: 'A', label: 'AMRAP' }, emom: { badge: 'E', label: 'EMOM' }, failure: { badge: 'F', label: 'Échec' },
};
export type Field = 'kg' | 'reps' | 'durationSec' | 'distanceM' | 'calories';
export type Measure = 'reps-kg' | 'bodyweight-reps' | 'weighted-bw' | 'assisted-bw' | 'time' | 'time-kg' | 'distance-time' | 'distance-kg' | 'reps-unilateral' | 'kcal-time';
const kg = { key: 'kg' as Field, label: 'kg' }, reps = { key: 'reps' as Field, label: 'reps' };
const dur = { key: 'durationSec' as Field, label: 'sec' }, dist = { key: 'distanceM' as Field, label: 'm' };
export const MEASURES: Record<Measure, { label: string; cols: { key: Field; label: string }[] }> = {
  'reps-kg': { label: 'Poids × reps', cols: [kg, reps] },
  'bodyweight-reps': { label: 'Poids du corps (reps)', cols: [reps] },
  'weighted-bw': { label: 'Lesté (kg ajoutés × reps)', cols: [{ key: 'kg', label: '+kg' }, reps] },
  'assisted-bw': { label: 'Assisté (kg d’aide × reps)', cols: [{ key: 'kg', label: '−kg' }, reps] },
  time: { label: 'Durée', cols: [dur] },
  'time-kg': { label: 'Poids × durée', cols: [kg, dur] },
  'distance-time': { label: 'Distance × durée', cols: [dist, dur] },
  'distance-kg': { label: 'Distance × poids', cols: [dist, kg] },
  'reps-unilateral': { label: 'Reps par côté', cols: [{ key: 'reps', label: 'reps/côté' }] },
  'kcal-time': { label: 'Calories × durée', cols: [{ key: 'calories', label: 'kcal' }, dur] },
};
export const MUSCLES = ['Pectoraux', 'Dos', 'Épaules', 'Biceps', 'Triceps', 'Avant-bras', 'Quadriceps', 'Ischios', 'Fessiers', 'Mollets', 'Abdos', 'Lombaires', 'Cardio', 'Corps entier'] as const;
export type Muscle = (typeof MUSCLES)[number];
export interface Exercise { id: string; name: string; muscle: Muscle; measure: Measure; notes?: string }
export interface SetLog { type: SetType; kg?: number; reps?: number; durationSec?: number; distanceM?: number; calories?: number; done: boolean }
export interface RoutineItem { exerciseId: string; sets: number; targetReps?: string }
export interface Routine { id: string; name: string; items: RoutineItem[] }
export interface WorkoutExercise { exerciseId: string; sets: SetLog[] }
export interface Workout {
  id: string; name: string; routineId?: string; startedAt: number; endedAt?: number;
  pausedMs: number; pausedAt?: number; restSince?: number; exercises: WorkoutExercise[]; notes?: string;
}
export interface DB { version: 1; exercises: Exercise[]; routines: Routine[]; workouts: Workout[]; active: Workout | null }
