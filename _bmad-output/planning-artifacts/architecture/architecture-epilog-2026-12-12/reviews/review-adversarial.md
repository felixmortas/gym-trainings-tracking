# Revue adversariale : ARCHITECTURE-SPINE.md (epilog)

Date : 2026-12-12. Sources : le spine, `docs/muscu-app-initial-specs.md`, `README.md`.

## Verdict

**Solide, à corriger sur quelques points avant de découper les stories.** Le format (AD-3), la copie dans l'entraînement (AD-4), le prévisionnel (AD-5) et le tonnage (AD-6) laissent très peu de jeu. Les failles sont dans les **chemins d'écriture** : deux stories conformes à la lettre peuvent encore écraser des données. Chaque correction tient en une ou deux lignes, sans nouvelle fonction ni cérémonie.

## Constats principaux

### 1. Démarrer une séance alors qu'un entraînement est en cours (critique, perte de données)

AD-7 dit « un seul entraînement en cours », mais pas ce que fait le démarrage quand `current != null`.

- **Story A (onglet Séances)** : « Démarrer » appelle `store.startWorkout(templateId)`, qui remplace `current`. Il n'y a toujours qu'un entraînement en cours : AD-7 est respecté.
- **Story B (déroulement)** : suppose que `current` ne disparaît que par Terminer ou Abandonner (avec confirmation).

Résultat : un retour Android vers Séances, puis un appui sur « Démarrer », efface l'entraînement en cours sans confirmation. « À la réouverture, l'app y revient » ne couvre pas la navigation pendant l'utilisation.

**Correction (AD-7)** : « `startWorkout` ne fait rien si `current != null` ; l'écran renvoie vers l'entraînement en cours. »

### 2. Modifier un entraînement terminé : chemin d'écriture non défini (élevé)

AD-1 impose des « fonctions de modification nommées » sans dire sur quoi elles portent. La table des capacités place « Compte-rendu, modification » dans `screens/` et `domain/`, sans `store/`.

- **Story A (déroulement)** : écrit `toggleDone(itemId, setId, side)`, `addSet(itemId)`, etc., qui n'agissent que sur `current`.
- **Story B (modification)** : au choix, (a) copie l'entraînement dans un brouillon puis appelle `saveWorkout(workout)` à la validation, (b) duplique les fonctions pour `workouts`, ou (c) replace l'entraînement dans `current` pour réutiliser l'écran, ce qui écrase l'entraînement en cours.

Les trois respectent les AD. Le brouillon (a) contredit la sauvegarde continue et peut écraser une version rechargée après un événement `storage`. La variante (c) perd des données. « Modifier un entraînement terminé ne touche jamais à `rest` » peut aussi se lire « le `rest` de `current` » ou « le champ de l'entraînement modifié ».

**Correction (AD-7)** : « Les fonctions de modification d'un entraînement prennent son `workoutId` et agissent sur `current` ou `workouts` ; la modification est enregistrée en direct, sans brouillon ni retour dans `current`, et seul `current` reçoit un `rest`. » Ajouter `store/` à la ligne de la table.

### 3. « Valide », « illisible » et mode erreur ne sont pas définis (élevé, perte de données)

AD-2 n'est pas vérifiable en l'état.

- **Story A (chargement)** : « illisible » signifie que `JSON.parse` échoue. Un JSON correct en bonne version mais de mauvaise forme est accepté, puis complété par défaut (`workouts ?? []`) et réenregistré.
- **Story B (import)** : « valide » signifie que `schemaVersion` est connue. Un fichier `{"schemaVersion":1}` remplace tout l'historique après confirmation.
- **Mode erreur** : « l'app n'écrit rien », mais l'import « remplace tout ». Une story bloque l'import (app inutilisable, et vider les données du site détruit tout), l'autre l'autorise et écrase le contenu illisible.
- **Rechargement `storage`** : avec la mise à jour automatique, un ancien onglet peut recevoir un document d'une version plus récente. Rien ne dit que les mêmes contrôles s'appliquent ; s'il garde l'ancien document en mémoire, sa prochaine écriture écrase le nouveau.

**Correction (AD-2)** : « Une seule fonction `parseDocument` (JSON, version, migration, forme des champs) sert au chargement, au rechargement `storage` et à l'import ; en échec, le store passe en lecture seule, et seul un import confirmé, après proposition d'export brut, peut écrire. »

### 4. Une migration fausse écrase la seule copie (élevé, perte d'historique)

AD-1 impose une seule clé et AD-2 applique la migration au chargement. Une migration qui ne lève pas d'erreur mais transforme mal les données est enregistrée à la première modification, parfois le premier appui. La mise à jour est automatique (`vite-plugin-pwa`) : l'utilisateur ne choisit pas le moment et n'a pas forcément d'export récent.

- **Story A** : migre en mémoire, écrit à la prochaine modification.
- **Story B** : migre et réécrit immédiatement.

Les deux sont conformes, aucune ne garde l'original.

**Correction (AD-2, exception à AD-1)** : « Avant d'écrire un document migré, le store copie le texte brut d'origine sous `epilog.backup` (une seule copie, remplacée à la migration suivante) ; si la copie échoue, rien n'est écrit. »

### 5. La « lecture seule » du signal n'est pas garantie (moyen)

Un signal en lecture seule empêche de réassigner `.value`, pas de muter l'objet.

- **Story A (Activités)** : `data.value.workouts.sort(...)` pour afficher du plus récent au plus ancien. Le document est modifié en place, puis enregistré à la prochaine écriture.
- **Story B (store ou stats)** : suppose que l'ordre ou le contenu ne change que par le store. Autre variante : une fonction du store mute en place sans réassigner `.value`, et l'écran d'une autre story ne se rafraîchit pas.

**Correction (AD-1)** : « Le signal expose `DeepReadonly<AppData>` ; le store remplace le document par un nouvel objet à chaque modification. » Le compilateur fait alors respecter la règle.

## Constats secondaires

| # | Divergence | Correction en une ligne |
| --- | --- | --- |
| 6 | Échec d'écriture : une story garde la modification en mémoire, une autre l'annule. L'export « tel quel » peut lire la mémoire ou `localStorage` et donner deux contenus différents. | « La mémoire garde la modification, l'erreur reste affichée, l'export sérialise la mémoire. » |
| 7 | Une séance abandonnée après le seul échauffement a « un côté réalisé » : elle devient la source (AD-5) et les séries normales n'ont plus de prévisionnel. Aucune donnée n'est effacée, mais les valeurs disparaissent de l'écran. | À confirmer ; sinon « au moins un côté réalisé hors échauffement ». |
| 8 | De même, AD-6 ne dit pas clairement si un exercice avec seulement l'échauffement coché compte comme « exercice réalisé ». La lettre dit oui. | L'écrire explicitement. |
| 9 | `Workout.location: string` est obligatoire, alors que la convention dit « champ vide = propriété absente » : `""`, lieu par défaut ou dernier lieu selon la story. | « Lieu non choisi = `""`. » (ou le défaut voulu) |
| 10 | Le wake lock est relâché à 0 (AD-7). Si le délai de veille du téléphone est déjà écoulé, l'écran peut s'éteindre aussitôt et le clignotement vert n'est pas vu (vérification manuelle 2). | « Wake lock tenu aussi pendant le clignotement », ou tester sur le téléphone avant de décider. |
| 11 | AD-8 fixe le port, pas le nom d'hôte. `localhost:4173` et `127.0.0.1:4173` (cité dans le README pour le Mac) sont deux origines, donc deux stockages. | « L'adresse installée est `http://localhost:4173`. » |

## Applicabilité des règles

| AD | Vérifiable ? | Remarque |
| --- | --- | --- |
| AD-1 | Partiellement | L'accès à `localStorage` se vérifie par recherche. « Lecture seule » non (constat 5). |
| AD-2 | Partiellement | « Valide » et « illisible » sans définition (constat 3). Les autres points se testent. |
| AD-3 | Oui | Par le compilateur. La forme à l'exécution dépend du constat 3. |
| AD-4 | Oui | Testable sur le store. |
| AD-5 | Oui | Règle précise, testable. Voir le constat 7 sur l'effet produit. |
| AD-6 | Oui | Sauf « exercice réalisé » avec échauffement seul (constat 8). |
| AD-7 | Partiellement | Démarrage et modification après coup non couverts (constats 1 et 2). |
| AD-8 | Partiellement | « Aucune requête réseau » est trop strict à la lettre : la mise à jour du service worker en fait une. Dire « aucune requête applicative ni vers un tiers ». |
| AD-9 | Oui | Ajouter aux tests du store les cas des constats 1 et 3, rien de plus. |
