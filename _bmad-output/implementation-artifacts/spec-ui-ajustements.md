---
title: 'Ajustements d’interface : icônes, couleurs, séries sur une ligne, ordre dans la séance'
type: 'feature'
created: '2026-12-13'
status: 'done'
route: 'one-shot'
---

# Ajustements d’interface : icônes, couleurs, séries sur une ligne, ordre dans la séance

## Intent

**Problem:** Les écrans prenaient beaucoup de place avec des boutons en texte, une série occupait plusieurs lignes, et l’ordre des exercices ne se changeait pas pendant la création d’une séance.

**Approach:** Boutons à icône (crayon, poubelle rouge, croix rouge pour une série, flèches), type de série en carré d’une lettre (N, W, D, A, E) ouvrant la liste complète, une série par ligne, texte vert des ajouts, couleurs de ressenti (aussi au compte-rendu), libellés sous les champs de tempo, « Détails » et « Prochaine fois » centrés, fond du minuteur clignotant en vert, « Estimé » renommé « Prochaine fois », et flèches d’ordre dans l’éditeur de séance. Aucun changement du document `AppData`.

## Suggested Review Order

**Déroulement d’un entraînement**

- Nom de l’exercice : retrait à gauche, flèches à droite
  [`workout.tsx:167`](../../app/src/screens/workout.tsx#L167)

- Une série par ligne ; cases vides pour le côté droit
  [`workout.tsx:208`](../../app/src/screens/workout.tsx#L208)

- Colonnes à largeur fixe, les valeurs prennent le reste
  [`style.css:268`](../../app/src/style.css#L268)

**Création d’une séance**

- Échange de deux exercices voisins dans le brouillon
  [`template-editor.tsx:89`](../../app/src/screens/template-editor.tsx#L89)

**Composants partagés**

- Liste native transparente posée sur la lettre
  [`set-type-field.tsx:11`](../../app/src/components/set-type-field.tsx#L11)

- Bouton à icône, rouge pour la suppression
  [`icon-button.tsx:19`](../../app/src/components/icon-button.tsx#L19)

- Titre « Tempo » et quatre champs égaux
  [`timing-fields.tsx:33`](../../app/src/components/timing-fields.tsx#L33)

**Périphérie**

- Modifier et supprimer sur la ligne du nom
  [`templates.tsx:36`](../../app/src/screens/templates.tsx#L36)

- Fond clignotant à la fin de la pause
  [`style.css:222`](../../app/src/style.css#L222)

- Lettres des types de série
  [`exercise.ts:57`](../../app/src/domain/exercise.ts#L57)
