---
title: 'Story 1.3 : gérer mes exercices et mes séances'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: '118754f493495eb87292b6a68204edd42ae4bfc7'
review_loop_iteration: 0
followup_review_recommended: true
context: []
warnings: ['oversized']
deferred: []
---

<intent-contract>

## Intent

**Problem:** L'utilisateur ne peut ni créer ses exercices ni composer ses séances : l'onglet Séances est vide.

**Approach:** Ajouter `exercises` et `templates` au document (version 2, avec migration), les modifications nommées du store, puis l'onglet Séances : deux listes, un formulaire d'exercice et un éditeur de séance.

## Boundaries & Constraints

**Always:**
- AD-1, AD-2, AD-3, AD-4 : formes `Exercise`, `Template`, `TemplateItem`, `SetType` exactement comme dans le spine ; la migration 1 → 2 ajoute `exercises: []` et `templates: []` sans toucher au reste.
- `parseDocument` valide la forme des nouveaux champs : valeurs des listes, nombres finis ≥ 0, identifiants uniques, tout `exerciseId` de séance désigne un exercice existant. Sinon : illisible.
- Listes et libellés des valeurs codées définis une seule fois dans `domain/` ; muscles, équipements et marques stockés tels qu'écrits dans `docs/muscu-app-initial-specs.md`.
- Exercice : nom et muscle obligatoires ; notation par défaut poids × reps, latéralité bilatéral, tempo 4/0/2/1, repos 90 s ; équipement, marque, instructions vides = propriété absente.
- Séance : nom obligatoire ; aucune valeur prévue (kg, reps, durée).
- Interface en français, code en anglais, CSS simple, ultra minimaliste. Le retour Android revient à la page précédente.
- Tests Vitest sur `store/` et `domain/` seulement.

**Block If:** la story exige de modifier un document de cadrage ou une version de la stack.

**Never:** démarrer une séance, nombre de réalisations, dernière date, `workouts`, `current` (epic 2) ; réordonner les exercices d'une séance ; recherche, tri ou duplication ; nouvelle dépendance ; test d'écran ; requête réseau.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Données 1.2 | stockage ou export en version 1 | poids conservé, listes vides ; `epilog.backup` = texte d'origine, puis écriture en version 2 | copie refusée : rien n'est écrit |
| Exercice incomplet | nom vide (ou espaces) ou muscle non choisi | rien n'est enregistré | message dans le formulaire |
| Tempo ou repos vidé | champ vide à l'enregistrement | exercice : valeur par défaut ; séance : valeur de l'exercice | caractère invalide refusé à la frappe |
| Équipement libre | « Autre… » puis `Kettlebell` | stocké `Kettlebell` ; vide : propriété absente | — |
| Ajout à une séance | exercice au tempo 3/1/1/0, repos 120 | item avec ce tempo, ce repos, 3 séries `normal` | — |
| Modifier un exercice | exercice utilisé dans une séance | la séance garde ses tempo et repos, affiche le nouveau nom | — |
| Supprimer un exercice | utilisé dans des séances | confirmation listant leurs noms ; retiré de toutes leurs lignes, séances conservées | annuler : rien ne change |
| Exercice supprimé ailleurs | brouillon de séance le contenant (autre fenêtre) | ligne absente à l'affichage et à l'enregistrement | — |
| Lecture seule | document illisible ou plus récent | créer, modifier, supprimer désactivés ; store sans effet | bannière existante |
| Document v2 invalide | muscle inconnu, `exerciseId` orphelin, id en double | import refusé ; au chargement : lecture seule | aucune écriture |

</intent-contract>

## Code Map

- `app/src/domain/app-data.ts` -- `AppData` (`schemaVersion`, `profile`) et `emptyDocument` à étendre
- `app/src/domain/decimal.ts` -- `parseDecimal` refuse 0 ; tempo et repos acceptent 0, il faut une variante ≥ 0 (ne pas changer le comportement du poids) ; `formatDecimal` réutilisable
- `app/src/store/parse-document.ts` -- `migrations: []` à remplir ; `parseDocument` reconstruit un objet avec les seuls champs connus, même règle pour les nouveaux
- `app/src/store/create-store.ts` -- `createStore` : `save`, garde `readOnly`, `DeepReadonly` (à exporter) ; modèle `setBodyweight` pour les nouvelles modifications ; sauvegarde avant migration déjà en place (`pendingBackup`)
- `app/src/store/store.test.ts` -- les attentes en version 1 et les migrations factices (`addNothing`, test d'ordre) doivent suivre la version 2
- `app/src/router.ts` -- trois routes `#/…` exactes ; hash inconnu = Activités ; à étendre aux sous-pages de Séances
- `app/src/app.tsx` -- `tabs[currentRoute.value]`, `aria-current` : l'onglet Séances reste actif sur ses sous-pages
- `app/src/components/confirm.tsx` -- `Confirm` à réutiliser (`message` en `string` : à élargir pour lister les séances)
- `app/src/screens/templates.tsx` -- seulement le `<h1>`
- `app/src/screens/profile.tsx` -- modèle de saisie numérique avec refus de caractère
- `app/src/style.css` -- `.field`, `.actions`, `.error`, `button.primary` ; pas encore de style pour `select`, `textarea`, listes

## Tasks & Acceptance

**Execution:**
- `app/src/domain/app-data.ts` -- types et document vide -- AD-3
- `app/src/domain/exercise.ts`, `exercise.test.ts` -- listes, libellés, valeurs par défaut, création d'un `TemplateItem` à partir d'un exercice
- `app/src/domain/decimal.ts`, `decimal.test.ts` -- saisie d'un nombre ≥ 0
- `app/src/store/parse-document.ts` -- migration 1 → 2 et validation -- AD-2
- `app/src/store/create-store.ts`, `store.test.ts` -- `saveExercise` (retourne l'id), `deleteExercise` (retire des séances), `saveTemplate` (écarte les exercices disparus), `deleteTemplate` ; lignes « store » de la matrice, dont un export réel de la 1.2 en texte littéral
- `app/src/router.ts` -- sous-pages : créer/modifier un exercice, créer/modifier une séance
- `app/src/screens/templates.tsx` -- boutons « Créer une séance » et « Créer un exercice », liste des séances (nom, nombre d'exercices, Modifier, Supprimer), liste des exercices (Modifier, Supprimer), confirmations
- `app/src/screens/exercise-form.tsx` -- tous les champs ; équipement et marque : liste avec « Autre… » ; Enregistrer et Annuler
- `app/src/screens/template-editor.tsx` -- nom, liste déroulante d'ajout avec « Créer un exercice », par exercice : séries (ajouter, retirer, type), tempo, repos, retirer ; brouillon conservé pendant la création d'un exercice
- `app/src/app.tsx`, `app/src/components/confirm.tsx`, `app/src/style.css` -- aiguillage des sous-pages, contenu de confirmation, styles lisibles sur téléphone

**Acceptance Criteria:**
- Given l'onglet Séances, when je crée un exercice avec tous ses champs, then il apparaît dans la liste et se retrouve identique après réouverture de l'app et « Modifier ».
- Given une séance en cours de saisie, when je choisis « Créer un exercice » et l'enregistre, then je reviens à la séance, exercice ajouté, saisie intacte ; when j'annule ou fais retour, then je reviens à la séance inchangée.
- Given un formulaire enregistré ou annulé, when j'appuie sur retour, then le formulaire ne se rouvre pas.
- Given une séance, when je retire la série de mon choix et change un type, then l'enregistrement conserve exactement cette suite de séries.
- Given la liste des séances, when je la consulte, then chacune affiche son nombre d'exercices et se supprime après confirmation.
- Given un exercice utilisé, when je choisis Supprimer, then la confirmation nomme les séances concernées.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 8: (high 0, medium 0, low 8)
- defer: 0
- reject: 16: (high 0, medium 0, low 16)
- addressed_findings:
  - `[low]` `[patch]` Le brouillon de séance restait après Enregistrer ou Annuler (rouvrable par l'historique, doublon possible) : il est effacé.
  - `[low]` `[patch]` Une séance supprimée dans une autre fenêtre était recréée à l'enregistrement : l'éditeur affiche « introuvable ».
  - `[low]` `[patch]` Même défaut pour un exercice supprimé pendant sa modification : formulaire « introuvable », Enregistrer désactivé.
  - `[low]` `[patch]` La perte des champs facultatifs à l'enregistrement n'aurait fait échouer aucun test : valeurs littérales vérifiées.
  - `[low]` `[patch]` Le cas « id d'exercice en double » était rejeté à cause d'un `exerciseId` orphelin : le document n'a plus que ce défaut.
  - `[low]` `[patch]` Repli d'un champ vidé testé seulement avec les valeurs par défaut : ajout d'un repli sur l'exercice.
  - `[low]` `[patch]` Un nom long sans espace pouvait déborder de la confirmation : `overflow-wrap` sur `dialog`.
  - `[low]` `[patch]` Règle CSS `legend` inutilisée : supprimée.

## Design Notes

- Brouillon de séance en mémoire, hors du composant (signal), pour survivre au passage par le formulaire d'exercice. « Créer une séance » et « Modifier » repartent d'un brouillon neuf ; aucun avertissement d'abandon.
- Après Enregistrer ou Annuler, revenir dans l'historique plutôt qu'empiler une page ; sur une sous-page ouverte directement (rechargement), remplacer par `#/templates` sans quitter l'app.
- Enregistrement explicite (bouton) pour exercice et séance, contrairement au poids.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire) sur `npm run preview` -- expected: données version 1 migrées avec `epilog.backup`, création, modification et suppression, aller-retour vers « Créer un exercice » saisie intacte, retour navigateur cohérent, aucune exception

**Manual checks (if no CLI):**
- Sur le téléphone : listes déroulantes, clavier décimal, bouton retour Android dans les formulaires et la confirmation.

## Auto Run Result

Status: done

**Résumé :** l'onglet Séances permet de créer, modifier et supprimer exercices et séances. Le document passe en version 2 (`exercises`, `templates`), avec migration des données et exports de la 1.2.

**Fichiers (sous `app/src/`) :**
- `domain/app-data.ts` : nouveaux types
- `domain/exercise.ts`, `exercise.test.ts` : listes, libellés, valeurs par défaut, tempo et repos
- `domain/decimal.ts`, `decimal.test.ts` : saisie d'un nombre ≥ 0
- `store/parse-document.ts` : migration 1 → 2 et validation de la forme
- `store/create-store.ts`, `store.test.ts` : enregistrement et suppression des exercices et séances
- `router.ts`, `app.tsx` : sous-pages de Séances et historique
- `screens/templates.tsx` : listes et confirmations
- `screens/exercise-form.tsx`, `template-editor.tsx` : formulaire d'exercice et éditeur de séance
- `components/timing-fields.tsx`, `confirm.tsx` : champs tempo et repos, confirmation à contenu riche
- `style.css` : styles des nouveaux éléments

**Revue :** 8 corrections (low), 0 report, 16 rejets. Revue de suivi recommandée : oui (high 0, medium 0, low 8 ; score 8).

**Vérification :**
- `npm test` (47 tests) et `npm run build` : réussis après corrections.
- Chrome headless sur `npm run preview`, rejoué après corrections : migration avec `epilog.backup`, création, modification, suppression, aller-retour « Créer un exercice », retour navigateur, lecture seule, aucune exception ni erreur console.
- Les corrections « supprimé ailleurs » (séance, exercice) et l'effacement du brouillon n'ont pas de scénario dédié.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone : listes déroulantes, clavier décimal, bouton retour Android dans les formulaires et la confirmation.
- Si l'app est rechargée pendant la création d'un exercice depuis une séance, le brouillon est perdu et l'exercice n'est pas ajouté.
- Quitter un formulaire par un onglet puis faire retour le rouvre.
- Une séance peut être enregistrée sans exercice, et un exercice de séance sans série.
- Une version 1.2 de l'app lirait les données version 2 comme « plus récentes » (lecture seule).
- `sprint-status.yaml` n'a pas été modifié par ce run.
