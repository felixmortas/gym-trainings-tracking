import { useState } from 'preact/hooks';
import { exerciseHistory, fmtNum, muscleHeat, weekStart, weeklyStreak, workoutVolume } from './calc.ts';
import { useDB } from './store.ts';

function Line({ pts }: { pts: number[] }) {
  if (pts.length < 2) return <div class="mut">Pas encore assez de séances pour un graphique.</div>;
  const W = 300, H = 90, lo = Math.min(...pts), hi = Math.max(...pts), r = hi - lo || 1;
  const xy = pts.map((v, i) => `${(i / (pts.length - 1)) * W},${H - 6 - ((v - lo) / r) * (H - 12)}`).join(' ');
  return <svg viewBox={`0 0 ${W} ${H}`} style="width:100%"><polyline points={xy} fill="none" stroke="#ff7a1a" stroke-width="2.5" /></svg>;
}

export function Stats() {
  const db = useDB(); const [sel, setSel] = useState('');
  const done = db.workouts.filter(w => w.endedAt);
  const wk = weekStart(Date.now());
  const thisWeek = done.filter(w => w.startedAt >= wk);
  const heat = Object.entries(muscleHeat(db)).sort((a, b) => b[1] - a[1]); const maxHeat = heat[0]?.[1] || 1;
  const hist = sel ? exerciseHistory(db, sel) : [];
  const pr = hist.reduce((b, h) => ({ weight: Math.max(b.weight, h.best.weight), e1rm: Math.max(b.e1rm, h.best.e1rm), volume: Math.max(b.volume, h.best.volume) }), { weight: 0, e1rm: 0, volume: 0 });
  return <>
    <h1>Stats</h1>
    <div class="card row" style="text-align:center">
      <div class="grow"><div class="chrono">{done.length}</div><div class="mut">séances</div></div>
      <div class="grow"><div class="chrono">{weeklyStreak(done)}</div><div class="mut">semaines d’affilée</div></div>
      <div class="grow"><div class="chrono">{thisWeek.length}</div><div class="mut">cette semaine</div></div>
    </div>
    <div class="card"><div class="mut">Volume cette semaine</div><b>{fmtNum(thisWeek.reduce((a, w) => a + workoutVolume(w), 0))} kg</b></div>
    <h2>Muscles travaillés (7 jours, séries)</h2>
    <div class="card">{heat.length === 0 ? <span class="mut">Rien sur les 7 derniers jours.</span> : heat.map(([m, n]) => <div class="row" style="margin:4px 0"><span style="width:110px">{m}</span><div class="grow"><div class="bar" style={{ width: `${(n / maxHeat) * 100}%` }} /></div><span class="mut" style="width:28px;text-align:right">{n}</span></div>)}</div>
    <h2>Progression par exercice</h2>
    <select value={sel} onChange={e => setSel((e.target as HTMLSelectElement).value)}><option value="">Choisir un exercice…</option>{db.exercises.map(e => <option value={e.id}>{e.name}</option>)}</select>
    {sel && <div class="card" style="margin-top:10px">
      {hist.length === 0 ? <span class="mut">Aucune donnée pour cet exercice.</span> : <>
        <div class="row" style="text-align:center">
          <div class="grow"><b class="pr">{fmtNum(pr.weight)}</b><div class="mut">PR poids (kg)</div></div>
          <div class="grow"><b class="pr">{fmtNum(pr.e1rm)}</b><div class="mut">PR 1RM est.</div></div>
          <div class="grow"><b class="pr">{fmtNum(pr.volume)}</b><div class="mut">PR volume série</div></div></div>
        <div class="mut" style="margin-top:8px">1RM estimé par séance (Epley)</div>
        <Line pts={hist.map(h => h.best.e1rm)} />
        {[...hist].reverse().slice(0, 8).map(h => <div class="mut">{new Date(h.date).toLocaleDateString('fr-FR')} · 1RM {fmtNum(h.best.e1rm)} · max {fmtNum(h.best.weight)} kg</div>)}
      </>}</div>}
  </>;
}
