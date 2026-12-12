# Rapport d'orchestration — epilog

## Décisions générales

### Transmission du texte des stories aux sous-agents
- **Difficulté :** la consigne demande de mettre le texte complet de la story dans le prompt sans que l'orchestrateur le lise. Copier le texte dans le prompt oblige à le lire.
- **Décision :** le prompt désigne la story par son fichier et sa plage de lignes exacte dans `epics.md` ; le sous-agent lit le texte complet lui-même.

## Journal par story

### 1-1-installer-l-app-sur-le-téléphone
- Statut : en cours.
