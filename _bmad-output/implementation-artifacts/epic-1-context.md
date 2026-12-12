# Epic 1 Context: Préparer ses séances sur le téléphone

<!-- Generated from planning artifacts. Regenerate with compile-epic-context if planning docs change. -->

## Goal

L'application « Muscu » (nom de code epilog), une PWA de musculation personnelle et minimaliste, est installée sur le téléphone et fonctionne hors ligne. L'utilisateur y gère son poids de corps, ses exercices et ses séances, puis exporte ou importe ses données. Cet epic pose le socle (projet, stockage, migrations, navigation) sur lequel reposent l'entraînement et l'historique.

## Stories

- Story 1.1: Installer l'app sur le téléphone
- Story 1.2: Enregistrer mon poids et sauvegarder mes données
- Story 1.3: Gérer mes exercices et mes séances

## Requirements & Constraints

- Ultra simple : uniquement les fonctions demandées. Interface en français, code et identifiants en anglais.
- PWA installable sur Android 17 depuis le Mac (macOS 13.7) : build de production servi sur `localhost:4173`, `adb reverse`, installation depuis Chrome. Ni hébergement en ligne ni APK.
- Fonctionne entièrement hors ligne, sans aucune requête tierce.
- Les données ne sont jamais perdues : ni par une modification, une mise à jour, un import invalide ou un échec d'écriture.
- Trois onglets : Activités, Séances, Profil. Le retour Android revient à l'onglet précédent.
- **Profil** : poids en kg (un champ vide supprime la valeur), export JSON de toutes les données, import qui remplace tout après confirmation.
- **Exercice** (créer, lister, modifier, supprimer) : nom et muscle obligatoires ; équipement, marque et instructions optionnels ; type de notation ; latéralité ; tempo (défaut 4/0/2/1 : excentrique, pause en bas, concentrique, pause en haut) ; une seule durée de repos (défaut 90 s).
- **Séance** (créer, lister, modifier, supprimer) : nom, exercices ajoutés par liste déroulante. Un exercice ajouté reprend son tempo et son repos avec 3 séries normales ; on peut ajouter des séries, retirer n'importe laquelle, changer leur type, modifier tempo et repos, retirer l'exercice. La liste affiche le nombre d'exercices de chaque séance.
- « Créer un exercice » depuis une séance en cours de saisie ramène à la séance, exercice ajouté et saisie intacte.
- Suppression avec confirmation. Celle d'un exercice liste les séances concernées, qui le perdent.
- Démarrer une séance, le nombre de réalisations et la dernière date relèvent de l'epic 2.
- Hors périmètre : supersets, comptes et synchro, catalogue d'exercices fourni, notifications.

Valeurs des listes (stockées telles quelles) :

- Muscles : Pectoraux, Dos, Épaules, Biceps, Triceps, Avant-bras, Quadriceps, Ischios, Fessiers, Mollets, Abdos, Lombaires, Cardio, Corps entier.
- Équipements : machine poulie, poulie, machine poids libre, haltères, barre libre, barre guidée, poids unique, poids du corps, banc, ou texte libre.
- Marques : Technogym, Hammerstrenght, ou texte libre.
- Notations : poids × reps ; poids du corps ± charge × reps ; durée ; durée + charge.
- Latéralité : unilatéral, bilatéral.
- Types de série : normale, échauffement, drop set, AMRAP, échec.

## Technical Decisions

**Stack** : Preact 11.3, @preact/signals 2.12, TypeScript 7.0, Vite 8.4, @preact/preset-vite 2.10, vite-plugin-pwa 2.0 (mise à jour automatique), Vitest 5.1, CSS simple sans bibliothèque de composants. Node ^22.12, ^24 ou >= 26. Pas de starter template.

**Structure** (`app/src/`) : `domain/` (types, constantes, calculs purs ; n'importe rien, ne lit ni horloge ni navigateur), `store/` (détient le document, applique les modifications, persiste, importe, exporte, migre), `screens/` (un fichier par onglet ou page) et `components/` (affichage et saisie, aucune règle de données).

**Document unique**
- Un seul `AppData` sous la clé `localStorage` `epilog` ; seul `store/` accède à `localStorage`.
- Exposé en `DeepReadonly<AppData>` (signal) avec des fonctions de modification nommées ; chaque modification produit un nouvel objet et l'enregistre avant de rendre la main.
- Une valeur calculable n'est jamais stockée.

**Protection des données**
- Tout changement de format incrémente `schemaVersion` et ajoute une migration (nouveaux champs à leur valeur vide), appliquée au chargement comme à l'import.
- Une seule fonction `parseDocument` (JSON, version, migration, forme des champs) sert au chargement, à l'import et au rechargement sur événement `storage` (app ouverte deux fois).
- Si elle échoue au chargement ou au rechargement (illisible, version plus récente) : lecture seule, erreur affichée, export du contenu brut ; seul un import confirmé peut écrire.
- Avant d'écrire un document migré, copier le texte d'origine sous `epilog.backup` ; si la copie échoue, ne rien écrire.
- Échec d'écriture : la modification reste en mémoire, l'erreur reste affichée.
- L'export sérialise le document en mémoire ; un fichier importé invalide ne change rien.
- Demander `navigator.storage.persist()` au démarrage.

**Format** (chaque story n'ajoute que ses champs : la 1.2 se limite à `schemaVersion` et `profile`, la 1.3 ajoute `exercises` et `templates` avec migration)

```ts
type AppData = {
  schemaVersion: number
  profile: { bodyweightKg: number | null }
  exercises: Exercise[]
  templates: Template[]   // « séances »
}
type Exercise = {
  id: Id; name: string; muscle: Muscle
  equipment?: string; brand?: string; instructions?: string
  notation: 'weight_reps' | 'bodyweight_reps' | 'duration' | 'duration_weight'
  laterality: 'bilateral' | 'unilateral'
  tempo: { eccentric: number; bottom: number; concentric: number; top: number }
  restSec: number
}
type Template = { id: Id; name: string; items: TemplateItem[] }
type TemplateItem = { exerciseId: Id; setTypes: SetType[]; tempo: Exercise['tempo']; restSec: number }
type SetType = 'normal' | 'warmup' | 'drop' | 'amrap' | 'failure'
```

Une séance ne porte aucune valeur prévue (kg, reps, durée).

**Conventions**
- Id : `crypto.randomUUID()`. Instants en millisecondes epoch, durées en secondes, charges en kg.
- Les saisies numériques acceptent virgule et point ; champ vide = propriété absente, jamais 0 (sauf `bodyweightKg`, vide = `null`).
- Listes en constantes de `domain/` ; le texte libre va dans le même champ. Les libellés des valeurs codées sont définis à un seul endroit.
- Routeur maison par `#`.
- Un seul composant de confirmation (suppression, import).

**Build** : `preview` sur le port 4173 avec `strictPort` ; app ouverte et installée uniquement via `http://localhost:4173`, jamais `127.0.0.1` (autre origine, autres données) ; toutes les ressources locales et mises en cache par le service worker ; nom affiché « Muscu ».

**Tests** : minimaux. Vitest sur `store/` (modifications, import, migrations) et `domain/` (calculs) ; aucun test d'écran. Le mode avion avec `adb reverse` coupé se vérifie à la main.

## UX & Interaction Patterns

Pas de document UX : mise en page et ergonomie libres, simples et lisibles sur téléphone, corrigées après essai.

## Cross-Story Dependencies

- 1.1 initialise `app/` (stack, structure, navigation par onglets) et met à jour le `README.md` (version de Node, commande de test, `localhost`) ; 1.2 et 1.3 en dépendent.
- 1.2 établit le store, `parseDocument`, les migrations, l'import/export et la confirmation ; 1.3 les étend, et les données ou exports produits par 1.2 doivent migrer sans perte.
- L'epic 2 ajoutera les entraînements au même document, en copiant exercices et séances : garder les formes ci-dessus.
