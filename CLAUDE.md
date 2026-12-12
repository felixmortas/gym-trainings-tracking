# Muscu (epilog) — contexte projet

Application personnelle de musculation, en PWA : Preact + Vite + TypeScript. Minimaliste : uniquement les fonctions demandées. Interface en français. Développement sur macOS 13.7 ; utilisation sur Android 17.

## Documents de référence
- Spec fonctionnelle : `docs/muscu-app-initial-specs.md`
- Architecture (invariants AD-1 à AD-9) : `_bmad-output/planning-artifacts/architecture/architecture-epilog-2026-12-12/ARCHITECTURE-SPINE.md`. Lire uniquement la section utile à la story.
- Epics et stories : `_bmad-output/planning-artifacts/epics.md`
- Statut des stories : `_bmad-output/implementation-artifacts/sprint-status.yaml`
- Installation sur téléphone : `README.md`

## Règles
- Tests minimaux : Vitest sur `store/` (règles de modification des données, import, migrations) et sur `domain/` (calculs). Aucun test d'écran.
- Toutes les données sont dans un seul document `AppData`, stocké dans `localStorage` sous la clé `epilog`. Seul `store/` accède à `localStorage`.
- Pas d'hébergement en ligne, pas d'APK : la PWA est servie depuis le Mac puis installée depuis Chrome.
- Ne pas modifier les documents de cadrage pour faire passer une story.

## Git
- Travail directement sur `main`, sans branche.
- Message de commit : `feat(<id-story>): <titre>`.
