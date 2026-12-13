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

## Installer l'app sur un iPhone (câble USB, HTTPS local, hors ligne)

Le mode hors ligne (service worker) exige HTTPS. Le certificat est local, généré par `mkcert` dans `~/.muscu-certs` : il est hors du dépôt et ne doit jamais être commité.

L'iPhone est relié au Mac par **câble USB**, et l'app passe par l'adresse du lien USB. Le Wi-Fi s'est montré instable pour ce cas ; le câble est plus fiable.

### 1. Préparer le certificat (une seule fois)

Sur le Mac :

```bash
brew install mkcert
export CAROOT="$HOME/.muscu-certs"
mkdir -p "$CAROOT"
mkcert -install    # peut échouer sans mot de passe : sans gravité, seul l'iPhone a besoin du certificat
```

iPhone branché, trouver l'adresse du lien USB (en `169.254.x.x`) :

```bash
ifconfig | grep "inet 169.254"
```

Générer le certificat pour cette adresse (remplacer `ADRESSE_USB`) :

```bash
cd "$CAROOT"
mkcert -cert-file muscu-cert.pem -key-file muscu-key.pem ADRESSE_USB localhost 127.0.0.1
```

### 2. Installer le profil de confiance sur l'iPhone (une seule fois)

Le profil est un fichier public : on le sert temporairement depuis le Mac, sans exposer la clé privée (`rootCA-key.pem`) :

```bash
mkdir -p "$CAROOT/ca-share"
cp "$CAROOT/rootCA.pem" "$CAROOT/ca-share/muscu-ca.pem"
cd "$CAROOT/ca-share"
python3 -m http.server 8000 --bind 0.0.0.0
```

Sur l'iPhone, dans **Safari** (pas Chrome) : ouvrir `http://ADRESSE_USB:8000/muscu-ca.pem`, appuyer sur **Autoriser** pour le téléchargement du profil, puis **Fermer**.

Ensuite sur l'iPhone :

1. Réglages → bannière **« Profil téléchargé »** en haut → **Installer** (code de l'iPhone) → **Installer** → **OK**.
2. Réglages → Général → Informations → **Réglages des certificats** → activer la **confiance totale** pour « mkcert ».

Sur le Mac, arrêter le partage (`Ctrl+C`) puis supprimer la copie :

```bash
rm -rf "$CAROOT/ca-share"
```

### 3. Lancer le serveur HTTPS (à chaque utilisation)

```bash
cd app
npm ci             # si les dépendances ne sont pas installées ou ont changé
npm run build
MUSCU_HTTPS=1 npx vite preview --host 0.0.0.0 --port 4173 --strictPort
```

Vérifier que l'adresse du lien USB n'a pas changé (`ifconfig | grep "inet 169.254"`). Si elle a changé, reprendre l'étape 1 avec la nouvelle adresse.

### 4. Installer l'app sur l'écran d'accueil

Sur l'iPhone, dans **Safari** : ouvrir `https://ADRESSE_USB:4173` (la page doit s'afficher sans avertissement), puis Partager → **Sur l'écran d'accueil**. Ouvrir ensuite l'app depuis son icône.

### 5. Activer le mode hors ligne

1. Ouvrir l'app depuis son icône, attendre que la page soit entièrement chargée et quelques secondes de plus : le service worker met l'app en cache.
2. Fermer l'app, couper le Wi-Fi et débrancher le câble (ou activer le mode avion), puis rouvrir l'app depuis son icône. Elle doit s'afficher.

**Attention :** les données de l'app sont liées à l'adresse exacte `https://ADRESSE_USB:4173`. Si l'adresse change, l'app repart vide, et il faut réinstaller l'icône.

Sans `MUSCU_HTTPS=1`, le serveur reste en HTTP : c'est le mode utilisé par le flux Android ci-dessus.

### Mettre à jour l'app sur l'iPhone

1. Sur le Mac : `npm run build`, puis relancer le serveur avec `MUSCU_HTTPS=1`.
2. Sur l'iPhone, câble branché : ouvrir l'app depuis son icône, attendre quelques secondes, puis la fermer complètement (la balayer depuis les applications récentes) et la rouvrir.

### Dépannage iPhone

- **Page noire ou « Safari n'a pas pu ouvrir la page car le serveur ne répondait plus »** : vérifier que le serveur tourne avec `MUSCU_HTTPS=1`, que l'adresse est la bonne, et que « mkcert » est activé dans les réglages des certificats.
- **HTTP fonctionne, HTTPS non** : le certificat ne couvre pas l'adresse utilisée. Refaire l'étape 1 avec la bonne adresse.
- **Chargement très lent ou bloqué sur le Wi-Fi** : utiliser le câble, comme décrit ici.
- **Le pare-feu macOS est activé** : autoriser `node` à accepter les connexions entrantes.

## Mettre à jour l'app installée

1. Brancher le téléphone, puis relancer les étapes 4 et 5 (`npm run build`, `npm run preview`, `adb reverse`).
2. Fermer complètement l'app si elle est ouverte en arrière-plan (la balayer depuis les applications récentes), la rouvrir et attendre quelques secondes : la nouvelle version se télécharge en arrière-plan.
3. Fermer complètement l'app (la balayer depuis les applications récentes), puis la rouvrir : la nouvelle version s'affiche.

Il n'est pas nécessaire de désinstaller l'app. Ne pas effacer les données du site dans Chrome : les données de l'app y sont stockées.

### Dépannage

- **`adb devices` ne montre rien** : changer de câble (certains ne transmettent que la charge), vérifier l'autorisation sur le téléphone, puis `adb kill-server && adb start-server`.
- **« Installer l'application » n'apparaît pas** : vérifier que `adb reverse` est bien actif (`adb reverse --list`) et que la page est chargée depuis `localhost:4173`.
- **Le téléphone ne voit pas la nouvelle version** : relancer `npm run build` puis `npm run preview`, vérifier que `adb reverse` est actif, puis reprendre les étapes 2 et 3 de la mise à jour.
