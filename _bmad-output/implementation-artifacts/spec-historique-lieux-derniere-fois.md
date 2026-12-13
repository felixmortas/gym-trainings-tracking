---
title: 'Date et lieu modifiables, lieux mémorisés, « dernière fois » par série'
type: 'feature'
created: '2026-12-13'
status: 'done'
baseline_commit: '932ab66fbf44acd5c5eaf4e1cbe7700d744722a8'
review_loop_iteration: 0
context: ['{project-root}/CLAUDE.md']
---

<frozen-after-approval reason="human-owned intent — do not modify unless human renegotiates">

## Intent

**Problem:** La date et le lieu d'un entraînement terminé ne se corrigent pas, un lieu saisi à la main doit être retapé à chaque fois, et pendant l'entraînement on ne voit ni clairement ce qui a été fait la dernière fois ni le ressenti d'alors.

**Approach:** Ajouter date et lieu à la page de correction, mémoriser les lieux personnalisés dans le document, et présenter chaque série dans un encadré « dernière fois (grisé) / série actuelle / prochaine fois », avec la date et le ressenti de la dernière fois sous le nom de l'exercice. L'onglet Profil liste les lieux, chacun sur une ligne avec crayon (renommer) et poubelle (supprimer). Puis installer sur le téléphone avec adb.

## Boundaries & Constraints

**Always:** Interface en français. AD-1 à AD-9 ; tout changement de format suit AD-2. « Dernière fois » = même source et même correspondance que le prévisionnel (AD-5). Aucune donnée existante perdue.

**Ask First:** Toute opération sur le téléphone qui efface des données (désinstallation, données du site).

**Never:** Réécrire le lieu d'un entraînement terminé en renommant ou supprimant un lieu (AD-4). Modifier l'heure ou la durée d'un entraînement. Stocker l'historique « dernière fois ». Modifier les documents de cadrage.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|---|---|---|---|
| Date corrigée | entraînement terminé, nouvelle date | `startedAt` à la nouvelle date, même heure locale ; `endedAt` décalé d'autant (durée inchangée) | N/A |
| Date vide ou invalide | champ effacé | rien ne change | ignorée |
| Lieu libre validé | « Salle X » saisi, champ quitté ou entraînement terminé | proposé ensuite dans la liste, une seule fois, sans les lettres intermédiaires | vide, espaces ou lieu déjà connu : rien |
| Lieu renommé (Profil) | crayon, nouveau nom, validé | liste mise à jour, entraînement en cours compris ; terminés inchangés | vide ou nom déjà pris : rien |
| Lieu supprimé (Profil) | poubelle, confirmation | retiré de la liste (lieux d'origine compris) ; entraînement en cours : « non choisi » ; terminés inchangés | annulation : rien |
| Ancien document (v4) | ouverture ou import | v5 ; la liste contient les deux lieux d'origine et les lieux libres déjà utilisés | copie `epilog.backup` (AD-2) |
| Exercice jamais fait | pas d'historique | ni ligne « dernière fois », ni date, ni ressenti | N/A |
| Série sans équivalent | 4e série, 3 la dernière fois ; ou côté non coché | ligne « dernière fois » avec « — » | N/A |
| Notation ou latéralité changée | historique non comparable | « — » ; date et ressenti restent affichés | N/A |
| Prochaine fois saisie alors | dernière fois 20 kg, prochaine 22 | « dernière fois » montre 20, le grisé de la série actuelle 22 | N/A |

</frozen-after-approval>

## Code Map

- `app/src/domain/app-data.ts` -- types `AppData`, `emptyDocument`
- `app/src/domain/workout.ts` -- `locations` (constantes), `itemForecast` et `rankedSets` : la recherche de la source est à partager
- `app/src/store/create-store.ts` -- `setLocation` (appelé à chaque frappe, donc n'y mémoriser rien), `finishWorkout`, `changeWorkout`
- `app/src/store/parse-document.ts` -- `migrations`, `parseDocument`
- `app/src/store/store.test.ts` -- helper `json()` et fixtures en `schemaVersion` 4
- `app/src/screens/workout.tsx` -- `Location`, `Item` (une série = lignes `.workout-set` + `details.estimate`), `EditPage`
- `app/src/components/choice-field.tsx` -- `toChoice`/`fromChoice`, champ libre sans événement de validation
- `app/src/screens/report.tsx` -- n'affiche pas le lieu aujourd'hui
- `app/src/style.css` -- `.exercises > li`, `.workout-set`, cellules alignées sur 360 px
- `app/src/screens/profile.tsx`, `app/src/components/icon-button.tsx`, `confirm.tsx` -- à réutiliser
- `README.md` -- procédure de mise à jour sur le téléphone

## Tasks & Acceptance

**Execution:**
- [x] `app/src/domain/app-data.ts` -- ajouter `locations: string[]` (liste complète, modifiable ; les constantes n'en sont que la valeur initiale)
- [x] `app/src/store/parse-document.ts` -- migration v5 remplissant `locations` depuis `workouts` et `current` ; validation (textes non vides, sans doublon)
- [x] `app/src/domain/workout.ts` -- fonction `lastTime` (date, ressenti, réel des côtés cochés par série et côté) dont `itemForecast` dérive
- [x] `app/src/store/create-store.ts` -- `saveLocation`, `renameLocation`, `deleteLocation`, mémorisation à `finishWorkout`, `setWorkoutDate` (terminés seulement)
- [x] `app/src/components/choice-field.tsx` -- signaler la validation du texte libre
- [x] `app/src/screens/workout.tsx` -- liste des lieux = `locations` du document ; date et lieu sur `EditPage` ; encadré par série, ligne « dernière fois » non saisissable, ligne « Dernière fois : JJ/MM/AAAA · ressenti »
- [x] `app/src/screens/profile.tsx` -- liste des lieux, renommage en ligne, suppression avec `Confirm`
- [x] `app/src/screens/report.tsx` -- afficher le lieu s'il est renseigné
- [x] `app/src/style.css` -- encadré de série et ligne grisée, sans débordement à 360 px
- [x] `app/src/store/store.test.ts`, `app/src/domain/workout.test.ts` -- cas de la matrice

**Acceptance Criteria:**
- Given un compte-rendu, when « Modifier » puis changement de date et de lieu, then le compte-rendu et la liste Activités les reflètent
- Given un exercice déjà fait, when l'entraînement s'affiche, then chaque série est encadrée et contient la dernière fois (grisée, non modifiable), la série actuelle et « Prochaine fois » (repliée)
- Given les données du téléphone sauvegardées, when la nouvelle version est installée, then les entraînements, exercices et séances sont identiques en nombre et en contenu

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: tout passe

**Installation (adb):** `npm run preview`, `adb reverse tcp:4173 tcp:4173`, ouvrir, fermer et rouvrir l'app ; relire `localStorage` et comparer à `~/Desktop/tmp/epilog-backup-2026-12-13.json` ; capture d'écran de contrôle.

## Suggested Review Order

**Dernière fois**

- Source unique pour l'affichage et le prévisionnel
  [`workout.ts:218`](../../app/src/domain/workout.ts#L218)

- Un encadré par série, ligne grisée non saisissable
  [`workout.tsx:215`](../../app/src/screens/workout.tsx#L215)
  [`style.css:266`](../../app/src/style.css#L266)

**Lieux**

- Migration v5 : lieux d'origine et déjà saisis
  [`parse-document.ts:61`](../../app/src/store/parse-document.ts#L61)

- Mémorisation à la validation, jamais à la frappe
  [`create-store.ts:257`](../../app/src/store/create-store.ts#L257)

- Renommage : entraînements terminés inchangés
  [`create-store.ts:271`](../../app/src/store/create-store.ts#L271)

- Une ligne par lieu dans le Profil
  [`profile.tsx:15`](../../app/src/screens/profile.tsx#L15)

**Date**

- Même heure locale, saisie impossible refusée
  [`workout.ts:22`](../../app/src/domain/workout.ts#L22)

- Fin décalée d'autant : durée conservée
  [`create-store.ts:296`](../../app/src/store/create-store.ts#L296)

**Tests**

- Migration, lieux et date
  [`store.test.ts:1016`](../../app/src/store/store.test.ts#L1016)
