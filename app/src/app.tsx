import type { ComponentType } from 'preact'
import { currentRoute, hrefFor, routes, type Route } from './router'
import { Activities } from './screens/activities'
import { Profile } from './screens/profile'
import { Templates } from './screens/templates'

const tabs: Record<Route, { label: string; Screen: ComponentType }> = {
  activities: { label: 'Activités', Screen: Activities },
  templates: { label: 'Séances', Screen: Templates },
  profile: { label: 'Profil', Screen: Profile },
}

export function App() {
  const { Screen } = tabs[currentRoute.value]
  return (
    <>
      <main>
        <Screen />
      </main>
      <nav class="tabs">
        {routes.map((route) => (
          <a
            key={route}
            href={hrefFor(route)}
            aria-current={route === currentRoute.value ? 'page' : undefined}
          >
            {tabs[route].label}
          </a>
        ))}
      </nav>
    </>
  )
}
