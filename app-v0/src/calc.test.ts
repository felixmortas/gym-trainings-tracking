import test from 'node:test';
import assert from 'node:assert/strict';
import { e1rm, weeklyStreak, workoutVolume, activeMs, weekStart } from './calc.ts';
import type { Workout } from './types.ts';
const w = (startedAt: number, sets: any[] = []): Workout => ({ id: String(startedAt), name: '', startedAt, endedAt: startedAt + 1, pausedMs: 0, exercises: [{ exerciseId: 'a', sets }] });
test('e1rm Epley', () => { assert.equal(e1rm(100, 1), 100); assert.ok(Math.abs(e1rm(100, 5) - 116.666) < 0.01); assert.equal(e1rm(0, 5), 0); });
test('volume ignore échauffement et séries non faites', () => {
  assert.equal(workoutVolume(w(1, [{ type: 'normal', kg: 50, reps: 10, done: true }, { type: 'warmup', kg: 20, reps: 10, done: true }, { type: 'normal', kg: 50, reps: 10, done: false }])), 500);
});
test('durée active retire les pauses', () => { assert.equal(activeMs({ ...w(0), endedAt: 10000, pausedMs: 3000 }), 7000); });
test('streak hebdo', () => {
  const now = new Date(2026, 0, 14, 12).getTime(), D = 86400000, mon = weekStart(now);
  assert.equal(weeklyStreak([w(mon + D), w(mon - 6 * D), w(mon - 13 * D)], now), 3);
  assert.equal(weeklyStreak([w(mon - 20 * D)], now), 0);
});
