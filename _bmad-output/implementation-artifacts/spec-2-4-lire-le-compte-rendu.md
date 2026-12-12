---
title: 'Story 2.4 : lire le compte-rendu'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: 'f2c99a05bd26e0e854d05918e563a61f464681aa'
review_loop_iteration: 0
followup_review_recommended: false
context: []
warnings: []
deferred: []
---

<intent-contract>

## Intent

**Problem:** « Terminer » ramène aux séances sans montrer ce qui a été accompli (FR12, FR14, FR15, FR23, FR24).

**Approach:** Calculer le compte-rendu dans `domain/` à partir du seul entraînement (AD-4, AD-6) et l'ouvrir à la place de la page d'entraînement quand on termine.

## Boundaries & Constraints

**Always:**
- Synthèse : date (`startedAt`), nom, exercices réalisés / totaux, durée (`endedAt − startedAt`), masse totale en kg, séries réalisées / totales, séries par muscle. Détail par exercice : nom, ressenti, masse, et par série réalisée le type, le poids et les reps (la durée pour les notations en durée).
- AD-6, une seule implémentation dans `domain/` : seuls les côtés réalisés comptent ; échauffement exclu du tonnage et de tous les compteurs de séries, totaux compris ; drop set, AMRAP et échec comptent ; une série compte 1 dès qu'un côté est réalisé, le tonnage additionne les côtés. Totaux (séries, exercices) sur tout l'entraînement ; réalisés, tonnage et muscles sur le réalisé. Exercice réalisé = au moins une série comptée et réalisée.
- Tonnage d'un côté, valeur absente = 0 : `weight_reps` `kg × reps × m` ; `bodyweight_reps` `max(0, bodyweightKg + kg × m) × reps` ; `duration`, `duration_weight` : 0. `m` = 2 si équipement `haltères` et bilatéral, sinon 1.
- Le détail masque les séries et côtés non réalisés, et les exercices sans série réalisée.
- Rien n'est stocké : pas de changement de format. Le compte-rendu ne lit ni `exercises`, ni `templates`, ni `profile`.
- Interface en français, code en anglais, ultra minimaliste, lisible sur 360 px. Tests Vitest sur `domain/` seulement pour les calculs.

**Block If:** la story exige de modifier un document de cadrage, une version de la stack ou le format des données.

**Never:** modifier ou supprimer un entraînement, liste d'activités, statistiques (epic 3) ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Échauffement | côtés réalisés en échauffement | hors tonnage et compteurs, totaux compris ; visibles dans le détail | — |
| Unilatéral | paire avec un ou deux côtés réalisés | 1 série ; tonnage des côtés réalisés, jamais doublé | — |
| Haltères bilatéraux | 10 kg × 8 | 160 kg | — |
| Poids du corps | 80 kg, charge −10, 0 ou absente ; poids du corps `null` | `max(0, poids + kg × m) × reps` ; `null` compte 0 | — |
| Durée | `duration`, `duration_weight` | 0 kg, série comptée, durée affichée | — |
| Valeur absente | côté réalisé sans reps ou sans kg | tonnage 0 pour `kg × reps` ; « — » dans le détail | — |
| Rien de réalisé | entraînement terminé sans case cochée | 0 / n, 0 kg, aucun muscle, détail vide | — |
| Id inconnu | adresse d'un entraînement absent | « Entraînement introuvable. » et retour aux séances | — |

</intent-contract>

## Code Map

Chemins sous `app/src/`.

- `domain/app-data.ts` -- types `Workout`, `WorkoutItem`, `Side`, `Values` (lecture seule ici)
- `domain/workout.ts` -- `valueFields`, `valueLabels`, `sideLabels`, `feelingLabels`, `formatElapsed` à réutiliser. Les fonctions lisant le store prennent des types structurels en lecture seule (voir `PastWorkout`) : `domain/` n'importe pas `DeepReadonly` du store
- `domain/exercise.ts` -- `muscles` (ordre d'affichage), `setTypeLabels`
- `domain/decimal.ts` -- `formatDecimal` (virgule)
- `router.ts` -- `Page`, `pageHref`, `readPage`, `openPage`, `closePage` ; `history.state.pushed` indique que l'entrée précédente est dans l'app
- `app.tsx` -- `subPage`
- `screens/workout.tsx` -- `finish()` dans `Running` (`store.finishWorkout` puis `closePage`) ; `WorkoutPage` rend `null` seulement si `isLeaving()`
- `store/create-store.ts` -- `finishWorkout` déplace dans `workouts` (inchangé)
- `style.css` -- styles existants

## Tasks & Acceptance

**Execution:**
- `domain/report.ts` -- `workoutReport(workout)` : synthèse, séries par muscle (ordre de `muscles`, sans les zéros) et détail filtré avec masse par exercice -- AD-6, réutilisable par l'epic 3
- `domain/report.test.ts` -- lignes de la matrice de calcul -- AD-9
- `router.ts` -- page `report` avec l'id de l'entraînement, et `replacePage` qui remplace la sous-page courante -- retour Android vers Séances, pas vers l'entraînement terminé
- `screens/report.tsx`, `app.tsx` -- afficher le compte-rendu lu dans `workouts` ; id inconnu : message et retour
- `screens/workout.tsx` -- « Terminer » ouvre le compte-rendu
- `style.css` -- tableau des séries sur 360 px

**Acceptance Criteria:**
- Given un entraînement en cours, when je le termine, then son compte-rendu s'ouvre avec la synthèse et le détail par exercice.
- Given le compte-rendu ouvert, when je fais « retour » sur Android, then je reviens aux Séances.
- Given le compte-rendu ouvert, when je recharge la page, then il s'affiche à nouveau.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 3: (high 0, medium 0, low 3)
- defer: 0
- reject: 16: (high 0, medium 2, low 14)
- addressed_findings:
  - `[low]` `[patch]` La masse et le ressenti par exercice n'étaient vérifiés par aucun test : assertions ajoutées.
  - `[low]` `[patch]` Aucun test ne réalisait de série AMRAP ou échec : elles le sont désormais, avec tonnage et compteurs.
  - `[low]` `[patch]` Le commentaire CSS du tableau promettait des colonnes alignées partout : reformulé.

## Design Notes

- Un échauffement coché est une « série réalisée » : le détail l'affiche, même si l'exercice n'a que cela, alors que les compteurs et le tonnage l'ignorent.
- « Exercices » compte les lignes de l'entraînement (un exercice présent deux fois compte deux fois), comme à l'écran.
- La masse est arrondie à 2 décimales à l'affichage seulement.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire, 360 px) sur `npm run preview` -- expected: terminer ouvre le compte-rendu, totaux justes, retour vers Séances, rechargement, aucun débordement ni erreur console

**Manual checks (if no CLI):**
- Sur le téléphone : terminer un entraînement, lire le compte-rendu, bouton retour.

## Auto Run Result

Status: done

**Résumé :** « Terminer » ouvre désormais le compte-rendu à la place de la page d'entraînement : date, durée, exercices et séries réalisés / totaux, masse totale, séries par muscle, puis le détail des seules séries réalisées. Tout est calculé depuis l'entraînement ; le format des données ne change pas (version 4).

**Fichiers (sous `app/src/`) :**
- `domain/report.ts` : calcul du compte-rendu (nouveau)
- `domain/report.test.ts` : tests des calculs (nouveau)
- `screens/report.tsx` : page du compte-rendu (nouveau)
- `router.ts` : page `report` et `replacePage`
- `app.tsx` : affichage de la page
- `screens/workout.tsx` : « Terminer » ouvre le compte-rendu
- `style.css` : synthèse et tableau des séries

**Revue :** 3 corrections (low 3), 0 report, 16 rejets. Revue de suivi recommandée : non (high 0, medium 0, low 3 ; score 3).

**Vérification :**
- `npm test` (129 tests) et `npm run build` : réussis après corrections.
- Chrome headless (360 px, profil temporaire) sur `npm run preview`, après corrections : terminer ouvre le compte-rendu, totaux justes, côté droit seul, ressenti, durée et « — » affichés, rechargement, retour vers Séances, id inconnu, aucun débordement ni erreur console.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone (lisibilité, bouton retour d'Android).
- Une fois quitté, le compte-rendu n'est plus accessible depuis l'interface avant la liste de l'epic 3 ; un « Terminer » touché par erreur ne se défait pas non plus.
- Sans poids renseigné dans le profil au démarrage, les exercices au poids du corps ne comptent que la charge ajoutée (AD-6), sans que l'écran le signale.
- Un exercice dont seul l'échauffement est coché figure dans le détail avec 0 kg, sans compter comme réalisé.
- `sprint-status.yaml` n'a pas été modifié par ce run.
