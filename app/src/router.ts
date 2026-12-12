import { computed, signal } from '@preact/signals'

export const routes = ['activities', 'templates', 'profile'] as const
export type Route = (typeof routes)[number]

export const hrefFor = (route: Route) => `#/${route}`

// Sous-pages de Séances et d'Activités. id null : création.
export type Page =
  // addTo : l'exercice créé est ajouté à la séance en saisie ou à l'entraînement visé.
  | {
      kind: 'exercise'
      id: string | null
      addTo: 'template' | { workoutId: string } | null
    }
  | { kind: 'template'; id: string | null }
  | { kind: 'workout' }
  | { kind: 'report'; id: string }
  | { kind: 'edit'; id: string }

export const pageHref = {
  exercise: (id?: string) => `#/templates/exercise${id ? `/${id}` : ''}`,
  // Exercice créé depuis une séance en cours de saisie.
  exerciseForTemplate: '#/templates/exercise-for-template',
  // Exercice créé pendant un entraînement ou sa correction : l'onglet reste celui d'où l'on vient.
  exerciseForWorkout: (tab: 'templates' | 'activities', workoutId: string) =>
    `#/${tab}/exercise-for-workout/${workoutId}`,
  template: (id?: string) => `#/templates/template${id ? `/${id}` : ''}`,
  // L'entraînement en cours.
  workout: '#/templates/workout',
  // Compte-rendu d'un entraînement terminé, et sa correction.
  report: (id: string) => `#/activities/report/${id}`,
  edit: (id: string) => `#/activities/edit/${id}`,
}

function readPage(hash: string): Page | null {
  if (hash === pageHref.exerciseForTemplate)
    return { kind: 'exercise', id: null, addTo: 'template' }
  const added = /^#\/(?:templates|activities)\/exercise-for-workout\/([^/]+)$/.exec(hash)
  if (added) return { kind: 'exercise', id: null, addTo: { workoutId: added[1]! } }
  if (hash === pageHref.workout) return { kind: 'workout' }
  const past = /^#\/activities\/(report|edit)\/([^/]+)$/.exec(hash)
  if (past) return { kind: past[1] as 'report' | 'edit', id: past[2]! }
  const match = /^#\/templates\/(exercise|template)(?:\/([^/]+))?$/.exec(hash)
  if (!match) return null
  const id = match[2] ?? null
  return match[1] === 'exercise'
    ? { kind: 'exercise', id, addTo: null }
    : { kind: 'template', id }
}

// Hash vide ou inconnu = Activités.
const readRoute = (hash: string): Route => {
  if (!readPage(hash)) return routes.find((r) => hrefFor(r) === hash) ?? 'activities'
  return hash.startsWith(`${hrefFor('activities')}/`) ? 'activities' : 'templates'
}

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
    history.replaceState(null, '', hrefFor(currentRoute.peek()))
    sync()
  }
}
