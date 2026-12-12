Je construis une application de musculation utilisable comme PWA avec Preact, Vite et Typescript.
L'objectif est de garder une application ultra simple et minimaliste, qui remplit uniquement les fonctions demandées.
Pour développer l'application, j'utilise BMAD-Method. La spec initiale de l'app est dans `docs/muscu-app-initial-specs.md` et l'architecture est dans `_bmad-output/planning-artifacts/architecture/architecture-epilog-2026-12-12/ARCHITECTURE-SPINE.md`. Les tests de l'application doivent être minimaux, pour assurer le bon fonctionnement sans ralentir le développement à chaque nouvel ajout.

Je développe sur MacOS 13.7 Ventura.

L'app s'utilise sur un téléphone Android 17. Elle doit y rester installable en suivant la procédure du `README.md` : build de production servi depuis le Mac sur `localhost:4173`, `adb reverse`, puis installation depuis Chrome. Pas d'hébergement en ligne ni d'APK.