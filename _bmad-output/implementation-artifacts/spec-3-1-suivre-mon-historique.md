---
title: 'Story 3.1 : suivre mon historique'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: '7b71d272094674ba7ec61abd0886724b7bb18765'
review_loop_iteration: 0
followup_review_recommended: true
context:
  - '{project-root}/_bmad-output/implementation-artifacts/epic-3-context.md'
warnings: []
deferred: []
---

<intent-contract>

## Intent

**Problem:** L'onglet Activités est vide : les entraînements terminés ne peuvent être ni retrouvés, ni corrigés, ni supprimés (FR16 à FR19).

**Approach:** Afficher dans Activités les statistiques et la liste des entraînements, calculées dans `domain/`, et ajouter au compte-rendu « Modifier » (mêmes contrôles que pendant l'entraînement) et « Supprimer ».

## Boundaries & Constraints

**Always:**
- Résumé : nombre d'entraînements de la semaine (à partir du lundi) et du mois, et semaines consécutives avec au moins un entraînement ; une semaine en cours encore vide ne casse pas la série. Heure locale, entraînement daté par `startedAt`.
- Liste du plus récent au plus ancien ; chaque ligne affiche date, nom, durée, séries effectives (réalisées, hors échauffement) et masse totale, et ouvre le compte-rendu. Calculs par `workoutReport`, sans seconde implémentation.
- Modifier : exercices (ajouter, retirer, déplacer), séries, types, valeurs, réalisé, estimé, ressenti, tempo et repos ; en direct sur l'entraînement terminé, par les fonctions du store existantes. Totaux recalculés ; `templates`, `current` et tout `rest` restent intacts.
- Supprimer : confirmation par `Confirm`, puis disparition de la liste et des statistiques.
- Rien de calculé n'est stocké, format inchangé. Interface en français, code en anglais, ultra minimaliste, lisible sur 360 px. Tests Vitest sur `domain/` et `store/` seulement.

**Block If:** la story exige de modifier un document de cadrage, une version de la stack ou le format des données.

**Never:** corriger le lieu, la date, la durée ou le nom ; filtres, recherche, graphiques ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Aucun entraînement | `workouts` vide | 0, 0, 0 ; « Aucun entraînement. » | — |
| Semaine en cours vide | entraînements les 2 semaines précédentes | semaine 0, série 2 | — |
| Trou | rien la semaine passée ni en cours | série 0 | — |
| Trou ancien | semaine en cours, puis une semaine vide avant | série 1 | — |
| Limite de semaine | dimanche 23 h 59 et lundi 0 h | deux semaines distinctes | — |
| Mois à cheval | semaine commençant le mois précédent | compte pour la semaine, pas pour le mois ; même mois d'une autre année exclu | — |
| Changement d'heure, d'année | semaines consécutives autour | série non interrompue | — |
| Correction | valeur ou série d'un entraînement terminé | totaux recalculés ; séance, `current` et `rest` identiques | — |
| Suppression | id connu / inconnu | retiré de `workouts` / sans effet | lecture seule : sans effet |
| Id inconnu | compte-rendu ou correction d'un id absent | « Entraînement introuvable. » et retour | — |

</intent-contract>

## Code Map

Chemins sous `app/src/`.

- `screens/activities.tsx` -- titre seul aujourd'hui
- `domain/report.ts` -- `workoutReport(w)` donne `name`, `startedAt`, `durationMs`, `sets.done`, `massKg`
- `domain/workout.ts` -- `formatElapsed`, `templateHistory` (lit déjà `workouts`)
- `domain/decimal.ts` -- `formatDecimal` ; `formatMass` est local à `screens/report.tsx`, à partager
- `screens/report.tsx` -- compte-rendu ; bouton « Retour aux séances » si id inconnu
- `screens/workout.tsx` -- `Item` (avec `ValueInput`, `Timing`, `Details`), la liste et `ExercisePicker` dans `Running` : à réutiliser pour la correction ; `WorkoutPage` montre le patron `isLeaving()`
- `screens/exercise-form.tsx` -- `addTo === 'workout'` ajoute aujourd'hui à `current` seulement
- `router.ts` -- `Page`, `pageHref`, `readPage`, `readRoute` (toute sous-page = `templates`), `closePage` (repli sur `#/templates`)
- `app.tsx` -- `subPage`
- `store/create-store.ts` -- `changeWorkout` agit déjà sur `current` ou `workouts` ; `setDone` n'arme pas le minuteur si `endedAt !== null` ; `abandonWorkout` ne vise que `current`
- `store/store.test.ts` -- `fakeStorage` et aides de test
- `style.css` -- `.list`, `.summary`, `.actions`, `.wide`

## Tasks & Acceptance

**Execution:**
- `domain/stats.ts`, `domain/stats.test.ts` -- `activityStats(workouts, now)` : semaine, mois, série ; lignes de calendrier de la matrice -- AD-9
- `domain/decimal.ts` -- `formatMass` partagé
- `store/create-store.ts`, `store/store.test.ts` -- `deleteWorkout(id)` sur `workouts` ; tests suppression et correction
- `router.ts`, `app.tsx` -- `#/activities/report/<id>` et `#/activities/edit/<id>` sous l'onglet Activités ; le repli de `closePage` va à l'onglet courant ; l'exercice créé porte l'id de l'entraînement visé
- `screens/workout.tsx`, `screens/exercise-form.tsx` -- page de correction réutilisant la liste d'exercices, sans lieu, chronomètre, minuteur, Abandonner ni Terminer ; un bouton « Retour au compte-rendu » quitte la correction (« OK » est déjà un ressenti)
- `screens/report.tsx` -- « Modifier » et « Supprimer » (désactivés en lecture seule)
- `screens/activities.tsx`, `style.css` -- résumé et liste cliquable

**Acceptance Criteria:**
- Given des entraînements terminés, when j'ouvre Activités, then je vois semaine, mois, semaines consécutives et la liste.
- Given la liste, when je touche un entraînement, then son compte-rendu s'ouvre et « retour » Android revient à Activités.
- Given un compte-rendu, when je le modifie puis valide, then il affiche les nouveaux totaux.
- Given la page de correction, when je crée un exercice, then il est ajouté à cet entraînement et non à celui en cours.
- Given un compte-rendu, when je supprime et confirme, then je quitte la page et l'entraînement n'est plus dans la liste ni les statistiques.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 6: (high 0, medium 1, low 5)
- defer: 0
- reject: 12: (high 0, medium 3, low 9)
- addressed_findings:
  - `[medium]` `[patch]` Compteurs périmés quand l'app est reprise une autre semaine ou un autre mois : rafraîchis au retour au premier plan.
  - `[low]` `[patch]` Passage en lecture seule pendant la confirmation : la page se fermait comme après une suppression ; elle reste.
  - `[low]` `[patch]` `deleteWorkout` réécrivait le document pour un id inconnu : sans effet désormais, et le test le vérifie.
  - `[low]` `[patch]` Deux boutons « OK » sur la page de correction : celui qui la quitte devient « Retour au compte-rendu » (tâche mise à jour).
  - `[low]` `[patch]` Aucun test ne comptait plus d'un entraînement par semaine : cas ajouté.
  - `[low]` `[patch]` Dans le test des stats, `now` était calculé avant de fixer le fuseau : fuseau posé d'abord.

## Design Notes

- Le compte-rendu passe sous l'onglet Activités. Après « Terminer », « retour » mène toujours aux Séances (story 2.4).
- Pas de brouillon ni d'annulation en correction (AD-7) : chaque saisie est enregistrée.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire, 360 px) sur `npm run preview` -- expected: liste, stats, correction, suppression, retour, aucun débordement ni erreur console

**Manual checks (if no CLI):**
- Sur le téléphone : ouvrir Activités, corriger puis supprimer un entraînement, bouton retour.

## Auto Run Result

Status: done

**Résumé :** Activités affiche les entraînements de la semaine et du mois, les semaines consécutives et la liste des entraînements. Le compte-rendu propose « Modifier » (saisies enregistrées en direct) et « Supprimer » (avec confirmation). Format des données inchangé (version 4).

**Fichiers (sous `app/src/`) :**
- `domain/stats.ts`, `domain/stats.test.ts` : statistiques et leurs tests (nouveaux)
- `domain/decimal.ts` : `formatMass` partagé
- `store/create-store.ts`, `store/store.test.ts` : `deleteWorkout` ; tests de correction et suppression
- `router.ts`, `app.tsx` : compte-rendu et correction sous l'onglet Activités
- `screens/activities.tsx`, `style.css` : résumé et liste
- `screens/report.tsx` : boutons et confirmation
- `screens/workout.tsx` : page de correction, liste d'exercices partagée
- `screens/exercise-form.tsx` : l'exercice créé va à l'entraînement visé

**Revue :** 6 corrections (medium 1, low 5), 0 report, 12 rejets. Revue de suivi recommandée : oui (high 0, medium 1, low 5 ; score 8).

**Vérification :**
- `npm test` (138 tests) et `npm run build` : réussis après corrections.
- Chrome headless (360 px, profil temporaire, `vite preview` sur le port 4188) : à l'implémentation, parcours liste, compte-rendu, correction, création d'exercice, suppression et retour ; après corrections, ordre de la liste, rafraîchissement à la reprise, retour au compte-rendu et suppression. Aucune erreur console.
- Ligne « Id inconnu » de la matrice : vérifiée dans le navigateur seulement (pas de test d'écran, AD-9).

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone.
- En correction, retirer une série ou un exercice agit d'un seul toucher, sans confirmation ni annulation, comme pendant l'entraînement.
- En correction, une valeur saisie sur une série non cochée n'apparaît ni dans le compte-rendu ni dans les totaux ; cocher « Fait » remplit les champs vides avec le prévisionnel.
- Un entraînement sans aucune série réalisée compte dans les statistiques.
- Après « Terminer », le compte-rendu met en évidence l'onglet Activités, mais « retour » mène aux Séances.
- `sprint-status.yaml` n'a pas été modifié par ce run.
