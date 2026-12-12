import { computed, signal } from '@preact/signals'

export const routes = ['activities', 'templates', 'profile'] as const
export type Route = (typeof routes)[number]

export const hrefFor = (route: Route) => `#/${route}`

// Sous-pages de Séances. id null : création.
export type Page =
  | { kind: 'exercise'; id: string | null; forTemplate: boolean }
  | { kind: 'template'; id: string | null }

export const pageHref = {
  exercise: (id?: string) => `#/templates/exercise${id ? `/${id}` : ''}`,
  // Exercice créé depuis une séance en cours de saisie.
  exerciseForTemplate: '#/templates/exercise-for-template',
  template: (id?: string) => `#/templates/template${id ? `/${id}` : ''}`,
}

function readPage(hash: string): Page | null {
  if (hash === pageHref.exerciseForTemplate) return { kind: 'exercise', id: null, forTemplate: true }
  const match = /^#\/templates\/(exercise|template)(?:\/([^/]+))?$/.exec(hash)
  if (!match) return null
  const id = match[2] ?? null
  return match[1] === 'exercise'
    ? { kind: 'exercise', id, forTemplate: false }
    : { kind: 'template', id }
}

// Hash vide ou inconnu = Activités.
const readRoute = (hash: string): Route =>
  readPage(hash) ? 'templates' : (routes.find((r) => hrefFor(r) === hash) ?? 'activities')

const currentHash = signal(location.hash)
export const currentRoute = computed(() => readRoute(currentHash.value))
export const currentPage = computed(() => readPage(currentHash.value))

// Normalise l'adresse de départ, pour que retoucher l'onglet courant n'ajoute rien à l'historique.
if (!currentPage.peek()) {
  history.replaceState(history.state, '', hrefFor(currentRoute.peek()))
  currentHash.value = location.hash
}

let leaving = false
/** Vrai entre la fermeture d'une sous-page et le retour effectif : ignore un double appui. */
export const isLeaving = () => leaving

function sync() {
  leaving = false
  currentHash.value = location.hash
}

addEventListener('popstate', sync)
addEventListener('hashchange', sync)

export function openPage(href: string) {
  // La marque indique que l'entrée précédente de l'historique est dans l'app.
  history.pushState({ pushed: true }, '', href)
  sync()
  scrollTo(0, 0)
}

/** Ferme une sous-page sans l'empiler : le bouton retour ne la rouvre pas. */
export function closePage() {
  if (leaving) return
  if (history.state?.pushed) {
    leaving = true
    history.back()
  } else {
    history.replaceState(null, '', hrefFor('templates'))
    sync()
  }
}
