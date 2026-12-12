import type { ComponentType } from 'preact'
import { downloadJson } from './components/download'
import { currentPage, currentRoute, hrefFor, routes, type Page, type Route } from './router'
import { Activities } from './screens/activities'
import { ExerciseForm } from './screens/exercise-form'
import { Profile } from './screens/profile'
import { Report } from './screens/report'
import { TemplateEditor } from './screens/template-editor'
import { Templates } from './screens/templates'
import { EditPage, WorkoutPage } from './screens/workout'
import { store } from './store'
import type { StoreError } from './store/create-store'

const errorMessages: Record<StoreError, string> = {
  unreadable: 'Données illisibles. Lecture seule : rien n’est modifié.',
  newer: 'Données d’une version plus récente de l’application. Lecture seule : rien n’est modifié.',
  write: 'Enregistrement impossible : les dernières modifications ne sont pas sauvegardées.',
}

function ErrorBanner() {
  const error = store.error.value
  if (!error) return null
  return (
    <div class="banner" role="alert">
      <p>{errorMessages[error]}</p>
      {store.readOnly.value && (
        <button type="button" onClick={() => downloadJson(store.exportText())}>
          Exporter le contenu brut
        </button>
      )}
    </div>
  )
}

const tabs: Record<Route, { label: string; Screen: ComponentType }> = {
  activities: { label: 'Activités', Screen: Activities },
  templates: { label: 'Séances', Screen: Templates },
  profile: { label: 'Profil', Screen: Profile },
}

// key : passer d'une sous-page à une autre repart d'un état neuf.
function subPage(page: Page) {
  switch (page.kind) {
    case 'exercise':
      return (
        <ExerciseForm
          key={`${page.id}-${JSON.stringify(page.addTo)}`}
          id={page.id}
          addTo={page.addTo}
        />
      )
    case 'template':
      return <TemplateEditor key={String(page.id)} id={page.id} />
    case 'workout':
      return <WorkoutPage />
    case 'report':
      return <Report key={page.id} id={page.id} />
    case 'edit':
      return <EditPage key={page.id} id={page.id} />
  }
}

export function App() {
  const { Screen } = tabs[currentRoute.value]
  const page = currentPage.value
  return (
    <>
      <main>
        <ErrorBanner />
        {page ? subPage(page) : <Screen />}
      </main>
      <nav class="tabs">
        {routes.map((route) => (
          <a
            key={route}
            href={hrefFor(route)}
            // Après la navigation, pour que l'entrée quittée garde sa position au retour.
            onClick={() => requestAnimationFrame(() => scrollTo(0, 0))}
            aria-current={route === currentRoute.value ? 'page' : undefined}
          >
            {tabs[route].label}
          </a>
        ))}
      </nav>
    </>
  )
}
