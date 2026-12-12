import { computed, signal } from '@preact/signals'

export const routes = ['activities', 'templates', 'profile'] as const
export type Route = (typeof routes)[number]

export const hrefFor = (route: Route) => `#/${route}`

// Sous-pages de Séances. id null : création.
export type Page =
  // addTo : l'exercice créé est ajouté à la séance en saisie ou à l'entraînement.
  | { kind: 'exercise'; id: string | null; addTo: 'template' | 'workout' | null }
  | { kind: 'template'; id: string | null }
  | { kind: 'workout' }
  | { kind: 'report'; id: string }

export const pageHref = {
  exercise: (id?: string) => `#/templates/exercise${id ? `/${id}` : ''}`,
  // Exercice créé depuis une séance en cours de saisie.
  exerciseForTemplate: '#/templates/exercise-for-template',
  // Exercice créé pendant l'entraînement.
  exerciseForWorkout: '#/templates/exercise-for-workout',
  template: (id?: string) => `#/templates/template${id ? `/${id}` : ''}`,
  // L'entraînement en cours.
  workout: '#/templates/workout',
  // Compte-rendu d'un entraînement terminé.
  report: (id: string) => `#/templates/report/${id}`,
}

function readPage(hash: string): Page | null {
  if (hash === pageHref.exerciseForTemplate)
    return { kind: 'exercise', id: null, addTo: 'template' }
  if (hash === pageHref.exerciseForWorkout) return { kind: 'exercise', id: null, addTo: 'workout' }
  if (hash === pageHref.workout) return { kind: 'workout' }
  const report = /^#\/templates\/report\/([^/]+)$/.exec(hash)
  if (report) return { kind: 'report', id: report[1]! }
  const match = /^#\/templates\/(exercise|template)(?:\/([^/]+))?$/.exec(hash)
  if (!match) return null
  const id = match[2] ?? null
  return match[1] === 'exercise'
    ? { kind: 'exercise', id, addTo: null }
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

/** Remplace la sous-page courante : le bouton retour ne revient pas sur celle-ci. */
export function replacePage(href: string) {
  history.replaceState(history.state, '', href)
  sync()
  scrollTo(0, 0)
}

/** À l'ouverture de l'app : affiche une sous-page, le bouton retour menant à Séances. */
export function openOnStart(href: string) {
  // Rechargement de cette page : l'historique est déjà en place.
  if (location.hash === href && history.state?.pushed) return
  history.replaceState(null, '', hrefFor('templates'))
  openPage(href)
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
