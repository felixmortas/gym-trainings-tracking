---
title: 'Story 2.3 : prévisionnel et minuteur'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: '5d084058ef21220558bfb2a0886a69462afa7ea5'
review_loop_iteration: 0
followup_review_recommended: true
context: []
warnings: ['oversized']
deferred: []
---

<intent-contract>

## Intent

**Problem:** Pendant un entraînement, on ne voit pas ce qu'on a fait la dernière fois et rien ne chronomètre les pauses (FR8, FR9, FR10, NFR7).

**Approach:** Calculer le prévisionnel depuis l'historique (AD-5), l'afficher en grisé, ajouter l'« estimé » replié par série, et un minuteur de pause fixé en haut de l'écran qui maintient l'écran allumé (AD-7). Le format passe en version 4 (`rest`, `next`) avec migration.

## Boundaries & Constraints

**Always:**
- AD-5 : source = dans `workouts`, le dernier (par `startedAt`) antérieur à celui affiché où cet `exercise.id` a au moins un côté réalisé hors échauffement, toutes séances et tous lieux. Correspondance : même type, même rang dans ce type (compté sur tout l'entraînement pour cet exercice), même côté. Sinon, côté source non réalisé, ou notation ou latéralité différente : rien.
- Prévisionnel = `{ ...actual, ...next }` du côté source ; l'estimé affiché suit la même formule sur la série courante ; `next` ne contient que ce qui est saisi. Le prévisionnel n'est jamais stocké (AD-1).
- Cocher copie le prévisionnel dans les champs `actual` vides sans écraser ; décocher n'efface rien. Le nombre de séries vient de la séance.
- AD-7 : minuteur = `max(0, rest.endsAt − maintenant)`, aucun décompte accumulé. Cocher un côté (échauffement compris) de l'entraînement en cours remplace `rest` avec le `restSec` de l'exercice ; décocher ne fait rien ; terminer met `rest` à `null` ; un entraînement terminé n'a jamais de `rest` modifié. À 0 : « 00:00 » clignotant en vert jusqu'à la série suivante. Wake lock tant que le minuteur est affiché, redemandé au retour au premier plan ; son absence ou son refus est sans effet.
- AD-2/AD-3 : `schemaVersion` 4, migration testée qui remplit `rest: null` et `next: {}` sans rien perdre.
- Interface en français, code en anglais, ultra minimaliste, lisible sur 360 px. Tests Vitest sur `store/` et `domain/` seulement.

**Block If:** la story exige de modifier un document de cadrage, une version de la stack, ou un champ hors `rest` et `next`.

**Never:** pause, réglage, son, vibration ou notification du minuteur ; valeur prévue dans une séance ; compte-rendu (2.4) ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Migration | document v3 avec entraînements terminés et en cours | tout est conservé, `rest: null`, `next: {}`, texte d'origine copié avant écriture | forme invalide : lecture seule |
| Exercice déjà fait | autre séance, autre lieu | valeurs de la source par type, rang et côté, y compris si l'exercice figure deux fois | — |
| Sans correspondance | série en plus, côté non réalisé, notation ou latéralité changée, aucun historique | pas de prévisionnel, champs vides | — |
| Source écartée | dernier passage sans côté réalisé hors échauffement | on remonte au précédent qui en a un | — |
| Cocher | `kg` saisi, `reps` vide | `kg` gardé, `reps` reçoit le prévisionnel, `rest.endsAt` = maintenant + `restSec` | — |
| Estimé | saisie puis champ vidé | `next` porte la saisie ; vidé, l'estimé revient au réel | caractère ou valeur interdits : ignorés |
| Entraînement terminé | cocher via son `workoutId` | prévisionnel copié depuis un entraînement antérieur, `rest` reste `null` | — |
| Lecture seule | document illisible ou plus récent | store sans effet | bannière existante |

</intent-contract>

## Code Map

Chemins sous `app/src/`.

- `domain/app-data.ts` -- types `Side`, `Workout` : gagnent `next: Values` et `rest: { endsAt: number } | null`
- `domain/workout.ts` -- `emptySet` et `workoutFromTemplate` (valeurs vides) ; `formatElapsed` réutilisable pour le minuteur ; `valueFields`. Les fonctions lisant l'historique prennent des types structurels en lecture seule (voir `templateHistory`) : `domain/` n'importe pas `DeepReadonly` du store
- `store/parse-document.ts` -- `migrations` (ajouter la 3e), `side`, `workout` ; aides `object`, `array`
- `store/create-store.ts` -- `changeSide` / `changeWorkout`, `setValue`, `setDone`, `finishWorkout`
- `store/store.test.ts` -- aide `json(kg, version = 3)`, `addNothing`, cas `[json(70, 4), 'newer']` et test des migrations à décaler d'une version ; `withWorkout()`
- `screens/workout.tsx` -- `ValueInput` (texte local, `readValue`), `Item`, `Running`, `Chrono` (intervalle de rafraîchissement à partager)
- `components/` -- emplacement du minuteur (`rest-timer.tsx`, Structural Seed de l'architecture)
- `style.css` -- `.workout-set`, `.values`, `details`

## Tasks & Acceptance

**Execution:**
- `domain/app-data.ts` -- champs `next` et `rest` -- AD-3
- `domain/workout.ts` -- valeurs vides ; `estimateOf(side)`, `itemForecast(history, workout, item)` (par série puis côté), `restRemaining(rest, now)` -- AD-5, AD-7
- `domain/workout.test.ts` -- `restRemaining` jamais négatif, rang et côté du prévisionnel
- `store/parse-document.ts` -- migration 3 → 4, lecture de `rest` et `next` -- AD-2
- `store/create-store.ts` -- `setEstimate` (même validation que `setValue`) ; `setDone` copie le prévisionnel et arme `rest` ; `finishWorkout` remet `rest` à `null`
- `store/store.test.ts` -- lignes de la matrice
- `components/use-now.ts`, `components/rest-timer.tsx` -- rafraîchissement partagé avec le chronomètre ; minuteur avec wake lock
- `screens/workout.tsx` -- minuteur en tête ; prévisionnel en `placeholder` des champs réels ; `<details>` « Estimé » par série, pré-rempli et saisissable
- `style.css` -- minuteur collé en haut, clignotement vert, grisé, mise en page 360 px

**Acceptance Criteria:**
- Given un exercice réalisé dans un entraînement précédent, when je le refais, then ses valeurs apparaissent en grisé dans les champs vides, et cocher la série les inscrit.
- Given une série, when je déplie « Estimé », then il montre le réel ; ce que j'y saisis apparaît en grisé à l'entraînement suivant.
- Given un effacement complet d'un champ « Estimé » pendant la saisie, when je tape un autre nombre, then le champ ne se re-remplit pas sous mes doigts (il revient au réel seulement en le quittant).
- Given une série ou un côté coché, when je fais défiler la page, then le minuteur reste visible en haut ; à 0 il clignote en vert jusqu'à la série suivante.
- Given un minuteur en cours, when je ferme puis rouvre l'app (ou verrouille le téléphone), then il affiche le temps restant réel.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 6: (high 0, medium 2, low 4)
- defer: 0
- reject: 15: (high 0, medium 2, low 13)
- addressed_findings:
  - `[medium]` `[patch]` Verrou d'écran refusé ou retiré jamais redemandé tant que la page reste visible : redemandé à chaque nouvelle pause.
  - `[medium]` `[patch]` Aucun test ne distinguait « le plus récent » de deux entraînements antérieurs : test ajouté, dans les deux ordres.
  - `[low]` `[patch]` Le clignotement rendait tout le bandeau transparent sur le contenu : seuls les chiffres clignotent.
  - `[low]` `[patch]` Prévisionnel gris peu lisible sur le fond sombre : gris éclairci.
  - `[low]` `[patch]` La couleur de `placeholder` touchait aussi les champs tempo et repos : règle limitée aux lignes de série.
  - `[low]` `[patch]` Aucun test ne vérifiait que « Terminer » arrête un minuteur en cours : test ajouté.

## Design Notes

`ValueInput` sert au réel et à l'estimé. Pour l'estimé, la valeur affichée hors saisie est `next ?? actual` alors que la valeur enregistrée est `next` : garder le texte tapé tant que le champ a le focus, sinon effacer le champ le re-remplirait aussitôt.

Le minuteur n'est affiché que si `rest` existe (après la première série cochée) : c'est ce qui borne le wake lock (AD-7).

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire, 360 px) sur `npm run preview` -- expected: grisé, cochage, estimé, minuteur collé en haut et clignotant, rechargement, migration d'un document v3, aucun débordement ni erreur console

**Manual checks (if no CLI):**
- Sur le téléphone : verrouiller puis déverrouiller (minuteur juste), écran qui reste allumé, clignotement, mode avion.

## Auto Run Result

Status: done

**Résumé :** pendant un entraînement, les valeurs de la dernière fois apparaissent en grisé (AD-5) et cocher une série les inscrit dans les champs vides. Chaque série a un « Estimé » replié, qui devient le prévisionnel suivant. Cocher lance un minuteur de pause collé en haut, qui garde l'écran allumé et clignote en vert à 0. Le format des données passe en version 4, avec migration.

**Fichiers (sous `app/src/`) :**
- `domain/app-data.ts` : champs `next` et `rest`
- `domain/workout.ts` : estimé, prévisionnel, pause restante
- `store/parse-document.ts` : version 4, migration et lecture des nouveaux champs
- `store/create-store.ts` : saisie de l'estimé, cochage (copie et minuteur), fin d'entraînement
- `components/rest-timer.tsx` : minuteur et verrou d'écran (nouveau)
- `components/use-now.ts` : rafraîchissement partagé avec le chronomètre (nouveau)
- `screens/workout.tsx` : minuteur, prévisionnel en grisé, « Estimé »
- `style.css` : bandeau collé en haut, clignotement, grisé
- `domain/workout.test.ts`, `store/store.test.ts` : tests de la matrice

**Revue :** 6 corrections (medium 2, low 4), 0 report, 15 rejets. Revue de suivi recommandée : oui (high 0, medium 2, low 4 ; score 10).

**Vérification :**
- `npm test` (113 tests) et `npm run build` : réussis après corrections.
- Chrome headless (360 px) sur `npm run preview`, rejoué après corrections : migration d'un document v3 avec copie intacte, grisé, cochage, estimé, clignotement, minuteur collé au défilement et juste après rechargement, aucun débordement ni erreur console. Le verrou d'écran y était simulé.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone : minuteur après verrouillage, écran qui reste allumé, lisibilité du grisé et du clignotement, mode avion.
- Une fois cette version ouverte, les données sont en version 4 : une ancienne version de l'app ne les ouvre qu'en lecture seule. Exporter avant la mise à jour.
- Un estimé saisi sur un côté jamais coché n'est pas repris la fois suivante (AD-5), sans que l'écran le signale.
- Un passage dont la série est cochée sans aucune valeur sert quand même de source : le prévisionnel est alors vide (AD-5).
- Le minuteur et le verrou d'écran n'existent que sur la page d'entraînement. Après 00:00, l'écran reste allumé tant que cette page est affichée (AD-7).
- Un repos de 0 s affiche aussitôt « 00:00 » clignotant.
- Au premier cochage, l'apparition du bandeau peut décaler le contenu ; non vérifié.
- `sprint-status.yaml` n'a pas été modifié par ce run.
