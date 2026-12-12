---
title: 'Story 2.1 : démarrer et noter un entraînement'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: 'acefced08f572548cc8d74bd3711e34b8c6376ab'
review_loop_iteration: 0
followup_review_recommended: true
context: []
warnings: ['oversized']
deferred: []
---

<intent-contract>

## Intent

**Problem:** L'utilisateur peut composer des séances mais pas les réaliser : rien ne garde la trace de ce qu'il a fait.

**Approach:** Ajouter `workouts` et `current` au document (version 3, avec migration), les modifications nommées du store, un bouton « Démarrer » sur chaque séance et la page d'entraînement.

## Boundaries & Constraints

**Always:**
- AD-1 à AD-4, AD-7 : noms et formes du spine. Cette story ajoute `Workout`, `WorkoutItem`, `Side = { done, actual }` et `Values` ; `rest` et `next` attendront la story 2.3. La migration 2 → 3 ajoute `workouts: []` et `current: null` sans toucher au reste.
- Au démarrage, l'entraînement copie le nom de la séance, chaque exercice (tempo et repos de la séance) et le poids du corps. La page d'entraînement ne lit ni `exercises`, ni `templates`, ni `profile`.
- Les modifications d'un entraînement prennent son `workoutId`, agissent en direct sur `current` ou `workouts`, et sont enregistrées à chaque saisie. Ni brouillon, ni bouton « Enregistrer ».
- `parseDocument` valide les nouveaux champs : listes de valeurs, nombres finis, identifiants uniques, 1 côté (bilatéral) ou 2 (unilatéral), `endedAt` nul pour `current` seulement. Un entraînement peut désigner une séance ou un exercice disparu.
- Champs par notation : poids × reps et poids du corps : kg, reps ; durée : durée (s) ; durée + charge : durée (s), kg. kg ≥ 0, sauf poids du corps (négatif permis) et durée + charge (> 0). reps et durée ≥ 0. Virgule ou point ; champ vide ou incomplet = propriété absente.
- Lieux : constantes de `domain/` (« Fitnesspark Chelles », « Fitnesspark Neuilly-Plaisance ») ou texte libre ; non choisi = `""`.
- Chronomètre = maintenant − `startedAt` ; `setInterval` ne sert qu'à rafraîchir.
- Interface en français, code en anglais, CSS simple, ultra minimaliste. Tests Vitest sur `store/` et `domain/` seulement.

**Block If:** la story exige de modifier un document de cadrage ou une version de la stack.

**Never:** ajouter, retirer ou déplacer un exercice ou une série, changer type, tempo ou repos (2.2) ; prévisionnel, estimé, minuteur, wake lock (2.3) ; compte-rendu (2.4) ; liste d'activités, statistiques, modification ou suppression d'un entraînement terminé (epic 3) ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Données epic 1 | stockage ou export en version 2 | tout conservé, `workouts: []`, `current: null` ; `epilog.backup` = texte d'origine, puis écriture en version 3 | copie refusée : rien n'est écrit |
| Démarrage | séance avec exercice unilatéral, 4 séries | `current` créé, 4 séries de 2 côtés, `done: false`, `actual: {}`, `location: ""` | — |
| Démarrage en double | `current` existe | rien n'est créé, l'id en cours est retourné, sa page s'ouvre | — |
| Autonomie | modifier ou supprimer exercice, séance, poids | `current` et `workouts` inchangés | — |
| Saisie | `12,5`, `12.5`, champ vidé, `-10` au poids du corps | 12.5, 12.5, propriété absente, -10 | caractère invalide refusé à la frappe |
| Terminer | `current` | déplacé dans `workouts` avec `endedAt` | id inconnu : sans effet |
| Abandonner | confirmation | `current: null`, rien dans `workouts` | annuler : rien ne change |
| Document v3 invalide | ressenti inconnu, mauvais nombre de côtés, id en double | import refusé ; au chargement : lecture seule | aucune écriture |
| Lecture seule | document illisible ou plus récent | démarrer et saisir désactivés ; store sans effet | bannière existante |

</intent-contract>

## Code Map

- `app/src/domain/app-data.ts` -- types et `emptyDocument`
- `app/src/domain/exercise.ts` -- listes et libellés (`setTypeLabels`, `notationLabels`) ; même endroit ou `domain/workout.ts` pour le neuf
- `app/src/domain/decimal.ts` -- `parseNonNegative` (refuse le signe), `parseDecimal` (> 0), `formatDecimal` (gère le négatif)
- `app/src/store/parse-document.ts` -- `migrations[]` ; réutiliser `exercise()`, `uniqueIds`, `oneOf`, `amount`, `check`
- `app/src/store/create-store.ts` -- `change()` (garde lecture seule + enregistrement) ; `DeepReadonly`
- `app/src/store/store.test.ts` -- `json()`, `addNothing` et les attentes en version 2 doivent suivre la version 3
- `app/src/router.ts` -- `Page`, `pageHref`, `readPage`, `openPage`, `closePage`, `isLeaving` ; le hash de départ est normalisé au chargement du module
- `app/src/app.tsx` -- `subPage(page)` aiguille les sous-pages
- `app/src/screens/templates.tsx` -- liste des séances, `actions()` (commune avec les exercices)
- `app/src/screens/exercise-form.tsx` -- `ChoiceField`, `toChoice`, `fromChoice` (liste + « Autre… ») à sortir dans `components/` pour le lieu ; option vide libellée « Aucun »
- `app/src/screens/profile.tsx` -- modèle de saisie numérique enregistrée à la frappe (`shown`)
- `app/src/components/confirm.tsx` -- `Confirm`, pour l'abandon
- `app/src/style.css` -- `.field`, `.actions`, `.list`, `.set`, `.wide`

## Tasks & Acceptance

**Execution:**
- `app/src/domain/app-data.ts` -- `Workout`, `WorkoutItem`, `Side`, `Values`, ressenti ; document vide -- AD-3
- `app/src/domain/workout.ts`, `workout.test.ts` -- lieux, libellés des ressentis, champs et règles de saisie par notation, création d'un entraînement depuis une séance (instant en paramètre), nombre de réalisations et dernière date d'une séance, durée écoulée formatée -- AD-4, AD-7
- `app/src/store/parse-document.ts` -- migration 2 → 3 et validation -- AD-2
- `app/src/store/create-store.ts`, `store.test.ts` -- `startWorkout`, lieu, valeur d'un côté, « réalisé », ressenti (un second choix l'efface), `finishWorkout`, `abandonWorkout` ; lignes « store » de la matrice, dont un document version 2 en texte littéral et la reprise après relecture du stockage
- `app/src/components/choice-field.tsx`, `app/src/screens/exercise-form.tsx` -- extraire le champ liste + « Autre… », libellé de l'option vide en paramètre
- `app/src/screens/workout.tsx` -- chronomètre, nom, date, lieu ; par exercice : nom, détails masquables (instructions, équipement, marque), une ligne par série et par côté (numéro, G/D, type, champs, case « réalisé »), ressenti ; « Terminer » et « Abandonner »
- `app/src/router.ts`, `app/src/app.tsx` -- sous-page `#/templates/workout` ; à l'ouverture de l'app avec un entraînement en cours, y aller (retour = Séances)
- `app/src/screens/templates.tsx` -- « Démarrer » par séance, nombre de réalisations et date de la dernière ; « Reprendre l'entraînement » s'il y en a un en cours
- `app/src/style.css` -- lignes de série lisibles sur un téléphone de 360 px de large

**Acceptance Criteria:**
- Given une séance, when je touche « Démarrer », then la page d'entraînement s'ouvre, le chronomètre avance et je vois nom, date, lieu à choisir, exercices et séries, une ligne par côté pour un unilatéral.
- Given un entraînement en cours avec des valeurs saisies, des séries cochées, un lieu (liste ou libre) et un ressenti, when je ferme l'app et la rouvre, then la page d'entraînement revient avec tout cela et un chronomètre compté depuis le départ.
- Given un exercice avec instructions, équipement ou marque, when je touche son bouton de détails, then ils s'affichent, puis se masquent.
- Given un entraînement en cours, when je démarre une autre séance, then je reviens sur celui en cours.
- Given un entraînement en cours, when je le termine, then je reviens aux séances et la séance compte une réalisation de plus avec sa date ; when je l'abandonne et confirme, then le compte ne change pas.
- Given la liste des séances, when je la consulte, then chacune affiche son nombre de réalisations (0 compris) et, s'il y en a, la dernière date.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 7: (high 0, medium 2, low 5)
- defer: 0
- reject: 18: (high 0, medium 0, low 18)
- addressed_findings:
  - `[medium]` `[patch]` Aucun test ne terminait un entraînement avec un historique non vide (un écrasement serait passé) : test ajouté.
  - `[medium]` `[patch]` Aucun test ne vérifiait qu'une saisie ne touche que sa série et son entraînement : assertions ajoutées.
  - `[low]` `[patch]` « ,5 » était refusé à la frappe, laissant saisir « 5 » à la place de 0,5 : séparateur en tête accepté.
  - `[low]` `[patch]` Ouverte directement sur la page d'entraînement, sans historique, le retour quittait l'app : il mène à Séances.
  - `[low]` `[patch]` Charge assistée négative non vérifiée par le store ni à la relecture : test ajouté.
  - `[low]` `[patch]` Durées jamais relues dans un test : test ajouté.
  - `[low]` `[patch]` Poids du corps d'un entraînement absent des cas de document invalide : cas ajouté.

## Design Notes

- « Reprendre l'entraînement » : sans ce bouton, un entraînement dont toutes les séances ont été supprimées ne serait plus accessible qu'en relançant l'app.
- « Terminer » ne demande pas de confirmation et revient aux séances ; la story 2.4 remplacera ce retour par le compte-rendu.
- Saisie : un texte partiel (`-`, `12,`, `0` en durée + charge) reste affiché pendant la frappe, mais seule une valeur valide est enregistrée.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire) sur `npm run preview` -- expected: données version 2 migrées avec `epilog.backup`, démarrage, saisie, rechargement avec reprise, terminer, abandonner, aucune exception ni erreur console

**Manual checks (if no CLI):**
- Sur le téléphone : reprise après fermeture complète, mode avion, présence du signe moins sur le clavier décimal (charge assistée), largeur des lignes de série, bouton retour Android.

## Auto Run Result

Status: done

**Résumé :** chaque séance se démarre ; la page d'entraînement affiche le chronomètre, la date, le lieu et les séries, enregistre chaque saisie, et reprend à la réouverture. « Terminer » garde l'entraînement dans l'historique, « Abandonner » le supprime après confirmation. Le document passe en version 3 (`workouts`, `current`).

**Fichiers (sous `app/src/`) :**
- `domain/app-data.ts` : types de l'entraînement
- `domain/workout.ts`, `workout.test.ts` : lieux, ressentis, règles de saisie, création depuis une séance, réalisations, durée
- `store/parse-document.ts` : migration 2 → 3 et validation
- `store/create-store.ts`, `store.test.ts` : démarrer, saisir, terminer, abandonner
- `screens/workout.tsx` : page d'entraînement
- `screens/templates.tsx` : « Démarrer », réalisations, dernière date, « Reprendre l'entraînement »
- `screens/exercise-form.tsx`, `components/choice-field.tsx` : champ liste + « Autre… » partagé
- `router.ts`, `app.tsx`, `main.tsx` : sous-page d'entraînement et reprise à l'ouverture
- `style.css` : lignes de série

**Revue :** 7 corrections (medium 2, low 5), 0 report, 18 rejets. Revue de suivi recommandée : oui (high 0, medium 2, low 5 ; score 11).

**Vérification :**
- `npm test` (90 tests) et `npm run build` : réussis après corrections.
- Chrome headless (360 px) sur `npm run preview`, rejoué après corrections : migration avec `epilog.backup`, démarrage, saisie, réouverture, ouverture directe sur la page puis retour, terminer, abandonner, aucune erreur console.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone : reprise après fermeture complète, mode avion, signe moins sur le clavier décimal (charge assistée), largeur des lignes, bouton retour.
- « Terminer » agit en un toucher et un entraînement terminé ne peut pas encore être supprimé (epic 3).
- Un entraînement sans série cochée, ou d'une séance vide, compte comme une réalisation.
- Une valeur laissée sur « 12, » n'est pas enregistrée.
- Une fois les données en version 3, l'ancienne version de l'app ne peut plus les écrire : un export avant mise à jour est une précaution simple.
- `sprint-status.yaml` n'a pas été modifié par ce run.
