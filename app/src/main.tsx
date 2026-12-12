import { render } from 'preact'
import { App } from './app'
import { openOnStart, pageHref } from './router'
import { store } from './store'
import './style.css'

// Un entraînement en cours reprend à la réouverture.
if (store.data.peek().current) openOnStart(pageHref.workout)

render(<App />, document.getElementById('app')!)
