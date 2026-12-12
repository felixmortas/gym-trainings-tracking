---
stepsCompleted: [step-01-validate-prerequisites, step-02-design-epics, step-03-create-stories, step-04-final-validation]
inputDocuments:
  - docs/muscu-app-initial-specs.md
  - _bmad-output/planning-artifacts/architecture/architecture-epilog-2026-12-12/ARCHITECTURE-SPINE.md
---

# epilog - Epic Breakdown

## Overview

Découpage en epics et stories de l'application « Muscu » (nom de code epilog). La spec initiale tient lieu de PRD. Il n'y a pas de document UX. Application personnelle : le découpage doit rester court.

## Requirements Inventory

### Functional Requirements

**Exercices et séances**

FR1: Créer un exercice : nom, muscle principal (liste), équipement (optionnel), marque (optionnel), type de notation, latéralité, tempo (défaut 4/0/2/1), repos (une seule durée), instructions (optionnel).
FR2: Lister les exercices, les modifier, les supprimer avec confirmation (la confirmation liste les séances concernées).
FR3: Créer et modifier une séance : nom, ajout d'exercices par liste déroulante (avec accès à la création d'un exercice), séries (nombre et type), tempo et repos modifiables par exercice.
FR4: Lister les séances avec nombre d'exercices, nombre de réalisations et date de la dernière ; modifier, supprimer avec confirmation, démarrer.

**Déroulement d'un entraînement**

FR5: Démarrer une séance crée l'entraînement et déclenche son chronomètre ; il affiche nom, date et lieu (Fitnesspark Chelles, Fitnesspark Neuilly-Plaisance, custom).
FR6: Afficher chaque exercice et ses séries (réel, prévisionnel grisé, case « réalisé »), avec instructions, équipement et marque masquables.
FR7: Un exercice unilatéral affiche une série par côté (4 séries = 8 lignes).
FR8: Le prévisionnel vient de la dernière réalisation de l'exercice, quels que soient la séance et le lieu.
FR9: Saisir un « estimé pour le futur » par série, replié par défaut, pré-rempli depuis le réel ; il devient le prévisionnel suivant.
FR10: Cocher une série lance le minuteur de pause, fixé en haut de l'écran, qui clignote en vert à 0.
FR11: Pendant l'entraînement : ajouter un exercice, le supprimer, changer son ordre, ajouter une série, supprimer une série (les 2 côtés pour un unilatéral), changer le type d'une série, modifier tempo et repos, noter le ressenti (facile, OK, difficile). La séance enregistrée n'est pas modifiée.
FR12: Terminer l'entraînement (ouvre le compte-rendu) ou l'abandonner.
FR13: L'entraînement en cours est sauvegardé en continu et reprend à la réouverture.

**Compte-rendu et activités**

FR14: Compte-rendu : date, nom, exercices réalisés / totaux, durée, masse totale, séries réalisées / totales, séries par muscle.
FR15: Compte-rendu détaillé par exercice : nom, ressenti, masse, et par série le type, le poids et les reps (la durée pour les notations en durée).
FR16: Modifier un entraînement terminé.
FR17: Supprimer un entraînement avec confirmation.
FR18: Onglet Activités : entraînements de la semaine et du mois, semaines consécutives avec au moins un entraînement.
FR19: Onglet Activités : liste des entraînements (date, nom, durée, séries effectives, masse totale), chacun ouvrant son compte-rendu.

**Profil et données**

FR20: Saisir son poids de corps (kg) ; chaque entraînement en garde une copie.
FR21: Exporter les données en JSON.
FR22: Importer un JSON, qui remplace tout après confirmation.

**Règles de calcul**

FR23: Tonnage selon la notation : poids × reps ; (poids du corps ± charge) × reps ; 0 pour les durées. Haltères bilatéraux doublés. Les unilatéraux additionnent les 2 côtés.
FR24: Comptage : l'échauffement est exclu du tonnage et des compteurs de séries ; drop set, AMRAP et échec comptent ; une paire gauche/droite compte pour 1 série.

### NonFunctional Requirements

NFR1: Application ultra simple et minimaliste : uniquement les fonctions demandées.
NFR2: Interface en français ; code et identifiants en anglais.
NFR3: PWA en Preact, Vite, TypeScript, installable sur Android 17 depuis le Mac (`localhost:4173`, `adb reverse`, Chrome). Ni hébergement ni APK.
NFR4: Fonctionne entièrement hors ligne, sans aucune requête tierce.
NFR5: L'historique n'est jamais perdu : ni par une modification de séance ou d'exercice, ni par une mise à jour, un import invalide ou un échec d'écriture.
NFR6: Tests minimaux : Vitest sur `store/` et `domain/`, aucun test d'écran.
NFR7: L'écran reste allumé quand le minuteur est affiché (si possible).

Hors périmètre : supersets, comptes et synchro, catalogue d'exercices fourni, notifications.

### Additional Requirements

- Pas de starter template. La première story initialise `app/` (Preact 11.3, @preact/signals 2.12, TypeScript 7.0, Vite 8.4, @preact/preset-vite 2.10, vite-plugin-pwa 2.0, Vitest 5.1, CSS simple).
- Structure `domain/` (pur), `store/` (seul accès à `localStorage`), `screens/`, `components/` (AD-1).
- Document unique `AppData` sous la clé `epilog`, construit story par story (une version et une migration par ajout), `parseDocument` unique, mode lecture seule en cas d'erreur, copie `epilog.backup`, `navigator.storage.persist()` (AD-2, AD-3).
- Un entraînement copie tout ce qu'il affiche et calcule (AD-4).
- Règles de prévisionnel (AD-5), de tonnage et de comptage (AD-6), implémentées une seule fois.
- Temps calculé depuis des instants enregistrés, wake lock, un seul entraînement en cours (AD-7).
- `preview` sur le port 4173 avec `strictPort`, service worker, nom affiché « Muscu » (AD-8).
- Routeur maison par `#` (bouton retour Android), un seul composant de confirmation, saisie acceptant virgule et point.
- README à mettre à jour avec la première story (version de Node, commande de test, `localhost`).
- Vérification manuelle sur le téléphone : minuteur après verrouillage, écran allumé, reprise après fermeture, fonctionnement en mode avion.

### UX Design Requirements

Aucun document UX. Mise en page et ergonomie libres au développement (simple et lisible sur téléphone), corrigées après essai.

### FR Coverage Map

FR1: Epic 1 - Créer un exercice

FR2: Epic 1 - Liste, modification et suppression des exercices

FR3: Epic 1 - Créer et modifier une séance

FR4: Epic 1 - Liste des séances (démarrage, réalisations et dernière date livrés en Epic 2)

FR5: Epic 2 - Démarrer un entraînement

FR6: Epic 2 - Exercices et séries

FR7: Epic 2 - Exercices unilatéraux

FR8: Epic 2 - Prévisionnel

FR9: Epic 2 - Estimé pour le futur

FR10: Epic 2 - Minuteur de pause

FR11: Epic 2 - Modifications en cours d'entraînement

FR12: Epic 2 - Terminer ou abandonner

FR13: Epic 2 - Sauvegarde continue et reprise

FR14: Epic 2 - Synthèse du compte-rendu

FR15: Epic 2 - Détail par exercice

FR16: Epic 3 - Modifier un entraînement terminé

FR17: Epic 3 - Supprimer un entraînement

FR18: Epic 3 - Statistiques des activités

FR19: Epic 3 - Liste des entraînements

FR20: Epic 1 - Poids de corps

FR21: Epic 1 - Export JSON

FR22: Epic 1 - Import JSON

FR23: Epic 2 - Tonnage

FR24: Epic 2 - Comptage des séries

## Epic List

### Epic 1: Préparer ses séances sur le téléphone

L'app est installée et fonctionne hors ligne. L'utilisateur gère ses exercices, ses séances et son poids, puis exporte ou importe ses données.

**FRs covered:** FR1, FR2, FR3, FR4, FR20, FR21, FR22

### Epic 2: S'entraîner et voir son compte-rendu

L'utilisateur fait un entraînement complet, de « démarrer » à « terminer », avec prévisionnel, minuteur et reprise après fermeture, puis lit son compte-rendu.

**FRs covered:** FR5, FR6, FR7, FR8, FR9, FR10, FR11, FR12, FR13, FR14, FR15, FR23, FR24

### Epic 3: Suivre son historique

L'utilisateur voit ses stats de la semaine et du mois et la liste de ses entraînements, et peut en modifier ou en supprimer un.

**FRs covered:** FR16, FR17, FR18, FR19

## Epic 1: Préparer ses séances sur le téléphone

L'app est installée et fonctionne hors ligne. L'utilisateur gère ses exercices, ses séances et son poids, puis exporte ou importe ses données.

### Story 1.1: Installer l'app sur le téléphone

En tant qu'utilisateur,
je veux installer l'app sur mon téléphone,
afin de l'ouvrir à la salle sans connexion.

**Exigences :** NFR3, NFR4

**Acceptance Criteria:**

**Given** le build lancé avec `npm run preview` (port 4173 strict) et `adb reverse` actif
**When** j'ouvre `http://localhost:4173` dans Chrome
**Then** je peux installer l'app sous le nom « Muscu »

**Given** l'app installée
**When** je coupe `adb reverse` et passe en mode avion
**Then** elle s'ouvre et fonctionne, sans aucune requête tierce

**Given** l'app ouverte
**When** je change d'onglet (Activités, Séances, Profil) puis fais « retour » sur Android
**Then** je reviens à l'onglet précédent
**And** `app/` est initialisé avec la stack et la structure de l'architecture, et le `README.md` est à jour

### Story 1.2: Enregistrer mon poids et sauvegarder mes données

En tant qu'utilisateur,
je veux saisir mon poids et pouvoir exporter et importer mes données,
afin de ne jamais les perdre.

**Exigences :** FR20, FR21, FR22, NFR5

**Acceptance Criteria:**

**Given** l'onglet Profil
**When** je saisis `72,5` ou `72.5`
**Then** la valeur est conservée après fermeture de l'app
**And** un champ vide supprime la valeur au lieu d'enregistrer 0

**Given** un document illisible ou d'une version plus récente
**When** l'app le charge
**Then** elle passe en lecture seule, affiche l'erreur et permet d'exporter le contenu brut
**And** rien n'est écrasé

**Given** un échec d'écriture
**When** je modifie une donnée
**Then** elle reste en mémoire et l'erreur reste affichée

**Given** l'app ouverte deux fois
**When** l'une enregistre
**Then** l'autre recharge le document

**Given** l'onglet Profil
**When** j'exporte
**Then** j'obtiens un fichier JSON de toutes mes données

**Given** un fichier valide
**When** je l'importe et confirme
**Then** il remplace tout, y compris en lecture seule
**And** si j'annule, rien ne change

**Given** un fichier invalide
**When** je l'importe
**Then** un message d'erreur s'affiche et rien ne change
**And** le document ne contient que `schemaVersion` et `profile` (AD-3), l'app demande le stockage persistant, et `store/` est testé

### Story 1.3: Gérer mes exercices et mes séances

En tant qu'utilisateur,
je veux créer mes exercices et composer mes séances,
afin de les démarrer rapidement à la salle.

**Exigences :** FR1, FR2, FR3, FR4

**Acceptance Criteria:**

**Given** des données ou un export de la story 1.2
**When** ils sont chargés ou importés après l'ajout des exercices et des séances
**Then** ils sont migrés sans perte, après copie de l'original dans `epilog.backup`
**And** si la copie échoue, rien n'est écrit

**Given** l'onglet Séances
**When** je crée un exercice
**Then** je saisis tous les champs de la spec et il apparaît dans la liste
**And** le nom et le muscle sont obligatoires, le tempo vaut 4/0/2/1 et le repos 90 s par défaut
**And** l'équipement et la marque acceptent une valeur de la liste ou un texte libre

**Given** un exercice existant
**When** je le modifie, ou le supprime après confirmation
**Then** la liste est mise à jour

**Given** une nouvelle séance
**When** j'ajoute un exercice
**Then** il reprend son tempo et son repos, avec 3 séries normales
**And** je peux ajouter des séries, retirer celle de mon choix, choisir leur type, modifier tempo et repos, et retirer l'exercice

**Given** une séance en cours de saisie
**When** je choisis « créer un exercice » et l'enregistre
**Then** je reviens à la séance avec l'exercice ajouté et ma saisie intacte

**Given** la liste des séances
**When** je la consulte
**Then** chaque séance affiche son nombre d'exercices
**And** je peux la modifier, ou la supprimer après confirmation

**Given** un exercice utilisé dans des séances
**When** je le supprime
**Then** la confirmation liste ces séances
**And** il en est retiré

## Epic 2: S'entraîner et voir son compte-rendu

L'utilisateur fait un entraînement complet, de « démarrer » à « terminer », avec prévisionnel, minuteur et reprise après fermeture, puis lit son compte-rendu.

### Story 2.1: Démarrer et noter un entraînement

En tant qu'utilisateur,
je veux démarrer une séance et noter mes séries,
afin de garder une trace de ce que j'ai fait.

**Exigences :** FR4, FR5, FR6, FR7, FR11, FR12, FR13, FR20

**Acceptance Criteria:**

**Given** des données de l'epic 1
**When** l'app les charge après l'ajout des entraînements
**Then** ils sont migrés sans perte

**Given** la liste des séances
**When** je la consulte
**Then** chaque séance affiche aussi son nombre de réalisations et la dernière date

**Given** une séance
**When** je la démarre
**Then** le chronomètre part, et je vois le nom, la date, le lieu à choisir, les exercices et leurs séries
**And** un exercice unilatéral a une ligne par côté

**Given** un entraînement en cours
**When** je saisis les valeurs, coche les séries et note le ressenti
**Then** tout est enregistré en continu
**And** je peux afficher ou masquer les instructions, l'équipement et la marque

**Given** l'app fermée en plein entraînement
**When** je la rouvre
**Then** je retrouve mes saisies et le chronomètre juste

**Given** un entraînement démarré
**When** je modifie ou supprime ensuite un exercice, une séance ou mon poids
**Then** l'entraînement ne change pas, car il en garde sa propre copie (AD-4)

**Given** un entraînement en cours
**When** je démarre une autre séance
**Then** je suis renvoyé vers celui en cours

**Given** un entraînement en cours
**When** je le termine, ou l'abandonne après confirmation
**Then** il est conservé dans l'historique, ou supprimé

### Story 2.2: Adapter un entraînement en cours

En tant qu'utilisateur,
je veux ajouter, retirer ou déplacer des exercices et des séries,
afin d'ajuster mon entraînement sur place.

**Exigences :** FR11

**Acceptance Criteria:**

**Given** un entraînement en cours
**When** j'ajoute un exercice
**Then** il arrive avec 3 séries normales, et le tempo et le repos de l'exercice

**Given** un exercice de l'entraînement
**When** j'ajoute une série
**Then** elle est de type « normale », avec une ligne par côté si l'exercice est unilatéral

**Given** un exercice de l'entraînement
**When** je supprime la série de mon choix
**Then** elle disparaît, avec ses 2 côtés si l'exercice est unilatéral

**Given** un exercice de l'entraînement
**When** je change le type d'une série, le tempo ou le repos
**Then** le changement ne vaut que pour cet entraînement
**And** la fois suivante, le tempo et le repos viennent de la séance

**Given** la liste « ajouter un exercice » de l'entraînement
**When** je choisis « créer un exercice » et l'enregistre
**Then** je reviens à l'entraînement avec l'exercice ajouté et mes saisies intactes

**Given** un entraînement en cours
**When** je supprime ou déplace un exercice
**Then** la liste est mise à jour et enregistrée

**Given** une série ou un exercice, même réalisé
**When** je le retire de l'entraînement
**Then** il disparaît sans demande de confirmation

**Given** un entraînement en cours
**When** j'ajoute, supprime ou déplace un exercice, ou ajoute ou supprime une série
**Then** la séance enregistrée ne change pas

### Story 2.3: Prévisionnel et minuteur

En tant qu'utilisateur,
je veux voir mes valeurs prévues et chronométrer mes pauses,
afin de savoir quoi faire sans réfléchir.

**Exigences :** FR8, FR9, FR10, NFR7

**Acceptance Criteria:**

**Given** des entraînements enregistrés avant cette story
**When** l'app les charge après l'ajout de l'estimé et du minuteur
**Then** ils sont migrés sans perte

**Given** un exercice déjà réalisé
**When** je le refais
**Then** le prévisionnel apparaît en grisé, selon la règle AD-5 (même type, rang et côté)

**Given** une série
**When** je la coche
**Then** les champs vides reçoivent le prévisionnel, sans écraser ma saisie

**Given** l'« estimé », replié par défaut
**When** je le déplie
**Then** il est pré-rempli depuis le réel et saisissable
**And** ma saisie devient le prévisionnel la fois suivante

**Given** une série ou un côté coché
**When** le minuteur démarre
**Then** il reste en haut de l'écran, qui reste allumé si possible
**And** à 0, il clignote en vert jusqu'à la série suivante

**Given** le téléphone verrouillé puis déverrouillé
**When** je reviens
**Then** le minuteur est juste

### Story 2.4: Lire le compte-rendu

En tant qu'utilisateur,
je veux un compte-rendu à la fin,
afin de voir ce que j'ai accompli.

**Exigences :** FR12, FR14, FR15, FR23, FR24

**Acceptance Criteria:**

**Given** un entraînement en cours
**When** je le termine
**Then** son compte-rendu s'ouvre avec la synthèse et le détail par exercice (FR14 et FR15)
**And** le détail masque les séries non réalisées et les exercices sans série réalisée
**And** le tonnage et les compteurs suivent la règle AD-6 (échauffement exclu, haltères bilatéraux doublés, durées à 0), et `domain/` est testé

## Epic 3: Suivre son historique

L'utilisateur voit ses stats de la semaine et du mois et la liste de ses entraînements, et peut en modifier ou en supprimer un.

### Story 3.1: Suivre mon historique

En tant qu'utilisateur,
je veux consulter et corriger mes entraînements passés,
afin de suivre ma régularité.

**Exigences :** FR16, FR17, FR18, FR19

**Acceptance Criteria:**

**Given** l'onglet Activités
**When** je l'ouvre
**Then** je vois le nombre d'entraînements de la semaine (à partir du lundi) et du mois, et les semaines consécutives
**And** une semaine en cours encore vide ne casse pas la série

**Given** la liste des entraînements
**When** j'en touche un
**Then** son compte-rendu s'ouvre
**And** chaque ligne affiche la date, le nom, la durée, les séries effectives et la masse totale

**Given** un compte-rendu
**When** je modifie l'entraînement
**Then** les totaux sont recalculés, sans toucher à la séance ni au minuteur
**And** je peux corriger les exercices, séries, valeurs, ressenti, tempo et repos, mais ni le lieu, ni la date, ni la durée

**Given** un compte-rendu
**When** je supprime l'entraînement et confirme
**Then** il disparaît de la liste et des stats
