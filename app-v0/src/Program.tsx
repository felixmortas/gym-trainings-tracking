import { useState } from 'preact/hooks';
import { exById, uid, update, useDB } from './store.ts';
import { MEASURES, MUSCLES, type Exercise, type Measure, type Muscle, type Routine } from './types.ts';

export function Program() {
  const [sub, setSub] = useState<'routines' | 'exercises'>('routines');
  return <>
    <h1>Programme</h1>
    <div class="row" style="margin-bottom:10px">
      <button class={sub === 'routines' ? 'pri' : ''} style="flex:1" onClick={() => setSub('routines')}>Routines</button>
      <button class={sub === 'exercises' ? 'pri' : ''} style="flex:1" onClick={() => setSub('exercises')}>Exercices</button>
    </div>
    {sub === 'routines' ? <Routines /> : <Exercises />}
  </>;
}

function Exercises() {
  const db = useDB(); const [ed, setEd] = useState<Exercise | null>(null);
  if (ed) return <div class="card">
    <label class="mut">Nom</label><input value={ed.name} onInput={e => setEd({ ...ed, name: (e.target as HTMLInputElement).value })} />
    <label class="mut">Muscle principal</label>
    <select value={ed.muscle} onChange={e => setEd({ ...ed, muscle: (e.target as HTMLSelectElement).value as Muscle })}>{MUSCLES.map(m => <option>{m}</option>)}</select>
    <label class="mut">Ce que tu notes</label>
    <select value={ed.measure} onChange={e => setEd({ ...ed, measure: (e.target as HTMLSelectElement).value as Measure })}>{Object.entries(MEASURES).map(([k, v]) => <option value={k}>{v.label}</option>)}</select>
    <label class="mut">Notes (optionnel)</label><textarea value={ed.notes ?? ''} onInput={e => setEd({ ...ed, notes: (e.target as HTMLTextAreaElement).value })} />
    <div class="row" style="margin-top:10px">
      <button class="pri grow" disabled={!ed.name.trim()} onClick={() => { update(d => { const i = d.exercises.findIndex(x => x.id === ed.id); const v = { ...ed, name: ed.name.trim() }; if (i < 0) d.exercises.push(v); else d.exercises[i] = v; }); setEd(null); }}>Enregistrer</button>
      <button onClick={() => setEd(null)}>Annuler</button></div>
  </div>;
  return <>
    <button class="pri" style="width:100%;margin-bottom:10px" onClick={() => setEd({ id: uid(), name: '', muscle: 'Pectoraux', measure: 'reps-kg' })}>+ Nouvel exercice</button>
    {[...db.exercises].sort((a, b) => a.name.localeCompare(b.name, 'fr')).map(e => <div class="card row" key={e.id}>
      <div class="grow"><b>{e.name}</b><div class="mut">{e.muscle} · {MEASURES[e.measure].label}</div></div>
      <button onClick={() => setEd(e)}>Modifier</button>
      <button class="ghost bad" onClick={() => {
        const used = db.workouts.some(w => w.exercises.some(x => x.exerciseId === e.id));
        if (confirm(used ? `« ${e.name} » apparaît dans ton historique : il restera visible comme « exercice supprimé ». Supprimer ?` : `Supprimer « ${e.name} » ?`))
          update(d => { d.exercises = d.exercises.filter(x => x.id !== e.id); d.routines.forEach(r => { r.items = r.items.filter(i => i.exerciseId !== e.id); }); });
      }}>✕</button></div>)}
    {db.exercises.length === 0 && <p class="mut">Commence par créer tes exercices.</p>}
  </>;
}

function Routines() {
  const db = useDB(); const [ed, setEd] = useState<Routine | null>(null);
  if (ed) return <div class="card">
    <label class="mut">Nom de la routine</label><input value={ed.name} onInput={e => setEd({ ...ed, name: (e.target as HTMLInputElement).value })} />
    <h2>Exercices</h2>
    {ed.items.map((it, i) => <div class="row" style="margin:6px 0" key={i}>
      <div class="grow"><b>{exById(db, it.exerciseId)?.name ?? '?'}</b></div>
      <input style="width:64px" type="number" inputMode="numeric" value={it.sets} title="Séries" onInput={e => { const items = [...ed.items]; items[i] = { ...it, sets: Math.max(1, Number((e.target as HTMLInputElement).value) || 1) }; setEd({ ...ed, items }); }} />
      <input style="width:84px" placeholder="reps" value={it.targetReps ?? ''} onInput={e => { const items = [...ed.items]; items[i] = { ...it, targetReps: (e.target as HTMLInputElement).value }; setEd({ ...ed, items }); }} />
      <button class="ghost" disabled={i === 0} onClick={() => { const items = [...ed.items]; [items[i - 1], items[i]] = [items[i], items[i - 1]]; setEd({ ...ed, items }); }}>↑</button>
      <button class="ghost bad" onClick={() => setEd({ ...ed, items: ed.items.filter((_, j) => j !== i) })}>✕</button></div>)}
    <select value="" onChange={e => { const id = (e.target as HTMLSelectElement).value; if (id) setEd({ ...ed, items: [...ed.items, { exerciseId: id, sets: 3 }] }); }}>
      <option value="">+ Ajouter un exercice…</option>{db.exercises.map(x => <option value={x.id}>{x.name}</option>)}</select>
    <div class="mut">Chaque ligne : nombre de séries, objectif de reps (ex. 8-10).</div>
    <div class="row" style="margin-top:10px">
      <button class="pri grow" disabled={!ed.name.trim()} onClick={() => { update(d => { const i = d.routines.findIndex(x => x.id === ed.id); const v = { ...ed, name: ed.name.trim() }; if (i < 0) d.routines.push(v); else d.routines[i] = v; }); setEd(null); }}>Enregistrer</button>
      <button onClick={() => setEd(null)}>Annuler</button></div>
  </div>;
  return <>
    <button class="pri" style="width:100%;margin-bottom:10px" onClick={() => setEd({ id: uid(), name: '', items: [] })}>+ Nouvelle routine</button>
    {db.routines.map(r => <div class="card" key={r.id}><div class="row"><b class="grow">{r.name}</b>
      <button onClick={() => setEd(structuredClone(r))}>Modifier</button>
      <button class="ghost" onClick={() => update(d => { d.routines.push({ ...structuredClone(r), id: uid(), name: r.name + ' (copie)' }); })}>Dupliquer</button>
      <button class="ghost bad" onClick={() => confirm(`Supprimer « ${r.name} » ?`) && update(d => { d.routines = d.routines.filter(x => x.id !== r.id); })}>✕</button></div>
      <div class="mut">{r.items.map(i => `${exById(db, i.exerciseId)?.name ?? '?'} ${i.sets}×${i.targetReps ?? ''}`).join(' · ') || 'vide'}</div></div>)}
    {db.routines.length === 0 && <p class="mut">Aucune routine.</p>}
  </>;
}
