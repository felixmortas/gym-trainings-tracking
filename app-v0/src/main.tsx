import { render } from 'preact';
import { useState } from 'preact/hooks';
import './style.css';
import { useDB } from './store.ts';
import { Today } from './Workout.tsx';
import { Program } from './Program.tsx';
import { History } from './History.tsx';
import { Stats } from './Stats.tsx';
import { Settings } from './Settings.tsx';

const TABS = [['today', 'Séance'], ['program', 'Programme'], ['history', 'Historique'], ['stats', 'Stats'], ['settings', 'Réglages']] as const;
function App() {
  const db = useDB();
  const [tab, setTab] = useState<(typeof TABS)[number][0]>(db.active ? 'today' : 'today');
  return <>
    {tab === 'today' && <Today goProgram={() => setTab('program')} />}
    {tab === 'program' && <Program />}
    {tab === 'history' && <History />}
    {tab === 'stats' && <Stats />}
    {tab === 'settings' && <Settings />}
    <nav>{TABS.map(([k, l]) => <button class={tab === k ? 'on' : ''} onClick={() => setTab(k)}>{l}{k === 'today' && db.active ? ' ●' : ''}</button>)}</nav>
  </>;
}
render(<App />, document.getElementById('app')!);
if ('serviceWorker' in navigator && import.meta.env.PROD) navigator.serviceWorker.register('./sw.js');
