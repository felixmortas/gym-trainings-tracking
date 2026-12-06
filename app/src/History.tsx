import { useState } from 'preact/hooks';
import { activeMs, fmtDur, fmtNum, newRecords, workingSets, workoutVolume } from './calc.ts';
import { exById, update, useDB } from './store.ts';
import { SET_TYPES } from './types.ts';

export function History() {
  const db = useDB(); const [open, setOpen] = useState<string | null>(null);
  const list = db.workouts.filter(w => w.endedAt).sort((a, b) => b.startedAt - a.startedAt);
  return <>
    <h1>Historique</h1>
    {list.length === 0 && <p class="mut">Aucune séance terminée.</p>}
    {list.map(w => <div class="card" key={w.id}>
      <div class="row" onClick={() => setOpen(open === w.id ? null : w.id)}>
        <div class="grow"><b>{w.name}</b><div class="mut">{new Date(w.startedAt).toLocaleDateString('fr-FR', { weekday: 'short', day: 'numeric', month: 'short', year: 'numeric' })} · {fmtDur(activeMs(w))} · {workingSets(w)} séries · {fmtNum(workoutVolume(w))} kg</div></div>
        <span class="mut">{open === w.id ? '▲' : '▼'}</span></div>
      {open === w.id && <div style="margin-top:8px">
        {w.exercises.map(e => <div style="margin:6px 0"><b>{exById(db, e.exerciseId)?.name ?? '(exercice supprimé)'}</b>
          <div class="mut">{e.sets.map(s => `${s.type === 'normal' ? '' : SET_TYPES[s.type].badge + ' '}${[s.kg != null ? fmtNum(s.kg) + 'kg' : '', s.reps != null ? '×' + s.reps : '', s.durationSec != null ? s.durationSec + 's' : '', s.distanceM != null ? s.distanceM + 'm' : '', s.calories != null ? s.calories + 'kcal' : ''].join('')}`).join(' · ')}</div></div>)}
        {newRecords(db, w).length > 0 && <div class="pr">🏆 {newRecords(db, w).map(r => `${exById(db, r.exerciseId)?.name} (${r.kind})`).join(', ')}</div>}
        <button class="ghost bad" onClick={() => confirm('Supprimer cette séance ?') && update(d => { d.workouts = d.workouts.filter(x => x.id !== w.id); })}>Supprimer la séance</button>
      </div>}
    </div>)}
  </>;
}
