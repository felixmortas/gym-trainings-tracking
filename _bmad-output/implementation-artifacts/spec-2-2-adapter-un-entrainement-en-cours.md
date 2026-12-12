---
title: 'Story 2.2 : adapter un entraînement en cours'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: 'ae65d1048d2eda921e09f40430f12a7d67bb2d3c'
review_loop_iteration: 0
followup_review_recommended: true
context: []
warnings: ['oversized']
deferred: []
---

<intent-contract>

## Intent

**Problem:** Un entraînement démarré est figé sur la séance : impossible d'ajuster sur place les exercices, les séries, le tempo ou le repos.

**Approach:** Ajouter au store des modifications nommées qui ne touchent que l'entraînement, et les commandes correspondantes sur la page d'entraînement, dont « Créer un exercice » qui y ramène.

## Boundaries & Constraints

**Always:**
- Les modifications prennent un `workoutId`, agissent en direct sur `current` ou `workouts`, et sont enregistrées à chaque action (AD-7). Ni brouillon, ni bouton « Enregistrer ».
- Elles ne modifient jamais `templates` ni `exercises` (AD-4).
- Un exercice ajouté est copié avec son propre tempo et repos et 3 séries « normale » vides ; une série ajoutée est « normale », vide, avec 2 côtés si l'exercice est unilatéral.
- Retirer une série ou un exercice, même réalisé, se fait en un toucher, sans confirmation.
- L'affichage de l'entraînement continue de ne lire que l'entraînement ; seule la liste « Ajouter un exercice » lit `exercises`.
- Interface en français, code en anglais, ultra minimaliste, lisible sur 360 px. Tests Vitest sur `store/` et `domain/` seulement.

**Block If:** la story exige de modifier un document de cadrage, une version de la stack ou le format du document (aucun champ nouveau : `schemaVersion` reste 3).

**Never:** déplacer une série ; prévisionnel, estimé, minuteur, wake lock (2.3) ; compte-rendu (2.4) ; modification d'un entraînement terminé à l'écran (epic 3) ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Ajouter un exercice | exercice existant | en fin de liste, 3 séries normales, tempo et repos de l'exercice | exercice ou entraînement inconnu : sans effet |
| Ajouter une série | exercice unilatéral | série « normale » en dernier, 2 côtés `done: false`, `actual: {}` | — |
| Supprimer une série | n'importe laquelle, cochée ou non, y compris la dernière restante | elle disparaît avec tous ses côtés ; les autres gardent leurs saisies ; l'exercice reste | id inconnu : sans effet |
| Déplacer | monter ou descendre d'un rang | ordre enregistré, saisies et ressenti suivent | premier vers le haut, dernier vers le bas : sans effet |
| Type, tempo, repos | nouvelle valeur | seul l'entraînement change ; le démarrage suivant reprend la séance | champ tempo ou repos vide : valeur d'avant l'édition ; caractère invalide refusé à la frappe |
| Créer un exercice | depuis la liste de l'entraînement, puis « Enregistrer » | retour à l'entraînement, exercice ajouté, saisies intactes | « Annuler » : rien n'est ajouté |
| Lecture seule | document illisible ou plus récent | commandes désactivées ; store sans effet | bannière existante |

</intent-contract>

## Code Map

Chemins sous `app/src/`.

- `domain/workout.ts` -- `workoutFromTemplate` construit les lignes en ligne : en extraire la création d'une série vide et d'une ligne `WorkoutItem`, réutilisées par les ajouts ; `sideCount`
- `domain/exercise.ts` -- `templateItemFor(exercise)` donne exactement « 3 séries normales, tempo et repos de l'exercice » ; `setTypeLabels`, `timingText`, `timingFrom`
- `store/create-store.ts` -- `changeWorkout`, `changeItem` (gardent lecture seule et enregistrement via `change`) ; `SideRef`
- `store/parse-document.ts` -- lecture seulement : accepte déjà 0 série et 0 ligne ; identifiants de lignes et de séries uniques
- `store/store.test.ts` -- `withWorkout()`, `press`, `squat`, `item()`
- `screens/workout.tsx` -- `Item`, `Running`, `WorkoutPage` ; `ValueInput` garde un texte local (clés stables par `item.id` et `set.id` nécessaires)
- `screens/template-editor.tsx` -- liste « Ajouter un exercice » (`chooseExercise`, option `create`) à partager ; rangée `.set` avec select de type et « × »
- `screens/exercise-form.tsx` -- prop `forTemplate` et `addToDraft` : ajouter le cas « pour l'entraînement »
- `components/timing-fields.tsx` -- `TimingFields` (refuse déjà les caractères invalides ; `fallback` = valeurs reprises si vide)
- `router.ts`, `app.tsx` -- `Page` de genre `exercise`, `pageHref.exerciseForTemplate` ; `main.tsx` ramène déjà à l'entraînement après rechargement
- `style.css` -- `.workout-set`, `.workout-head`, `.set`, `.actions`

## Tasks & Acceptance

**Execution:**
- `domain/workout.ts` -- fabriques d'une série vide et d'une ligne d'entraînement, utilisées aussi par `workoutFromTemplate` -- une seule définition
- `store/create-store.ts` -- `addExercise`, `removeExercise`, `moveExercise`, `addSet`, `removeSet`, `setSetType`, `setTiming` -- AD-4, AD-7
- `store/store.test.ts` -- lignes de la matrice : ajouts, retraits, déplacement, type/tempo/repos, `templates` et `exercises` inchangés, démarrage suivant conforme à la séance, relecture du stockage, lecture seule
- `components/exercise-picker.tsx`, `screens/template-editor.tsx` -- extraire la liste « Ajouter un exercice » avec « Créer un exercice » et l'utiliser aux deux endroits
- `router.ts`, `app.tsx`, `screens/exercise-form.tsx` -- adresse de création d'exercice pour l'entraînement ; à l'enregistrement, ajout à `current` puis retour
- `screens/workout.tsx` -- par exercice : « Monter », « Descendre », « Retirer l'exercice », type de chaque série, retrait de série, « Ajouter une série », tempo et repos repliés ; en bas de liste : « Ajouter un exercice »
- `style.css` -- mise en page des rangées sur 360 px

**Acceptance Criteria:**
- Given un entraînement en cours, when j'ajoute un exercice par la liste, then il apparaît en dernier avec 3 séries normales, et « Tempo et repos » montre ceux de l'exercice.
- Given un exercice unilatéral dans l'entraînement, when j'ajoute puis supprime une série, then 2 lignes (G, D) apparaissent puis disparaissent ensemble, sans confirmation.
- Given des valeurs saisies et des séries cochées, when je choisis « Créer un exercice » et l'enregistre, then je reviens à l'entraînement avec l'exercice ajouté et mes saisies intactes, et le bouton retour ne rouvre pas le formulaire.
- Given un entraînement modifié (exercices, ordre, séries, types, tempo, repos), when je ferme et rouvre l'app, then tout est conservé et la séance enregistrée est inchangée.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 4: (high 0, medium 1, low 3)
- defer: 0
- reject: 15: (high 0, medium 0, low 15)
- addressed_findings:
  - `[medium]` `[patch]` Aucun test ne vérifiait qu'une série ajoutée suit la latéralité de la copie (une régression rendrait le document illisible) : test ajouté, avec un bilatéral et une latéralité modifiée après le démarrage.
  - `[low]` `[patch]` Ajout d'un exercice unilatéral non vérifié (2 côtés par série) : assertion ajoutée.
  - `[low]` `[patch]` Les en-têtes de colonnes restaient affichés pour un exercice sans série : masqués.
  - `[low]` `[patch]` La règle CSS des trois boutons touchait aussi d'autres écrans : limitée à une classe `item-actions`.

## Design Notes

Rangée par série plutôt que tout sur une ligne, faute de place à 360 px :

```
Série 2  [ Normale        v ]  [ × ]
G        [ kg ] [ Reps ]       [x]
D        [ kg ] [ Reps ]       [x]
```

Un bilatéral n'a qu'une ligne de valeurs, sans lettre. Tempo et repos : un `<details>` par exercice, résumé visible (« Tempo 4-0-2-1 · Repos 90 s »), contenu = `TimingFields` avec pour repli les valeurs à l'ouverture de la page.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire, 360 px) sur `npm run preview` -- expected: ajouts, retraits, déplacement, type/tempo/repos, création d'exercice et retour, rechargement, aucun débordement ni erreur console

**Manual checks (if no CLI):**
- Sur le téléphone : largeur des rangées, listes déroulantes, clavier décimal, bouton retour après création d'un exercice.

## Auto Run Result

Status: done

**Résumé :** pendant un entraînement, on peut ajouter un exercice (ou le créer et revenir), retirer, monter ou descendre un exercice, ajouter ou retirer une série, changer le type d'une série, le tempo et le repos. La séance enregistrée et les exercices ne changent pas. Le format des données reste en version 3.

**Fichiers (sous `app/src/`) :**
- `domain/workout.ts` : fabriques d'une série vide et d'une ligne d'entraînement
- `store/create-store.ts` : sept modifications nommées (ajouter, retirer, déplacer, type, tempo et repos)
- `store/store.test.ts` : tests de la matrice
- `screens/workout.tsx` : commandes par exercice et par série, liste d'ajout
- `components/exercise-picker.tsx` : liste « Ajouter un exercice » partagée
- `screens/template-editor.tsx` : utilise la liste partagée
- `screens/exercise-form.tsx`, `router.ts`, `app.tsx` : création d'un exercice depuis l'entraînement
- `style.css` : une rangée de titre par série, boutons sur 360 px

**Revue :** 4 corrections (medium 1, low 3), 0 report, 15 rejets. Revue de suivi recommandée : oui (high 0, medium 1, low 3 ; score 6).

**Vérification :**
- `npm test` (97 tests) et `npm run build` : réussis après corrections.
- Chrome headless (360 px) sur `npm run preview`, rejoué après corrections : 25 contrôles réussis (ajouts, retraits, déplacement, type, tempo, repos, champ repos vidé, création et annulation, retour, rechargement, éditeur de séance), aucun débordement ni erreur console.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone : largeur des rangées, listes déroulantes, clavier décimal, bouton retour et position de défilement après la création d'un exercice.
- Un retrait se fait en un toucher, sans annulation (demandé) ; un double toucher sur « × » peut retirer deux séries.
- Un entraînement vidé de ses exercices peut être terminé et compte comme une réalisation.
- Un champ tempo ou repos vidé reprend la valeur qu'il avait à l'ouverture de la page, pas forcément celle de la séance.
- Après « Monter » ou « Descendre », l'écran ne suit pas l'exercice déplacé.
- `sprint-status.yaml` n'a pas été modifié par ce run.
