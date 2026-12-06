import { get, replaceAll, update, useDB } from './store.ts';
import type { DB } from './types.ts';

export function Settings() {
  const db = useDB();
  const exportJson = () => {
    const a = document.createElement('a'); a.download = `muscu-${new Date().toISOString().slice(0, 10)}.json`;
    a.href = URL.createObjectURL(new Blob([JSON.stringify(get(), null, 1)], { type: 'application/json' })); a.click(); URL.revokeObjectURL(a.href);
  };
  const importJson = async (e: Event) => {
    const f = (e.target as HTMLInputElement).files?.[0]; if (!f) return;
    try {
      const d = JSON.parse(await f.text()) as DB;
      if (!Array.isArray(d.exercises) || !Array.isArray(d.routines) || !Array.isArray(d.workouts)) throw new Error('format');
      if (confirm(`Remplacer toutes les données actuelles par ce fichier (${d.workouts.length} séances, ${d.exercises.length} exercices) ?`)) replaceAll(d);
    } catch { alert('Fichier invalide : import annulé, rien n’a été modifié.'); }
    (e.target as HTMLInputElement).value = '';
  };
  return <>
    <h1>Réglages</h1>
    <div class="card"><b>Sauvegarde</b>
      <p class="mut">Tes données restent uniquement sur ce téléphone (stockage du navigateur). Exporte régulièrement un fichier JSON : si tu effaces les données de Chrome ou désinstalles l’app, elles sont perdues.</p>
      <button class="pri" style="width:100%" onClick={exportJson}>Exporter (JSON)</button>
      <label class="mut" style="display:block;margin-top:10px">Importer un export</label><input type="file" accept="application/json" onChange={importJson} /></div>
    <div class="card"><b>Données</b><p class="mut">{db.exercises.length} exercices · {db.routines.length} routines · {db.workouts.length} séances</p>
      <button class="bad" style="width:100%" onClick={() => confirm('Tout effacer définitivement ? Pense à exporter avant.') && confirm('Vraiment tout effacer ?') && update(d => { d.exercises = []; d.routines = []; d.workouts = []; d.active = null; })}>Tout effacer</button></div>
    <p class="mut">Aucun compte, aucun réseau, aucun suivi. L’app fonctionne hors-ligne.</p>
  </>;
}
