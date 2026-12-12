---
title: "Story 1.1 : installer l'app sur le téléphone"
type: 'feature'
created: '2026-12-12'
status: 'done'
baseline_revision: 'db3066c84e17ab484b6446333f0b41b2962e8481'
review_loop_iteration: 0
followup_review_recommended: true
context: []
warnings: []
deferred: []
---

<intent-contract>

## Intent

**Problem:** Il n'existe pas encore d'application : `app/` est absent et le `README.md` décrit le prototype supprimé (Node 18, `calc.test.ts`, `127.0.0.1`).

**Approach:** Initialiser `app/` avec la stack et la structure de l'architecture : une PWA hors ligne nommée « Muscu », trois onglets vides (Activités, Séances, Profil) derrière un routeur maison par `#`, et mettre le `README.md` à jour.

## Boundaries & Constraints

**Always:** `preview` sur le port 4173 avec `strictPort` ; l'app s'ouvre et s'installe sur `http://localhost:4173`. Toutes les ressources sont locales et précachées par le service worker (vite-plugin-pwa, mise à jour automatique), aucune requête tierce. Interface en français, code et identifiants en anglais. CSS simple. Versions de la stack : Preact 11.3, @preact/signals 2.12, TypeScript 7.0, Vite 8.4, @preact/preset-vite 2.10, vite-plugin-pwa 2.0, Vitest 5.1 ; Node ^22.12, ^24 ou >= 26.

**Block If:** la stack imposée ne peut pas s'installer ou construire ensemble sans changer une version majeure ou mineure.

**Never:** store, `AppData`, `localStorage`, profil, exercices, séances (stories 1.2 et 1.3) ; bibliothèque de routage ou de composants ; test d'écran ; hébergement, APK ; contenu d'écran au-delà du titre.

</intent-contract>

## Code Map

- `app/` -- n'existe pas, tout est à créer
- `README.md` -- procédure d'installation à conserver ; prérequis, commande de test et adresse périmés
- `git show '4f86a7a^:app-v0/public/icon-192.png'` (et `icon-512.png`) -- icônes du prototype, réutilisables, zone sûre « maskable » respectée
- `git show '4f86a7a^:app-v0/public/manifest.webmanifest'` -- couleurs `#111418`, accent `#ff7a1a` ; le prototype servait `preview` avec `--host 127.0.0.1` et un `sw.js` à la racine de la même origine (le nouveau doit garder le nom `sw.js` pour le remplacer)
- `_bmad-output/planning-artifacts/architecture/architecture-epilog-2026-12-12/ARCHITECTURE-SPINE.md` -- AD-1, AD-8, AD-9, Stack, Structural Seed (lecture seule)

## Tasks & Acceptance

**Execution:**
- `app/package.json`, `app/package-lock.json`, `app/.gitignore` -- scripts `dev`, `build` (`tsc --noEmit && vite build`), `preview`, `test` (`vitest run --passWithNoTests`), dépendances de la stack, `engines` -- socle
- `app/tsconfig.json`, `app/vite.config.ts` -- TS strict avec JSX Preact ; presets Preact et PWA (manifest « Muscu », `standalone`, `lang` fr, icônes 192 et 512) ; `preview` 4173 `strictPort`, écoute sur `127.0.0.1` (IPv4 pour `adb reverse`) -- AD-8
- `app/public/icon-192.png`, `app/public/icon-512.png` -- restaurer depuis git -- installabilité
- `app/index.html`, `app/src/main.tsx`, `app/src/app.tsx`, `app/src/style.css` -- point d'entrée, barre d'onglets en bas avec l'onglet courant marqué -- coque de l'app
- `app/src/router.ts` -- signal de la route courante lu depuis `location.hash` (`hashchange`) ; vide ou inconnu = Activités -- retour Android
- `app/src/screens/activities.tsx`, `templates.tsx`, `profile.tsx` -- un titre par écran -- structure
- `app/src/domain/.gitkeep`, `app/src/store/.gitkeep`, `app/src/components/.gitkeep` -- dossiers de l'architecture
- `README.md` -- version de Node, `npm test`, `localhost` (jamais `127.0.0.1`), mise à jour de l'app installée -- exigence de la story

**Acceptance Criteria:**
- Given le build lancé avec `npm run preview` (port 4173 strict) et `adb reverse` actif, when j'ouvre `http://localhost:4173` dans Chrome, then je peux installer l'app sous le nom « Muscu ».
- Given l'app installée, when je coupe `adb reverse` et passe en mode avion, then elle s'ouvre et fonctionne, sans aucune requête tierce.
- Given l'app ouverte, when je change d'onglet (Activités, Séances, Profil) puis fais « retour » sur Android, then je reviens à l'onglet précédent.
- Given un clone du dépôt, when je lance `npm ci`, `npm test` et `npm run build` dans `app/`, then les trois réussissent.
- Given le `README.md`, when je suis sa procédure, then les prérequis, commandes et adresses correspondent à `app/`.

## Spec Change Log

## Review Triage Log

### 2026-12-12 — Review pass
- intent_gap: 0
- bad_spec: 0
- patch: 7: (high 0, medium 1, low 6)
- defer: 0
- reject: 11: (high 0, medium 0, low 11)
- addressed_findings:
  - `[medium]` `[patch]` `viewport-fit=cover` sans marges hautes ni latérales : retiré, ainsi que les `env(safe-area-inset-*)` devenus inutiles.
  - `[low]` `[patch]` Mise à jour : une app restée en arrière-plan ne recharge rien ; le README demande de la fermer d'abord.
  - `[low]` `[patch]` Dépannage « nouvelle version » : `npm run build` rétabli et renvoi aux étapes de mise à jour.
  - `[low]` `[patch]` Première installation : attendre avant de débrancher et vérifier l'ouverture hors ligne.
  - `[low]` `[patch]` `strictPort` avec un autre serveur sur une adresse wildcard : Vite avertit seulement ; README corrigé.
  - `[low]` `[patch]` `.DS_Store` ajouté à `app/.gitignore`.
  - `[low]` `[patch]` README : « plein écran » remplacé par « sans la barre d'adresse » (`standalone`).

## Design Notes

Les onglets sont des liens `<a href="#/...">` : chaque changement ajoute une entrée d'historique, le retour Android la dépile sans code, et retoucher l'onglet courant n'ajoute rien. Pas de rechargement forcé à la mise à jour (enregistrement injecté par le plugin) : la nouvelle version s'affiche à l'ouverture suivante, sans interrompre une saisie.

## Verification

**Commands:**
- `cd app && npm ci && npm test && npm run build` -- expected: succès, `dist/sw.js` et `dist/manifest.webmanifest` générés
- Chrome headless (profil temporaire, CDP) sur `http://localhost:4173` -- expected: aucune erreur d'installabilité, nom « Muscu », rechargement serveur arrêté réussi, toutes les requêtes sur la même origine, `history.back()` revient à l'onglet précédent

**Manual checks (if no CLI):**
- Sur le téléphone (procédure du `README.md`) : installation, ouverture en mode avion avec `adb reverse` coupé, bouton retour entre onglets

## Auto Run Result

Status: done

**Résumé :** `app/` est initialisé (PWA « Muscu », hors ligne, trois onglets avec routeur par `#`) et le `README.md` est à jour. Les critères d'acceptation sont vérifiés sur le Mac dans Chrome headless, pas sur le téléphone.

**Fichiers :**
- `app/package.json`, `app/package-lock.json`, `app/.gitignore` : scripts et dépendances de la stack
- `app/tsconfig.json`, `app/vite.config.ts` : TypeScript strict, PWA, `preview` sur le port 4173 strict
- `app/index.html`, `app/src/main.tsx`, `app/src/app.tsx`, `app/src/style.css` : coque et barre d'onglets
- `app/src/router.ts` : routeur par `#`
- `app/src/screens/*.tsx` : un titre par écran
- `app/src/{domain,store,components}/.gitkeep` : structure de l'architecture
- `app/public/icon-192.png`, `app/public/icon-512.png` : icônes reprises du prototype
- `README.md` : prérequis, commandes, installation, mise à jour, dépannage

**Revue :** 7 corrections (1 medium, 6 low), 0 report, 11 rejets. Revue de suivi recommandée : oui (score 3×1 + 6 = 9).

**Vérification :**
- `npm ci`, `npm test`, `npm run build` : réussis (Node 22.19.0). `npm test` passe sans aucun fichier de test (`--passWithNoTests`) : `domain/` et `store/` sont vides.
- Après corrections, `npm test`, `npm run build` et Chrome headless sur `http://localhost:4173` : manifest « Muscu » sans erreur d'installabilité, retour arrière d'onglet en onglet, rechargement serveur arrêté, aucune requête tierce, aucune exception.

**Risques résiduels :**
- Aucun téléphone branché : installation, mode avion, bouton retour Android et procédure de mise à jour restent à vérifier à la main.
- `npm audit` signale 9 vulnérabilités modérées dans l'outillage de build ; aucune dans les dépendances d'exécution.
- Retirer `--passWithNoTests` quand le premier test arrive (story 1.2).
- `sprint-status.yaml` n'a pas été modifié par ce run.
