# Epilog (`fit.epilog.app`) : synthèse de rétro-ingénierie pour la réécriture locale

Sources : `hermes_out/app.decompiled.js` (hermes-dec, lignes citées ci-dessous), `decompiled/` (jadx), `AndroidManifest.xml`.
Légende : **[Observé]** lu dans le code/les chaînes, **[Déduit]** inférence, **[Inconnu]** non établi.

## 1. Ce qu'on supprime (hors périmètre de la réécriture)

| Élément | Preuve | Décision |
|---|---|---|
| Backend `https://api.epilog.fit` : `/auth/*`, `/user/auth/*`, `/user/profile*`, `/user/coach/*`, `/user/checkin/*`, `/user/referral/*`, `/user/premium-codes/redeem`, `/user/push-tokens` | [Observé] routes en lignes ~929k–2.02M | Supprimé. Tout devient local. |
| Abonnement : RevenueCat, Paddle, écran « TRIAL ENDED », `useTrialState`, `useRoutineCapReached` (limite de routines) | [Observé] locale EN l.143, notes `CLAUDE.md` | Supprimé. Aucune limite. |
| Analytics / crash : PostHog, Sentry, Firebase (AD_ID, messaging) | [Observé] manifest + libs | Supprimé. Aucune permission réseau nécessaire. |
| Coach / check-ins photo / parrainage / langue distante | [Observé] routes | Supprimé. |
| Apple Watch, HealthKit, widgets, icônes alternatives (`MainActivity<Name>`) | [Observé] jadx | Hors périmètre v1. |

Permissions Android à conserver : `VIBRATE`, `POST_NOTIFICATIONS`, `SCHEDULE_EXACT_ALARM` (minuteur de repos), `WAKE_LOCK`. Pas d'`INTERNET`.

## 2. Stockage

- [Observé] L'app utilise MMKV (`id: 'epilog-storage-v1'`, l.684303) comme cache, mais la source de vérité est le serveur.
- [Déduit] Pour la version locale : SQLite (expo-sqlite) comme source de vérité + export/import JSON (la route `/user/profile/export` montre que l'export existait côté serveur).

## 3. Modèle de données

### Série (set) : types **[Observé]** l.1585450–1585462
`normal (N)`, `warmup (W)`, `drop (D)`, `cluster (C)`, `amrap (A)`, `emom (E)`, `failure (F)`.
Les séries d'échauffement et non terminées sont exclues du « volume de travail » (`workingSets` : `isCompleted && type !== 'warmup'`, l.1154080).

### Modes de mesure d'un exercice **[Observé]** l.1374475–1374520
Colonnes saisies selon le mode (`colsFor`) :

| Mode | Colonnes |
|---|---|
| `reps-kg` | kg, reps |
| `bodyweight-reps` | reps |
| `weighted-bw` | kg ajouté, reps |
| `assisted-bw` | kg d'assistance, reps |
| `time` | durée (s) |
| `time-kg` | kg, durée |
| `distance-time` | distance (m), durée |
| `distance-kg` | distance, kg |
| `reps-unilateral` | reps par côté |
| `kcal-time` | calories, durée |

Champs de série vus : `kg`, `reps`, `repsMax` (cible en fourchette), `amrap`, `durationSec`, `distanceM`, `calories`, `type`, `isCompleted`, `rpe` (échelle d'effort `effectiveEffortScale`), `tempo`.

### Séance (session/workout) **[Observé]**
`date`, `duration` (ms), `pausedAccumSec` (temps en pause ; durée active = `max(0, duration - pausedAccumSec*1000)`, l.1261156), `exercises[]` avec `sets[]`, regroupements en **supersets** (`updateSupersetExercises`), notes. Statut « abandonnée » (`ABANDONED`).

### Routine / dossier **[Observé]**
Routines (`useCreateRoutine`, `useReorderRoutines`, `useBatchUpdateRoutines`) classées dans des dossiers et sous-dossiers (`useCreateFolder`, `updateSubFolder`, `moveWorkoutToFolder`, drag & drop `useTreeDnD`). Une série de routine est une **cible** : `{reps, repsMax}` ou `{type:'amrap'}` (`targetToRoutineSet`, l.1374374).

### Équipement **[Observé]** (locale EN)
barbell, dumbbells, machine, smithMachine, cable, resistanceBand, bodyweight, bench, rack, rings, trx, bike, treadmill, rower, sled, kettlebell, other.

### Muscles **[Observé]**
pectorals/chest, back, shoulders, biceps, triceps, quadriceps, hamstrings, glutes, calves, forearms, abs, adductors, obliques, lowerBack, core, fullBody, cardio. Groupes : chest, back, legs, shoulders, arms, core.

### Mesures corporelles **[Observé]**
Poids, % de graisse, tour de cou/hanches/etc., historique, unités (kg/lbs, cm).

### Réglages **[Observé]**
Unité de poids, thème, langue, minuteur de repos (son, volume, auto-démarrage), précision du minuteur (alarmes exactes), disques et barres personnalisés (`addPlate`, `addBar`), tempo (`addTempo`).

## 4. Calculs

- **Volume de séance** : `computeSessionVolume` (déléguée à un module partagé, corps non lu). [Déduit] Σ kg × reps sur séries de travail terminées.
- **Disques** : `calculatePlates(cible=60, barre=20, disques[])` : `(cible − barre) / 2` par côté, disques triés par poids décroissant, glouton (l.1034404). [Observé]
- **1RM estimé** (`e1RM`), **PR** (`isPR`), **streak** (`computeStreak`, l.1153235), **carte de chaleur musculaire** (`toMuscleHeat`, l.1406541) : existent, [Inconnu] formule exacte non lue. Choix de conception : Epley `kg × (1 + reps/30)`, PR = meilleur e1RM / meilleur poids / meilleur volume (les 3 types de PR sont affichés dans l'UI : `PR`, `ODHAD 1RM`, `MAX OBJ.`).

## 5. Catalogue d'exercices : **point bloquant**

[Observé] Le catalogue vient du serveur (`GET /exercises/`, hook `useExercisesCatalog`, l.1232679). Il n'est **pas** dans l'APK : `Bench Press` n'apparaît que dans des textes d'exemple.
[Décision requise] Il faudra créer le catalogue : liste maison (~150 exercices avec muscle, équipement, mode de mesure), éditable dans l'app (création d'exercices perso).

## 6. UI

- Polices : Barlow Condensed, DM Sans, DM Mono (dans `decompiled/resources/assets/fonts`).
- Écrans [Observé via noms de hooks/locale] : accueil/routines + dossiers, séance en cours (minuteur de repos, mini-lecteur « minimiser »), historique, détail d'exercice (instructions, tempo, historique, performance par routine), stats (aperçu, muscles, exercices, 1RM), mesures, réglages.
- Locales FR/EN/DE/ES/CS déjà traduites dans le bundle (FR : l.542555–545698). Réutilisables comme base de libellés pour un usage strictement personnel.

## 7. Questions ouvertes

1. Formules exactes e1RM/PR/streak/heatmap (code dans modules partagés, non lu).
2. Logique du minuteur de repos (auto-démarrage, durée par exercice) : décompilation illisible, à redéfinir.
3. Format exact des programmes (`EpilogProgramsSheet`) : non examiné.
