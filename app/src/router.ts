import { signal } from '@preact/signals'

export const routes = ['activities', 'templates', 'profile'] as const
export type Route = (typeof routes)[number]

export const hrefFor = (route: Route) => `#/${route}`

// Hash vide ou inconnu = Activités.
const readRoute = (): Route => routes.find((r) => hrefFor(r) === location.hash) ?? 'activities'

export const currentRoute = signal(readRoute())

// Normalise l'adresse de départ, pour que retoucher l'onglet courant n'ajoute rien à l'historique.
history.replaceState(history.state, '', hrefFor(currentRoute.value))

addEventListener('hashchange', () => {
  currentRoute.value = readRoute()
})
