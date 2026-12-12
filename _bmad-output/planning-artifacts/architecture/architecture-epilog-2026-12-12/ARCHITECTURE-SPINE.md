---
name: 'epilog'
type: architecture-spine
purpose: build-substrate
altitude: initiative
paradigm: 'noyau fonctionnel / coque impérative, avec un document d’état unique'
scope: 'Toute l’application PWA de musculation'
status: final
created: '2026-12-12'
updated: '2026-12-12'
binds: []
sources: ['docs/muscu-app-initial-specs.md', 'README.md']
companions: []
---

# Architecture Spine — epilog

La spec dit **quoi** faire. Ce document fixe ce que deux stories ne doivent pas faire différemment.

## Design Paradigm

Noyau fonctionnel, coque impérative, un seul document d'état.

```mermaid
graph LR
  UI[screens + components] --> store
  UI --> domain
  store --> domain
  store --> LS[(localStorage)]
```

| Couche | Rôle |
| --- | --- |
| `domain/` | Types, constantes, calculs purs. N'importe rien d'autre, ne lit ni l'horloge ni le navigateur (l'instant est un paramètre). |
| `store/` | Détient le document, applique toutes les modifications, enregistre, importe, exporte, migre. |
| `screens/`, `components/` | Affichage et saisie. Aucune règle de données. |

## Invariants & Rules

### AD-1 — Un seul document, un seul écrivain [ADOPTED]

- **Binds:** all
- **Prevents:** formats divergents, écritures concurrentes, stats désynchronisées.
- **Rule:**
  - Toutes les données tiennent dans un document `AppData`, sous la clé `localStorage` `epilog`. Seul `store/` accède à `localStorage`.
  - `store/` expose le document en `DeepReadonly<AppData>` (signal) et des fonctions de modification nommées. Chaque modification produit un nouvel objet et l'enregistre avant de rendre la main.
  - Une valeur calculable (tonnage, stats, prévisionnel, compteurs) n'est jamais stockée.

### AD-2 — L'historique ne se perd pas [ADOPTED]

- **Binds:** stockage, import, mises à jour
- **Prevents:** un bug, une mise à jour ou un second onglet qui écrase les données.
- **Rule:**
  - Le document porte `schemaVersion`. Tout changement de format incrémente la version et ajoute une migration, appliquée au chargement comme à l'import.
  - Une seule fonction `parseDocument` (JSON, version, migration, forme des champs) sert au chargement, à l'import et au rechargement sur événement `storage` (app ouverte deux fois).
  - Si elle échoue au chargement ou au rechargement : le store passe en lecture seule, affiche l'erreur et propose d'exporter le contenu brut. Seul un import confirmé peut alors écrire.
  - Avant d'écrire un document migré, le texte d'origine est copié sous la clé `epilog.backup` (seule exception à AD-1). Si la copie échoue, rien n'est écrit.
  - Échec d'écriture : la modification reste en mémoire et l'erreur reste affichée.
  - L'export sérialise le document en mémoire. L'import remplace tout après confirmation ; un fichier invalide ne change rien.
  - Au démarrage, l'app demande `navigator.storage.persist()`.

### AD-3 — Format des données [ADOPTED]

- **Binds:** all, export JSON
- **Prevents:** deux formes pour la même donnée.
- **Rule:**
  - `domain/` définit les types persistés, et eux seuls. Ci-dessous, leur forme **cible**.
  - Chaque story n'ajoute que les champs dont elle a besoin, sous les noms et formes ci-dessous. Chaque ajout suit AD-2 : `schemaVersion` + 1 et une migration qui remplit les nouveaux champs avec leur valeur vide.

```ts
type AppData = {
  schemaVersion: number
  profile: { bodyweightKg: number | null }
  exercises: Exercise[]
  templates: Template[]        // « séances »
  workouts: Workout[]          // entraînements terminés
  current: Workout | null      // entraînement en cours, endedAt = null
}
type Exercise = {
  id: Id; name: string; muscle: Muscle
  equipment?: string; brand?: string; instructions?: string
  notation: 'weight_reps' | 'bodyweight_reps' | 'duration' | 'duration_weight'
  laterality: 'bilateral' | 'unilateral'
  tempo: { eccentric: number; bottom: number; concentric: number; top: number }
  restSec: number
}
type Template = { id: Id; name: string; items: TemplateItem[] }
type TemplateItem = { exerciseId: Id; setTypes: SetType[]; tempo: Exercise['tempo']; restSec: number }
type SetType = 'normal' | 'warmup' | 'drop' | 'amrap' | 'failure'

type Workout = {
  id: Id; templateId: Id; name: string; location: string
  startedAt: number; endedAt: number | null
  bodyweightKg: number | null
  rest: { endsAt: number } | null
  items: WorkoutItem[]         // l'ordre du tableau est l'ordre affiché
}
type WorkoutItem = {
  id: Id
  exercise: Exercise           // copie ; exercise.id relie à l'historique
  feeling?: 'easy' | 'ok' | 'hard'
  sets: { id: Id; type: SetType; sides: Side[] }[]  // 1 côté, ou 2 : [gauche, droit]
}
type Side = { done: boolean; actual: Values; next: Values }  // next : seulement ce qui est saisi
type Values = { kg?: number; reps?: number; durationSec?: number }
```

### AD-4 — Un entraînement est autonome [ADOPTED]

- **Binds:** entraînement, compte-rendu, séances, exercices
- **Prevents:** qu'une modification ou une suppression réécrive le passé.
- **Rule:**
  - Au démarrage, l'entraînement copie le nom de la séance, les exercices et le poids du corps. Le `tempo` et le `restSec` de la copie sont ceux de la séance.
  - Il s'affiche et se calcule sans lire `exercises`, `templates` ni `profile`.
  - Le modifier ne modifie jamais une séance.
  - Supprimer un exercice le retire des séances, après une confirmation qui les liste. Les entraînements, y compris celui en cours, restent intacts.

### AD-5 — Prévisionnel et estimé [ADOPTED]

- **Binds:** déroulement d'un entraînement
- **Prevents:** un échauffement pré-rempli en série de travail ; un « estimé » désynchronisé du réel.
- **Rule:**
  - Source : dans `workouts`, le dernier entraînement (par `startedAt`) antérieur à celui affiché où cet `exercise.id` a au moins un côté réalisé hors échauffement, quels que soient la séance et le lieu.
  - Correspondance : même type de série, même rang dans ce type (compté sur tout l'entraînement pour cet exercice), même côté. Pas de correspondance, côté non réalisé, ou notation ou latéralité différente : pas de prévisionnel.
  - Prévisionnel = `{ ...actual, ...next }` du côté source. L'« estimé » affiché suit la même formule.
  - Cocher « réalisé » copie le prévisionnel dans les champs `actual` vides, sans écraser un champ saisi.
  - Le nombre de séries vient de la séance, jamais de l'historique.
  - Une séance ne porte aucune valeur prévue (kg, reps, durée) : sans historique, les champs sont vides.

### AD-6 — Notation, tonnage et comptage [ADOPTED]

- **Binds:** Activités, Séances, compte-rendu
- **Prevents:** des totaux différents d'un écran à l'autre.
- **Rule:** une seule implémentation, dans `domain/`.
  - Seuls les côtés réalisés comptent.
  - L'échauffement est exclu du tonnage et de **tous** les compteurs de séries, totaux compris. Drop set, AMRAP et échec comptent.
  - Les totaux (séries et exercices « enregistrés ») portent sur tout l'entraînement, réalisé ou non ; « réalisés », tonnage et muscles sur le réalisé seulement.
  - Une série compte pour 1 dès qu'un de ses côtés est réalisé. Le tonnage additionne les côtés réalisés.
  - Tonnage d'un côté, valeur absente = 0 :

| Notation | Tonnage |
| --- | --- |
| `weight_reps` | `kg × reps × m` |
| `bodyweight_reps` | `max(0, bodyweightKg + kg × m) × reps` |
| `duration`, `duration_weight` | 0 |

  - `m` = 2 si l'équipement est `haltères` **et** l'exercice bilatéral, sinon 1. `kg` est toujours la charge d'un seul haltère. `poids unique` n'est jamais doublé.
  - `kg` peut être négatif en `bodyweight_reps` (assisté), est > 0 en `duration_weight`, et ≥ 0 en `weight_reps`.
  - Exercice réalisé = au moins une série comptée et réalisée. Séries par muscle = séries comptées ci-dessus.

### AD-7 — Cycle de l'entraînement, chronomètre et minuteur [ADOPTED]

- **Binds:** déroulement d'un entraînement
- **Prevents:** dérive du temps, pertes à la fermeture, minuteurs concurrents.
- **Rule:**
  - Un seul entraînement en cours (`current`). À la réouverture, l'app y revient. Démarrer une séance quand `current` existe ne crée rien et renvoie vers lui.
  - Les modifications d'un entraînement prennent son `workoutId` et agissent sur `current` ou `workouts`, en direct : ni brouillon, ni retour dans `current`.
  - `location` non choisi = `""`.
  - Terminer le déplace dans `workouts` avec `endedAt`, et `rest` à `null`. Abandonner, après confirmation, le supprime.
  - Chronomètre = `maintenant − startedAt`. Minuteur = `max(0, rest.endsAt − maintenant)`. Aucun décompte accumulé ; `setInterval` ne sert qu'à rafraîchir l'affichage.
  - Cocher un côté (échauffement compris) remplace `rest` avec le `restSec` de l'exercice. Décocher ne fait rien.
  - À 0, l'affichage reste à 00:00 et clignote en vert jusqu'à la série suivante. Ni pause, ni réglage, ni son, ni vibration.
  - Wake lock tenu tant que le minuteur est affiché (décompte et clignotement), redemandé au retour au premier plan.
  - Modifier un entraînement terminé ne touche jamais à `rest`.

### AD-8 — Application hors ligne à adresse fixe [ADOPTED]

- **Binds:** build, installation
- **Prevents:** données « disparues » par changement d'origine ; écran blanc hors ligne.
- **Rule:**
  - `preview` sert sur le port 4173 avec `strictPort`. L'app s'ouvre et s'installe uniquement sur `http://localhost:4173`, jamais `127.0.0.1` (autre origine, autres données). Installation selon `README.md` (`adb reverse`, Chrome, Android). Nom affiché : « Muscu ».
  - Toutes les ressources sont locales et mises en cache par le service worker. Aucune requête applicative ni vers un tiers.

### AD-9 — Tests minimaux [ADOPTED]

- **Binds:** all
- **Prevents:** une régression qui abîme l'historique ; des tests qui freinent le développement.
- **Rule:**
  - Vitest sur `store/` : chaque règle de modification des données (AD-2, AD-4, AD-5, AD-7, import, migrations), sans afficher d'écran.
  - Vitest sur `domain/` : les calculs (AD-6, stats).
  - Aucun test d'écran. Le reste se vérifie à la main sur le téléphone.

**Vérification manuelle** (après un changement touchant ces points) :

1. Cocher une série, verrouiller puis déverrouiller : le minuteur est juste.
2. Laisser le minuteur décompter sans toucher : l'écran reste allumé ; à 0, clignotement vert.
3. Fermer l'app en plein entraînement, la rouvrir : saisies, chronomètre et minuteur sont là.
4. Couper `adb reverse` et passer en mode avion : l'app s'ouvre et fonctionne.

## Consistency Conventions

| Concern | Convention |
| --- | --- |
| Langue | Code et identifiants en anglais, interface en français. Les libellés des valeurs codées sont définis à un seul endroit. |
| Listes | Muscles, équipements, marques et lieux sont des constantes de `domain/`, stockées telles qu'écrites dans la spec (ex. `haltères`). « custom » = texte libre dans le même champ. |
| Formats | Id : `crypto.randomUUID()`. Instants : millisecondes epoch. Durées : secondes. Charges : kg. |
| Saisie | Les nombres acceptent la virgule et le point. Champ vide = propriété absente, jamais 0. |
| Calendrier | Heure locale, semaine du lundi, un entraînement est daté par `startedAt`. La série de semaines consécutives n'est pas cassée par une semaine en cours encore vide. |
| Navigation | Routeur maison par `#` ; le bouton retour d'Android fonctionne. |
| Confirmations | Suppression, abandon et import passent par le même composant. |

## Stack

| Name | Version |
| --- | --- |
| Node.js (poste) | ^22.12, ^24 ou ≥ 26 |
| Preact | 11.3 |
| @preact/signals | 2.12 |
| TypeScript | 7.0 |
| Vite | 8.4 |
| @preact/preset-vite | 2.10 |
| vite-plugin-pwa (mise à jour automatique) | 2.0 |
| Vitest | 5.1 |

CSS simple, sans bibliothèque de composants.

## Structural Seed

```text
app/
  src/
    domain/       # types, constantes, calculs purs
    store/        # document, modifications, persistance, import/export
    screens/      # un fichier par onglet ou page
    components/   # minuteur, confirmation…
```

## Capability → Architecture Map

| Capability / Area | Lives in | Governed by |
| --- | --- | --- |
| Activités (résumé, liste) | `screens/`, `domain/` | AD-6, Calendrier |
| Séances et exercices | `screens/`, `store/` | AD-3, AD-4 |
| Déroulement d'un entraînement | `screens/`, `store/` | AD-4, AD-5, AD-7 |
| Compte-rendu, modification | `screens/`, `store/`, `domain/` | AD-4, AD-6, AD-7 |
| Profil, import/export | `screens/`, `store/` | AD-2, AD-3 |
| Build et installation | `app/` | AD-8 |

## Deferred

- **Mise en page et ergonomie** : au fil des stories, aucune donnée partagée en jeu.
- **IndexedDB** : à envisager si le document approche la limite de `localStorage` (environ 5 Mo, au moins 5 ans estimés) ; changement confiné à `store/`.
- **README** : annonce Node 18, un fichier de test `calc.test.ts` et l'adresse `127.0.0.1` ; à mettre à jour avec la première story.
- **Hors périmètre** (spec) : supersets, comptes et synchro, catalogue d'exercices fourni, notifications.
- **Hébergement, CI, supervision** : sans objet, usage personnel installé depuis le Mac.
