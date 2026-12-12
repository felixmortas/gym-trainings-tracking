---
title: 'Story 1.2 : enregistrer mon poids et sauvegarder mes données'
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: '314452272912edadb9f55fce0c3555be54841b0c'
review_loop_iteration: 0
followup_review_recommended: false
context: []
warnings: ['oversized']
deferred: []
---

<intent-contract>

## Intent

**Problem:** L'application n'enregistre rien : l'utilisateur ne peut ni saisir son poids ni mettre ses données à l'abri.

**Approach:** Établir le store du document unique (`parseDocument`, migrations, écriture, lecture seule, rechargement), puis l'onglet Profil : poids, export et import JSON avec confirmation.

## Boundaries & Constraints

**Always:**
- AD-1, AD-2, AD-3 : un document `AppData` sous la clé `localStorage` `epilog`, accessible au seul `store/`, exposé en `DeepReadonly` (signal) avec des modifications nommées qui enregistrent avant de rendre la main. Il ne contient que `schemaVersion` et `profile.bodyweightKg` (`number | null`).
- Une seule fonction `parseDocument` pour le chargement, l'import et le rechargement. Avant d'écrire un document migré, son texte d'origine est copié sous `epilog.backup` ; si la copie échoue, rien n'est écrit.
- `navigator.storage.persist()` demandé au démarrage.
- Interface en français, code en anglais, CSS simple. `domain/` n'importe rien et ne lit ni l'horloge ni le navigateur.
- Tests Vitest sur `store/` et `domain/` seulement ; retirer `--passWithNoTests`.

**Block If:** la story exige de modifier un document de cadrage ou une version de la stack.

**Never:** exercices, séances, entraînements (story 1.3 et suivantes) ; nouvelle dépendance ; test d'écran ; requête réseau ; changement de la procédure d'installation.

## I/O & Edge-Case Matrix

| Scenario | Input / State | Expected Output / Behavior | Error Handling |
|----------|--------------|---------------------------|----------------|
| Saisie du poids | `72,5` ou `72.5` | `72.5` enregistré | — |
| Champ vide | `""` | `null`, jamais 0 | — |
| Saisie invalide | `abc`, `-1`, `0` | valeur inchangée, caractère refusé | — |
| Premier lancement | clé absente | document vide, rien n'est écrit | — |
| Stockage illisible | JSON cassé, forme fausse, version plus récente | lecture seule, erreur, export du texte brut | aucune écriture |
| Écriture refusée | `setItem` lève | modification gardée en mémoire | erreur affichée jusqu'à une écriture réussie |
| Autre fenêtre | événement `storage` sur `epilog` | document rechargé par `parseDocument` | échec : lecture seule |
| Document ancien | version antérieure, migration fournie | migré en mémoire ; à l'écriture, `epilog.backup` puis `epilog` | copie refusée : rien n'est écrit |
| Import valide | confirmé / annulé | tout remplacé, lecture seule levée / rien ne change | — |
| Import invalide | fichier illisible, faux ou trop récent | rien ne change, pas de confirmation | message d'erreur |

</intent-contract>

## Code Map

- `app/src/app.tsx` -- coque : `<main>` + `nav.tabs` ; la bannière d'erreur du store va en tête de `<main>`, visible sur tous les onglets (l'app démarre sur Activités)
- `app/src/screens/profile.tsx` -- ne contient que le `<h1>`
- `app/src/style.css` -- thème sombre, fond `#111418`, panneau `#1b1f26`, accent `#ff7a1a`
- `app/src/{domain,store,components}/.gitkeep` -- dossiers vides
- `app/package.json` -- `test` = `vitest run --passWithNoTests` ; Vitest en environnement Node (pas de DOM installé)
- `app/tsconfig.json` -- strict, `verbatimModuleSyntax`, `noUnusedLocals` ; les tests sous `src/` sont vérifiés par `npm run build`
- `ARCHITECTURE-SPINE.md` AD-1, AD-2, AD-3, AD-9 -- lecture seule

## Tasks & Acceptance

**Execution:**
- `app/src/domain/app-data.ts` -- type `AppData` de la story et document vide -- AD-3
- `app/src/domain/decimal.ts`, `decimal.test.ts` -- texte vers `number > 0`, `null` (vide) ou `undefined` (invalide), virgule ou point ; format avec virgule
- `app/src/store/parse-document.ts` -- liste de migrations (vide), version courante = 1 + leur nombre ; `parseDocument` distingue « illisible » et « plus récent », ne garde que les champs connus -- AD-2
- `app/src/store/create-store.ts` -- fabrique prenant le stockage et les migrations : signaux document, erreur, lecture seule ; `setBodyweight`, `replace` (import), `reload`, `exportText` -- testable sans navigateur
- `app/src/store/index.ts` -- instance sur `localStorage`, écoute de `storage`, `persist()`
- `app/src/store/store.test.ts` -- les lignes « store » de la matrice avec un faux stockage
- `app/src/components/confirm.tsx` -- confirmation unique (`<dialog>` modal), réutilisée par les suppressions à venir
- `app/src/components/download.ts` -- télécharge un texte en fichier `.json` daté
- `app/src/screens/profile.tsx` -- champ poids (`inputMode="decimal"`, enregistré à chaque frappe, désactivé en lecture seule), boutons Exporter et Importer, confirmation, message d'import invalide
- `app/src/app.tsx`, `app/src/style.css` -- bannière d'erreur avec « Exporter le contenu brut » en lecture seule ; styles des champs, boutons, dialogue
- `app/package.json` -- retirer `--passWithNoTests` ; supprimer les `.gitkeep` devenus inutiles

**Acceptance Criteria:**
- Given l'onglet Profil, when je saisis `72,5` puis ferme et rouvre l'app, then le champ affiche `72,5`.
- Given un contenu illisible ou plus récent sous `epilog`, when l'app s'ouvre, then l'erreur s'affiche, le champ est désactivé, l'export donne le contenu brut et la clé reste intacte.
- Given l'app ouverte dans deux fenêtres, when l'une enregistre un poids, then l'autre l'affiche sans rechargement de page.
- Given l'onglet Profil, when j'exporte, then je télécharge un fichier JSON avec `schemaVersion` et `profile`.
- Given un fichier choisi à l'import, when il est valide, then une confirmation précède tout remplacement ; when il est invalide, then un message s'affiche.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 3: (high 0, medium 0, low 3)
- defer: 0
- reject: 21: (high 0, medium 0, low 21)
- addressed_findings:
  - `[low]` `[patch]` Les migrations n'étaient testées qu'avec une identité : ajout d'un test avec deux migrations qui transforment, depuis les versions 1, 2 et 3.
  - `[low]` `[patch]` `schemaVersion` absent, nul ou non entier non testé : lignes ajoutées au test de lecture seule.
  - `[low]` `[patch]` Effacement du poids non testé au niveau du store : assertion ajoutée.

## Design Notes

- Saisie enregistrée à chaque frappe : fermer l'app sans quitter le champ ne perd rien. Le texte tapé reste affiché tant qu'il correspond à la valeur enregistrée ; sinon (import, autre fenêtre) la valeur du store reprend la main.
- Document migré : rien n'est écrit au chargement ; la copie précède la première écriture.
- Après un échec d'écriture, un rechargement venu d'une autre fenêtre remplace le document mais ne masque pas l'erreur.

## Verification

**Commands:**
- `cd app && npm test && npm run build` -- expected: succès
- Chrome headless (profil temporaire) sur `npm run preview` -- expected: saisie conservée après rechargement, deux onglets synchronisés, lecture seule sur contenu cassé, export et import fonctionnels, aucune exception

**Manual checks (if no CLI):**
- Sur le téléphone : saisie au clavier décimal, export vers les téléchargements, import depuis l'app installée.

## Auto Run Result

Status: done

**Résumé :** le store du document unique est en place (`parseDocument`, migrations, sauvegarde avant migration, lecture seule, rechargement entre fenêtres, `persist()`), avec l'onglet Profil : poids, export et import confirmé.

**Fichiers (sous `app/`) :**
- `src/domain/app-data.ts` : type `AppData` et document vide
- `src/domain/decimal.ts`, `decimal.test.ts` : saisie et affichage des nombres
- `src/store/parse-document.ts` : liste des migrations (vide) et `parseDocument`
- `src/store/create-store.ts`, `index.ts` : store, instance sur `localStorage`, écoute de `storage`
- `src/store/store.test.ts` : tests du store
- `src/components/confirm.tsx`, `download.ts` : confirmation et téléchargement JSON
- `src/screens/profile.tsx` : poids, export, import
- `src/app.tsx`, `src/style.css` : bannière d'erreur et styles
- `package.json` : retrait de `--passWithNoTests` ; `.gitkeep` supprimés

**Revue :** 3 corrections (tests seulement, low), 0 report, 21 rejets. Revue de suivi recommandée : non (high 0, medium 0, low 3 ; score 3).

**Vérification :**
- `npm test` (24 tests) et `npm run build` : réussis après corrections. Toutes les lignes de la matrice ont un test.
- Chrome headless sur `npm run preview`, par le sous-agent d'implémentation, avant les corrections de tests : saisie conservée après rechargement, deux onglets synchronisés, lecture seule sur contenu cassé, export et import, erreur d'écriture, aucune exception ni requête tierce.

**Risques résiduels :**
- Rien n'a été essayé sur le téléphone : clavier décimal, export vers les téléchargements, sélection du `.json` à l'import, bouton retour sur la confirmation.
- `navigator.storage.persisted()` vaut `false` en Chrome headless ; non vérifié sur l'app installée.
- Après un échec d'écriture, un enregistrement venu d'une autre fenêtre remplace la modification non sauvegardée (le message reste affiché).
- Un poids inférieur à 1 kg ne peut pas être tapé (`0` est refusé).
- Importer un fichier d'ancien format remplacerait `epilog.backup` par le texte de ce fichier ; impossible tant qu'il n'y a aucune migration (à revoir en story 1.3).
- `sprint-status.yaml` n'a pas été modifié par ce run.
