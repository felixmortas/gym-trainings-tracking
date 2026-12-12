# Epic 3 Context: Suivre son historique

<!-- Generated from planning artifacts. Regenerate with compile-epic-context if planning docs change. -->

## Goal

L'utilisateur voit dans l'onglet Activités ses statistiques de la semaine et du mois et la liste de ses entraînements passés, et peut en corriger ou en supprimer un. Cela lui permet de suivre sa régularité, sans jamais abîmer le reste de l'historique ni les séances enregistrées.

## Stories

- Story 3.1: Suivre mon historique

## Requirements & Constraints

- Ultra simple et minimaliste : uniquement les fonctions demandées. Interface en français, code et identifiants en anglais. PWA hors ligne sur Android 17, installée depuis le Mac (`localhost:4173`), aucune requête.
- **Résumé** : nombre d'entraînements de la semaine (à partir du lundi) et du mois, et nombre de semaines consécutives avec au moins un entraînement. Une semaine en cours encore vide ne casse pas la série.
- **Liste des entraînements** : chaque ligne affiche date, nom, durée, séries effectives et masse totale, et ouvre le compte-rendu de cet entraînement.
- **Modifier un entraînement terminé** (depuis le compte-rendu) : exercices, séries, valeurs, ressenti, tempo et repos sont corrigeables ; le lieu, la date et la durée ne le sont pas. Les totaux sont recalculés. La séance enregistrée et le minuteur ne sont pas touchés.
- **Supprimer un entraînement** (depuis le compte-rendu) : après confirmation ; il disparaît de la liste et des statistiques.
- L'historique n'est jamais perdu ni réécrit par effet de bord (autre modification, mise à jour, import invalide, échec d'écriture).

## Technical Decisions

- **Couches** : `domain/` pur (calculs ; l'instant courant est un paramètre, ni horloge ni navigateur), `store/` seul à accéder à `localStorage` et à modifier le document par des fonctions nommées, `screens/` et `components/` sans règle de données.
- **Rien de calculé n'est stocké** : statistiques, tonnage, compteurs et prévisionnel sont dérivés des `workouts`. Si le format devait changer : `schemaVersion` + 1 et une migration.
- **Modification en direct** : les fonctions de modification d'un entraînement prennent son `workoutId` et agissent sur `current` ou `workouts` ; ni brouillon, ni retour dans `current`. Modifier un entraînement terminé ne touche jamais à `rest`, et un entraînement en cours reste intact.
- **Autonomie** : un entraînement porte ses copies (nom, exercices, poids du corps) et s'affiche et se calcule sans lire `exercises`, `templates` ni `profile`.
- **Calendrier** : heure locale, semaine du lundi, un entraînement est daté par `startedAt` (ms epoch).
- **Tonnage et comptage** : réutiliser l'unique implémentation de `domain/`. Seuls les côtés réalisés comptent pour la masse et les séries effectives ; l'échauffement est exclu ; une série unilatérale compte pour 1.
- **Prévisionnel** : sa source est le dernier entraînement antérieur (par `startedAt`) à celui affiché ; corriger ou supprimer un entraînement change donc naturellement les prévisionnels suivants.
- **Conventions** : virgule et point acceptés à la saisie, champ vide = propriété absente (jamais 0) ; routeur maison par `#` (bouton retour d'Android fonctionnel) ; suppression via le composant de confirmation unique ; libellés des valeurs codées définis à un seul endroit.
- **Tests** : minimaux, Vitest sur `domain/` (statistiques) et `store/` (modification et suppression), aucun test d'écran.

## UX & Interaction Patterns

Pas de document UX : mise en page libre, simple et lisible sur téléphone, corrigée après essai.

## Cross-Story Dependencies

- S'appuie sur l'epic 2 : modèle `Workout`, compte-rendu, calculs de tonnage et de comptage, et fonctions de modification d'un entraînement par `workoutId`, à réutiliser plutôt qu'à dupliquer.
- S'appuie sur l'epic 1 : store, persistance et mode lecture seule, composant de confirmation, onglet Activités dans la navigation.
