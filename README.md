# Muscu

Application locale de suivi de musculation (Preact + Vite), utilisable comme PWA.

## Prérequis

- [Node.js](https://nodejs.org/) (version 18 ou plus récente) et npm
- Pour Android : `adb` (Android Debug Bridge), par exemple via Android Studio ou `brew install android-platform-tools`

## Lancer l'app en local

```bash
cd app
npm install        # première fois seulement
npm run dev        # serveur de développement sur http://localhost:5173
```

Autres commandes utiles :

```bash
npm test           # tests unitaires (src/calc.test.ts)
npm run build      # vérification TypeScript + build de production dans dist/
npm run preview    # sert le build de production sur http://127.0.0.1:4173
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
   npm run build
   npm run preview
   ```
   Laisser ce terminal ouvert.
5. **Rediriger le port** du téléphone vers le Mac (dans un second terminal) :
   ```bash
   adb reverse tcp:4173 tcp:4173
   ```
   Le téléphone peut alors joindre le serveur du Mac comme s'il était en local (`localhost:4173`).
6. **Ouvrir l'app sur le téléphone** : dans Chrome, aller à `http://localhost:4173`.
7. **Installer l'app** : menu Chrome (⋮) → *Installer l'application* (ou *Ajouter à l'écran d'accueil*). L'icône « Muscu » apparaît sur l'écran d'accueil et l'app s'ouvre en plein écran.

Une fois installée, l'app fonctionne hors ligne grâce au service worker (`sw.js`). Les mises à jour demandent de relancer `npm run build` et de recharger la page.

### Dépannage

- **`adb devices` ne montre rien** : changer de câble (certains ne transmettent que la charge), vérifier l'autorisation sur le téléphone, puis `adb kill-server && adb start-server`.
- **« Installer l'application » n'apparaît pas** : vérifier que `adb reverse` est bien actif (`adb reverse --list`) et que la page est chargée depuis `localhost:4173`.
- **Le téléphone ne voit pas la nouvelle version** : relancer `npm run build`, puis recharger la page (ou désinstaller l'icône et la réinstaller).
