# Rapport d'orchestration — epilog

## Toutes les stories sont terminées

- 8 stories sur 8 à `done` ; les 3 epics sont clos (rétrospectives facultatives non faites).
- Dernière vérification : `npm test` (138 tests, 6 fichiers) et `npm run build` passent dans `app/`.
- Rien n'a été essayé sur le téléphone : les points à vérifier sont listés par story ci-dessous.
- Avant de mettre à jour une version déjà installée : exporter les données depuis Profil (le format passe en version 4).
- Commits sur `main`, non poussés.

## Décisions générales

### Transmission du texte des stories aux sous-agents
- **Difficulté :** la consigne demande de mettre le texte complet de la story dans le prompt sans que l'orchestrateur le lise. Copier le texte dans le prompt oblige à le lire.
- **Décision :** le prompt désigne la story par son fichier et sa plage de lignes exacte dans `epics.md` ; le sous-agent lit le texte complet lui-même.

## Journal par story

### 1-1-installer-l-app-sur-le-téléphone
- Statut : `done`. `npm test` et `npm run build` passent (commit du sous-agent `b745cf9`).
- Difficulté : `npm test` passe sans aucun test (`--passWithNoTests`), `domain/` et `store/` étant vides. Décision : accepter, et retirer l'option avec les premiers tests (story 1.2).
- Difficulté : aucun téléphone branché. Installation, ouverture hors ligne, bouton retour Android et mise à jour selon le `README.md` restent à vérifier à la main.
- Difficulté : le message du commit `b745cf9` ne suit pas le format `feat(<id-story>): <titre>` de CLAUDE.md. Décision : ne pas réécrire l'historique ; le commit de clôture suit le format.
- À savoir : `npm audit` signale 9 vulnérabilités modérées dans l'outillage de build.

### 1-2-enregistrer-mon-poids-et-sauvegarder-mes-données
- Statut : `done`. `npm test` (24 tests) et `npm run build` passent (commit `1e7da96`). `--passWithNoTests` a été retiré.
- Difficulté : le sous-agent a rendu un point d'étape avant d'avoir fini (son implémentation tournait encore). Décision : attendre, sans rien relancer ; il a ensuite terminé la story.
- À vérifier sur le téléphone : clavier décimal, export vers les téléchargements, choix du fichier à l'import, bouton retour sur la confirmation, stockage persistant (non accordé en Chrome headless).
- Limites connues : après un échec d'écriture, un enregistrement d'une autre fenêtre remplace la modification non sauvegardée ; à partir de la première migration (story 1.3), importer un fichier d'ancien format remplacera `epilog.backup` par le texte de ce fichier.

### 1-3-gérer-mes-exercices-et-mes-séances
- Statut : `done`. `npm test` (47 tests) et `npm run build` passent (commit `cc74d7a`).
- Difficulté : la story ne dit pas si une séance sans exercice, ou un exercice sans série, peut être enregistré. Décision : accepter (comportement livré), à bloquer plus tard si voulu.
- Limites connues : un rechargement pendant la création d'un exercice depuis une séance perd la saisie ; quitter un formulaire par un onglet puis faire retour le rouvre ; une app 1.2 ouvrirait les données en version 2 en lecture seule.
- À vérifier sur le téléphone : listes déroulantes, clavier décimal, bouton retour dans les formulaires et la confirmation.

### 2-1-démarrer-et-noter-un-entraînement
- Statut : `done`. `npm test` (90 tests) et `npm run build` passent (commit `0fd9279`).
- Écart par rapport à la story : bouton « Reprendre l'entraînement » ajouté, pour qu'un entraînement dont la séance a été supprimée reste accessible. Décision : le garder.
- Choix non tranchés par la story, acceptés tels quels : « Terminer » agit en un toucher ; un entraînement sans série cochée compte comme une réalisation ; une valeur laissée sur « 12, » n'est pas enregistrée.
- À vérifier sur le téléphone : reprise après fermeture, mode avion, signe moins sur le clavier décimal (charge assistée), largeur des lignes de série, bouton retour.
- Avant de mettre à jour l'app sur le téléphone : faire un export JSON (données migrées en version 3).

### 2-2-adapter-un-entraînement-en-cours
- Statut : `done`. `npm test` (97 tests) et `npm run build` passent (commit `32dc50b`).
- Choix : les séries ne se déplacent pas (seuls les exercices, comme le demandent les critères et la spec).
- Comportements acceptés tels quels : retrait en un toucher sans annulation ; un entraînement sans exercice peut être terminé ; un tempo ou repos vidé reprend la valeur d'ouverture de la page ; l'écran ne suit pas un exercice déplacé.
- Écarts du sous-agent par rapport à `bmad-build-auto` : relecteurs en arrière-plan, diff transmis par chemin, corrections appliquées directement. Sans effet sur le résultat vérifié.
- À vérifier sur le téléphone : largeur des rangées, listes déroulantes, clavier décimal, bouton retour et défilement après « Créer un exercice ».

### 2-3-prévisionnel-et-minuteur
- Statut : `done`. `npm test` (113 tests) et `npm run build` passent (commit `8361642`).
- Comportements à trancher plus tard, acceptés tels quels : un estimé saisi sur un côté jamais coché n'est pas repris ; une série cochée sans valeur sert quand même de source (prévisionnel vide) ; quitter la page d'entraînement relâche le verrou d'écran ; un repos de 0 s affiche aussitôt « 00:00 ».
- Avant de mettre à jour l'app sur le téléphone : faire un export JSON (données en version 4).
- À vérifier sur le téléphone : minuteur après verrouillage, écran allumé, lisibilité du grisé et du clignotement, mode avion.

### Quota avant la story 2-4
- À 17:12, 86 % de la session utilisés, pour 11 à 14 % par story. Décision : attendre la réinitialisation et reprendre à 17:21.

### 2-4-lire-le-compte-rendu
- Statut : `done`, après reprise à 17:21. `npm test` (129 tests) et `npm run build` passent (commit `003f460`).
- Choix d'interprétation acceptés : un échauffement coché figure dans le détail mais pas dans les totaux ; un exercice présent deux fois compte deux fois.
- Limites : compte-rendu inaccessible une fois quitté et « Terminer » non annulable avant l'epic 3 ; sans poids au profil, les exercices au poids du corps ne comptent que la charge ajoutée, sans le signaler.
- À vérifier sur le téléphone : lisibilité, bouton retour.

### 3-1-suivre-mon-historique
- Statut : `done`. `npm test` (138 tests) et `npm run build` passent (commit `9f1f157`).
- Comportements acceptés tels quels : en correction, un retrait se fait en un toucher sans annulation ; une valeur sur une série non cochée « Fait » ne figure ni au compte-rendu ni dans les totaux ; un entraînement sans série réalisée compte dans les statistiques.
- Revue de suivi recommandée par la skill (non faite, comme pour plusieurs stories précédentes).
- À vérifier sur le téléphone : onglet Activités, correction puis suppression d'un entraînement, bouton retour.


### Migration des données de l'ancien prototype et installation
- Export du prototype (version 1) converti au format version 4 par un script ponctuel, hors dépôt, puis importé par l'écran Profil. Ancienne application désinstallée, nouvelle installée ; ouverture vérifiée sans le Mac.
- Non repris : l'objectif de répétitions par séance, absent du nouveau modèle.
- Revue de `app/src` (code-review, effort medium) : 6 remarques mineures, non corrigées : « 12, » non enregistré ; « ,5 » refusé dans tempo, repos et poids ; position de défilement conservée entre onglets ; page d'entraînement vide atteignable par le bouton retour ; modifications non enregistrées écrasées par une autre fenêtre ; repos démesuré rendant les données illisibles.

### Corrections après la revue
- Corrigé : « 12, » enregistre 12 ; « ,5 » accepté dans tempo, repos et poids ; le toucher d'un onglet revient en haut de page.
- `npm test` (139 tests) et `npm run build` passent ; application mise à jour sur le téléphone.
- Donnée corrigée sur le téléphone : muscle d'un exercice, dans la liste et dans l'historique (sauvegarde faite avant).
- Restent non corrigées les 3 remarques sur des cas rares.
