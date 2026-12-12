Application de musculation locale, en PWA : Preact, Vite, Typescript.
Minimaliste et utilisation personnelle uniquement. Interface en Français
Installation en localhost

Objectif : développement rapide et léger. Le minimum de tests pour ne pas ralentir le développement.

# Onglets
## Activités
- Résumé des entraînements : Nombre d'entraînements réalisés cette semaine et ce mois, nombre de semaines consécutives avec au moins 1 entraînement.
- Liste des entraînements réalisés : chaque entraîenemnt affiche un résumé (date, nom de l'entraînement, durée réelle, nombre de séries effectives total, masse totale soulevée totale (en kg)), cliquable qui redirige vers la page "compte-rendu de l'entraînement"

## Séances
- Bouton pour créer une séance
- Bouton pour créer un exercice
- Liste des séances enregistrées : chaque séance affiche un résumé (nombre d'exercices, nombre de fois réalisée au total, date de la dernière réalisation), bouton pour modifier, bouton pour supprimer (avec popup de confirmation), bouton pour démarrer la séance (ouvre la page de dérouler d'un entraînement)
- Liste des exercices : bouton pour modifier, supprimer (avec popup de confirmation)

## Profil
- Poids (en kg)

- import/export du JSON : import remplace tout, après confirmation.

# Pages
## Création d'un exercice
- Nom
- Muscle principal (liste déroulable)
- Equipement (optionnel)
- Marque equipement (optionnel)
- Type de notation
- Latéralité
- Tempo
- Repos
- Instructions (optionnel)

## Création d'une séance
- Nom
- Bouton ajouter un exercice : liste déroulante, avec option pour créer un exercice qui renvoie vers la page de création
- Liste des exercices :
    - nom exercice sélectionné
    - séries, repos et tempo sont modifiables.
    - Séries

## Page déroulement d'un entraînement
- Chronomètre de l'entraînemeent : déclenchement au début de l'entraînement
- Minuteur de pause : toujours affiché en haut de l'écran même quand on scrolle, si possible écran maintenu allumé quand il tourne. Lorsqu'il atteint 0, le faire clignoter en vert.
- Nom de la séance
- Date
- Lieu
- Affichage de chaque exercice :
    - bouton pour déplacer l'ordre de l'exercice dans l'entraînement
    - bouton pour supprimer l'exercice
    - bouton pour afficher/masquer les instructions, l'équiepement, la machine et la marque
    - affichage de chaque série :
        - prévisionnel (= estimé pour le futur de la dernière fois que cet exercice a été réalisé, peu importe la séance et le lieu) : affichage en grisé dans « réel ».
        - réel
        - estimé pour le futur : pré-remplissage à partir de `réel`, saisissable. Devient le prévisionnel la fois suivante. Repliée par défaut
        - checkbox "réalisé" : reset et déclenche le chronomètre de pause.
    - bouton ajouter une série
    - bouton supprimer une série (les 2 côtés pour un exercice unilatéral)
    - Ressenti : facile, OK, difficile
- bouton pour ajouter une exercice
- Bouton pour terminer l'entraînement : ouvre le compte-rendu de l'entraînement
- Bouton pour abandonner l'entraînement


## Compte-rendu de l'entraînement
- Date
- Nom
- Exercices réalisés / Exercices totaux enregistrés
- Durée
- Masse totale soulevée (en kg). Au poids du corps = poids du corps +/- charge (lesté ou assisté)
- Séries réalisées / séries totales enregistrées
- Liste des muscles travaillés avec nombre de séries pour chacun
- Descriptif de la séance par exercice :
    - nom de l'exercice
    - ressenti
    - masse soulevée totale (en kg)
    - séries :
        - type de série
        - poids (en kg)
        - reps
- Bouton pour modifier l'entraînement
- Bouton pour supprimer l'entraînement (avec popup de confirmation)

# Choix pour chaque variable
## Lieu
- Fitnesspark Chelles
- Fitnesspark Neuilly-Plaisance
- custom

## Types de notation d'un exercice
- Poids x reps
- Poids du corps +/- charge (lesté ou assisté) x reps : charge peu être nul, négatif ou positif
- Durée
- Durée + charge : charge > 0

## Latéralité
- unilatéral
- bilatéral

## Tempo
- temps exentrique (défaut : 4)
- temps pause en bas (défaut : 0)
- temps concentrique (défaut : 2)
- temps pause en haut (défaut : 1)

## Repos
- Entre chaque série
- Entre chaque membre (gauche et droit) : pause entre séries identique avec pause entre membre (exemple : 4 séries par bras -> bras gauche, 1 min de pause, bras droit, 1 min de pause, bras gauche, 1 min de pause, bras droit, 1 min pause, bras gauche, ...)
- Une seule durée par exercice

## Equipement
- machine poulie
- poulie
- machine poids libre
- haltères (10kg par haltère = 20kg pour le tonnage)
- barre libre
- barre guidée
- poids unique
- poids du corps
- banc
- custom

## Marque equipement
- Technogym
- Hammerstrenght
- custom

## Série
- type de série
- kg 
- reps
- durée

## Muscles
'Pectoraux', 'Dos', 'Épaules', 'Biceps', 'Triceps', 'Avant-bras', 'Quadriceps', 'Ischios', 'Fessiers', 'Mollets', 'Abdos', 'Lombaires', 'Cardio', 'Corps entier'


## Type de série
- normale
- échauffement (ne compte pas dans les éries effectives)
- drop set
- AMRAP : le plus de reps possible
- Echec : jusqu'à l'échec

# Règles de fonctionnement
- Modifier un entraînement pendant le déroulement ne modifie pas une séance enregistrée.
- Enregistrer le poids dans chaque entraînement pour ne pas abîmer l'historique si le poids change.
- Valeurs affichées au démarrage : La séance fixe le nombre de séries ; le prévisionnel prend le dessus dès que l'exercice a été fait une fois.
- Echauffement exclu du tonnage total dans les stats
- Aucune durée ne compte dans le tonnage total dans les stats
- Une séance ou un exercice peuvent être modifiés, sans abîmer l'historique
- un exercice unilatéral a 1 série par côté. Exemple : 4 séries de 12 pour un exercice unilatéral affichera 8 séries. Mais une paire compte pour 1 série dans la stat des séries totales ; le tonnage additionne les 2 côtés.
- Data importable/exportable en JSON
- App fermée en plein entraînement : L'entraînement en cours est sauvegardé en continu et reprend à la réouverture.

# Hors périmètre
supersets, comptes et synchro, catalogue d'exercices fourni, notifications.