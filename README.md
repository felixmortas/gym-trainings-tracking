# Muscu

Application locale de suivi de musculation (Preact + Vite), utilisable comme PWA.

## Prérequis

- [Node.js](https://nodejs.org/) (22.12 ou plus en 22.x, 24.x, ou 26 et plus) et npm
- Pour Android : `adb` (Android Debug Bridge), par exemple via Android Studio ou `brew install android-platform-tools`

## Lancer l'app en local

```bash
cd app
npm ci             # première fois, puis après un changement de dépendances
npm run dev        # serveur de développement sur http://localhost:5173
```

Autres commandes utiles :

```bash
npm test           # tests unitaires (Vitest)
npm run build      # vérification TypeScript + build de production dans dist/
npm run preview    # sert le build de production sur http://localhost:4173
```

## Installer l'app sur un téléphone Android branché

L'app est une PWA : il n'y a pas d'APK à générer. On sert le build de production depuis le Mac, puis on ouvre l'adresse dans Chrome sur le téléphone.

1. **Activer le débogage USB** sur le téléphone : *Réglages → À propos du téléphone* et tapoter 7 fois sur *Numéro de build*, puis *Réglages → Options pour les développeurs → Débogage USB* (activé).
2. **Brancher le téléphone** en USB et accepter la demande d'autorisation qui apparaît sur l'écran.
3. Vérifier que le téléphone est reconnu :
   ```bash
   adb devices        # doit afficher votre appareil avec le statut « device »
   ```
4. **Construire et lancer le serveur de production** :
   ```bash
   cd app
   npm ci             # si les dépendances ne sont pas installées ou ont changé
   npm run build
   npm run preview
   ```
   Laisser ce terminal ouvert. Le port 4173 est imposé : s'il est déjà pris, la commande échoue, ou avertit que le port est utilisé sur une adresse « wildcard ». Dans les deux cas, arrêter l'autre serveur puis relancer.
5. **Rediriger le port** du téléphone vers le Mac (dans un second terminal) :
   ```bash
   adb reverse tcp:4173 tcp:4173
   ```
   Le téléphone peut alors joindre le serveur du Mac comme s'il était en local (`localhost:4173`).
6. **Ouvrir l'app sur le téléphone** : dans Chrome, aller à `http://localhost:4173`.

   Toujours utiliser `localhost`, jamais `127.0.0.1` (même si le terminal affiche cette adresse) : pour Chrome, ce sont deux applications différentes, avec des données séparées.
7. **Installer l'app** : menu Chrome (⋮) → *Installer l'application* (ou *Ajouter à l'écran d'accueil*). L'icône « Muscu » apparaît sur l'écran d'accueil et l'app s'ouvre sans la barre d'adresse.

Une fois installée, l'app fonctionne hors ligne grâce au service worker (`sw.js`) : ni le Mac ni le câble ne sont nécessaires. Après l'installation, ouvrir l'app et attendre quelques secondes avant de débrancher, puis vérifier une fois : exécuter `adb reverse --remove tcp:4173`, fermer complètement l'app et la rouvrir.

## Mettre à jour l'app installée

1. Brancher le téléphone, puis relancer les étapes 4 et 5 (`npm run build`, `npm run preview`, `adb reverse`).
2. Fermer complètement l'app si elle est ouverte en arrière-plan (la balayer depuis les applications récentes), la rouvrir et attendre quelques secondes : la nouvelle version se télécharge en arrière-plan.
3. Fermer complètement l'app (la balayer depuis les applications récentes), puis la rouvrir : la nouvelle version s'affiche.

Il n'est pas nécessaire de désinstaller l'app. Ne pas effacer les données du site dans Chrome : les données de l'app y sont stockées.

### Dépannage

- **`adb devices` ne montre rien** : changer de câble (certains ne transmettent que la charge), vérifier l'autorisation sur le téléphone, puis `adb kill-server && adb start-server`.
- **« Installer l'application » n'apparaît pas** : vérifier que `adb reverse` est bien actif (`adb reverse --list`) et que la page est chargée depuis `localhost:4173`.
- **Le téléphone ne voit pas la nouvelle version** : relancer `npm run build` puis `npm run preview`, vérifier que `adb reverse` est actif, puis reprendre les étapes 2 et 3 de la mise à jour.
