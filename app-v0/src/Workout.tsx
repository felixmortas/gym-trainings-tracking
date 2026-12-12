import { useEffect, useState } from 'preact/hooks';
import { activeMs, fmtDur, newRecords, fmtNum, workingSets, workoutVolume } from './calc.ts';
import { emptySet, exById, finishWorkout, get, measureCols, startWorkout, update, useDB } from './store.ts';
import { SET_TYPES, type SetLog, type SetType } from './types.ts';

const ORDER = Object.keys(SET_TYPES) as SetType[];
function useNow() { const [n, setN] = useState(Date.now()); useEffect(() => { const t = setInterval(() => setN(Date.now()), 500); return () => clearInterval(t); }, []); return n; }

export function Today({ goProgram }: { goProgram: () => void }) {
  const db = useDB();
  if (db.active) return <Live />;
  const last = db.workouts.filter(w => w.endedAt).sort((a, b) => b.startedAt - a.startedAt)[0];
  return <>
    <h1>Nouvelle séance</h1>
    <button class="pri" style="width:100%;margin-bottom:12px" onClick={() => startWorkout()}>Séance libre (vide)</button>
    <h2>Depuis une routine</h2>
    {db.routines.length === 0 && <div class="card mut">Aucune routine. Crée tes exercices puis tes routines dans l’onglet <a href="#" onClick={e => { e.preventDefault(); goProgram(); }}>Programme</a>.</div>}
    {db.routines.map(r => <div class="card row" key={r.id}>
      <div class="grow"><b>{r.name}</b><div class="mut">{r.items.length} exercice(s)</div></div>
      <button class="pri" onClick={() => startWorkout(r)}>Démarrer</button></div>)}
    {last && <p class="mut">Dernière séance : {last.name}, {new Date(last.startedAt).toLocaleDateString('fr-FR')}</p>}
  </>;
}

function Live() {
  const db = useDB(); const w = db.active!; const now = useNow();
  const [adding, setAdding] = useState(false);
  const paused = !!w.pausedAt;
  const mut = (fn: (w: NonNullable<typeof db.active>) => void) => update(d => fn(d.active!));
  const togglePause = () => mut(a => { if (a.pausedAt) { a.pausedMs += Date.now() - a.pausedAt; a.pausedAt = undefined; } else a.pausedAt = Date.now(); });
  const finish = () => {
    const done = w.exercises.reduce((n, e) => n + e.sets.filter(s => s.done).length, 0);
    if (!done) { if (confirm('Aucune série validée. Abandonner cette séance ?')) update(d => { d.active = null; }); return; }
    if (!confirm('Terminer la séance ?')) return;
    finishWorkout();
    const saved = get().workouts.at(-1)!; const recs = newRecords(get(), saved);
    const txt = recs.map(r => `${exById(get(), r.exerciseId)?.name} : record de ${r.kind} (${fmtNum(r.value)})`).join('\n');
    alert(`Séance enregistrée : ${fmtDur(activeMs(saved))}, ${workingSets(saved)} séries, volume ${fmtNum(workoutVolume(saved))} kg` + (txt ? `\n\n🏆 Records\n${txt}` : ''));
  };
  return <>
    <div class="row"><input value={w.name} onInput={e => mut(a => { a.name = (e.target as HTMLInputElement).value; })} style="font-weight:700" /></div>
    <div class="card row">
      <div class="grow"><div class="chrono">{fmtDur(activeMs(w, now))}</div><div class="mut">{paused ? 'En pause' : 'Durée de séance'}</div></div>
      <button onClick={togglePause}>{paused ? 'Reprendre' : 'Pause'}</button>
    </div>
    <div class="card row">
      <div class="grow"><div class="chrono">{w.restSince ? fmtDur(now - w.restSince) : '0:00'}</div><div class="mut">Repos (chrono relancé à chaque série validée)</div></div>
      <button onClick={() => mut(a => { a.restSince = Date.now(); })}>Reset</button>
    </div>
    {w.exercises.map((we, ei) => {
      const ex = exById(db, we.exerciseId); const cols = measureCols(db, we.exerciseId);
      return <div class="card" key={ei}>
        <div class="row"><b class="grow">{ex?.name ?? '(exercice supprimé)'}</b>
          <button class="ghost bad" onClick={() => confirm('Retirer cet exercice ?') && mut(a => { a.exercises.splice(ei, 1); })}>Retirer</button></div>
        {we.sets.map((s, si) => <div class={'set' + (s.done ? ' done' : '')} key={si}>
          <button class="badge" title={SET_TYPES[s.type].label} onClick={() => mut(a => { const t = a.exercises[ei].sets[si]; t.type = ORDER[(ORDER.indexOf(t.type) + 1) % ORDER.length]; })}>{SET_TYPES[s.type].badge}</button>
          {cols.map(c => <input type="number" inputMode="decimal" placeholder={c.label} value={s[c.key] ?? ''}
            onInput={e => { const v = (e.target as HTMLInputElement).value; mut(a => { (a.exercises[ei].sets[si] as any)[c.key] = v === '' ? undefined : Number(v.replace(',', '.')); }); }} />)}
          <button class={'chk' + (s.done ? ' on' : '')} onClick={() => mut(a => { const t = a.exercises[ei].sets[si]; t.done = !t.done; if (t.done) a.restSince = Date.now(); })}>✓</button>
          <button class="ghost bad" aria-label="Supprimer la série" onClick={() => mut(a => { a.exercises[ei].sets.splice(si, 1); })}>✕</button>
        </div>)}
        <button style="width:100%" onClick={() => mut(a => { const sets = a.exercises[ei].sets, p = sets.at(-1); sets.push(p ? { ...p, done: false } : emptySet()); })}>+ Série</button>
        <div class="mut" style="margin-top:6px">Touche la pastille pour changer le type de série ({ORDER.map(t => SET_TYPES[t].badge + '=' + SET_TYPES[t].label).join(', ')}).</div>
      </div>;
    })}
    {adding
      ? <div class="card"><b>Ajouter un exercice</b>
        {db.exercises.length === 0 && <p class="mut">Aucun exercice créé (onglet Programme).</p>}
        {[...db.exercises].sort((a, b) => a.name.localeCompare(b.name, 'fr')).map(e => <button style="width:100%;margin-top:6px;text-align:left" onClick={() => {
          mut(a => { a.exercises.push({ exerciseId: e.id, sets: [emptySet()] }); }); setAdding(false);
        }}>{e.name} <span class="tag">{e.muscle}</span></button>)}
        <button class="ghost" onClick={() => setAdding(false)}>Annuler</button></div>
      : <button style="width:100%;margin-bottom:10px" onClick={() => setAdding(true)}>+ Ajouter un exercice</button>}
    <button class="pri" style="width:100%" onClick={finish}>Terminer la séance</button>
    <button class="ghost bad" style="width:100%;margin-top:8px" onClick={() => confirm('Abandonner et supprimer cette séance en cours ?') && update(d => { d.active = null; })}>Abandonner</button>
  </>;
}
export type { SetLog };
