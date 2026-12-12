# Epic 2 Context: S'entraîner et voir son compte-rendu

<!-- Generated from planning artifacts. Regenerate with compile-epic-context if planning docs change. -->

## Goal

L'utilisateur fait un entraînement complet à la salle, de « démarrer » à « terminer », avec prévisionnel, minuteur de pause et reprise après fermeture, puis lit son compte-rendu. C'est l'usage central de l'application ; les entraînements enregistrés ici forment l'historique, qui ne doit jamais être perdu ni réécrit.

## Stories

- Story 2.1: Démarrer et noter un entraînement
- Story 2.2: Adapter un entraînement en cours
- Story 2.3: Prévisionnel et minuteur
- Story 2.4: Lire le compte-rendu

## Requirements & Constraints

- Ultra simple : uniquement les fonctions demandées. Interface en français, code en anglais. PWA hors ligne sur Android 17, aucune requête.
- Liste des séances : ajouter le bouton démarrer, le nombre de réalisations et la date de la dernière.
- **Page d'entraînement** : chronomètre, nom, date, lieu (Fitnesspark Chelles, Fitnesspark Neuilly-Plaisance ou texte libre), exercices et séries (valeurs réelles, case « réalisé »), instructions, équipement et marque masquables, ressenti par exercice (facile, OK, difficile).
- Un exercice unilatéral a une ligne par côté (4 séries = 8 lignes). La durée de repos est la même entre côtés et entre séries.
- **En cours d'entraînement** : ajouter (3 séries normales, tempo et repos de l'exercice), supprimer, déplacer un exercice ; ajouter (type normale) ou supprimer une série (les 2 côtés) ; changer type, tempo, repos. Retraits sans confirmation, même réalisés. « Créer un exercice » depuis l'entraînement y ramène, exercice ajouté et saisies intactes. La séance enregistrée ne change jamais.
- Terminer ouvre le compte-rendu ; abandonner demande confirmation et supprime.
- Tout est sauvegardé en continu ; l'app fermée reprend avec saisies, chronomètre et minuteur.
- **Estimé pour le futur** : par série, replié par défaut, pré-rempli depuis le réel, saisissable.
- **Minuteur** : fixé en haut même au défilement, clignote en vert à 0 ; écran maintenu allumé si possible ; juste après verrouillage du téléphone.
- **Compte-rendu** : date, nom, exercices réalisés / totaux, durée, masse totale, séries réalisées / totales, séries par muscle ; puis par exercice : nom, ressenti, masse, et par série type, poids et reps (durée pour les notations en durée). Le détail masque les séries non réalisées et les exercices sans série réalisée.
- Hors périmètre : supersets, notifications, son, vibration, pause ou réglage du minuteur. Modifier ou supprimer un entraînement terminé, statistiques et liste d'activités relèvent de l'epic 3.

## Technical Decisions

**Couches** : `domain/` pur (types, constantes, calculs ; l'instant courant est un paramètre), `store/` seul à accéder à `localStorage` et à modifier le document, `screens/` et `components/` sans règle de données. Une valeur calculable (tonnage, compteurs, prévisionnel) n'est jamais stockée.

**Format** : chaque story n'ajoute que ses champs (2.1 : entraînements ; 2.3 : `rest` et `next`), avec `schemaVersion` + 1 et une migration à valeurs vides, testée.

```ts
// AppData gagne :
workouts: Workout[]          // terminés
current: Workout | null      // en cours, endedAt = null

type Workout = {
  id: Id; templateId: Id; name: string; location: string   // "" = non choisi
  startedAt: number; endedAt: number | null
  bodyweightKg: number | null
  rest: { endsAt: number } | null
  items: WorkoutItem[]       // ordre du tableau = ordre affiché
}
type WorkoutItem = {
  id: Id
  exercise: Exercise         // copie ; exercise.id relie à l'historique
  feeling?: 'easy' | 'ok' | 'hard'
  sets: { id: Id; type: SetType; sides: Side[] }[]   // 1 côté, ou [gauche, droit]
}
type Side = { done: boolean; actual: Values; next: Values }   // next : seulement le saisi
type Values = { kg?: number; reps?: number; durationSec?: number }
```

**Autonomie** : au démarrage, copier nom de séance, exercices (avec le tempo et le repos **de la séance**) et poids du corps. L'entraînement s'affiche et se calcule sans lire `exercises`, `templates` ni `profile`. Supprimer un exercice ne touche aucun entraînement, même en cours.

**Cycle** : un seul `current` ; l'app y revient à la réouverture ; démarrer une autre séance y renvoie sans rien créer. Les modifications prennent un `workoutId` et agissent en direct sur `current` ou `workouts` (sans brouillon). Terminer déplace dans `workouts` avec `endedAt` et `rest = null`.

**Temps** : chronomètre = maintenant − `startedAt` ; minuteur = `max(0, rest.endsAt − maintenant)`. `setInterval` ne sert qu'à rafraîchir. Cocher un côté (échauffement compris) remplace `rest` avec le `restSec` de l'exercice ; décocher ne fait rien. Wake lock tant que le minuteur est affiché (clignotement compris), redemandé au retour au premier plan.

**Prévisionnel**
- Source : le dernier entraînement de `workouts` (par `startedAt`), antérieur à celui affiché, où cet `exercise.id` a au moins un côté réalisé hors échauffement, toutes séances et tous lieux.
- Correspondance : même type, même rang dans ce type (compté sur tout l'entraînement pour cet exercice), même côté. Sinon, ou côté non réalisé, ou notation ou latéralité différente : rien.
- Valeur = `{ ...actual, ...next }` de la source ; l'« estimé » affiché suit la même formule sur la série courante.
- Affiché en grisé ; cocher le copie dans les champs `actual` vides sans écraser. Le nombre de séries vient de la séance ; sans historique, champs vides.

**Tonnage et comptage** (une seule implémentation dans `domain/`)
- Seuls les côtés réalisés comptent. L'échauffement est exclu du tonnage et de tous les compteurs de séries, totaux compris ; drop set, AMRAP et échec comptent.
- Totaux (séries, exercices) sur tout l'entraînement ; réalisés, tonnage et muscles sur le réalisé. Une série compte 1 dès qu'un côté est réalisé ; le tonnage additionne les côtés. Exercice réalisé = au moins une série comptée et réalisée.
- `weight_reps` : `kg × reps × m` (kg ≥ 0). `bodyweight_reps` : `max(0, bodyweightKg + kg × m) × reps` (kg négatif = assisté). `duration`, `duration_weight` (kg > 0) : 0. Valeur absente = 0.
- `m` = 2 si équipement `haltères` et bilatéral, sinon 1 (`kg` = un seul haltère ; `poids unique` jamais doublé).

**Conventions** : instants en ms epoch, durées en secondes, charges en kg ; virgule et point acceptés, champ vide = propriété absente, jamais 0 ; libellés et listes définis une fois ; routeur `#` (retour Android fonctionnel) ; un seul composant de confirmation.

**Tests** : minimaux, Vitest sur `store/` (cycle, autonomie, prévisionnel, migrations) et `domain/` (calculs), aucun test d'écran. Minuteur, écran allumé, reprise et mode avion se vérifient à la main.

## UX & Interaction Patterns

Pas de document UX : mise en page libre, simple et lisible sur téléphone, corrigée après essai.

## Cross-Story Dependencies

- S'appuie sur l'epic 1 (store, `parseDocument`, migrations, exercices, séances, profil, confirmation) ; ses données et exports doivent migrer sans perte.
- 2.1 pose le modèle d'entraînement dont dépendent 2.2, 2.3 et 2.4 ; les entraînements de 2.1 doivent migrer sans perte en 2.3.
- L'epic 3 réutilisera le compte-rendu, les calculs et les modifications par `workoutId`.
