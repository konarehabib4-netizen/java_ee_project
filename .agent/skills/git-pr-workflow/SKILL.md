---
name: git-pr-workflow
description: >-
  Procédure Git et Pull Request pour travailler en équipe sur mini-erp-achats
  sans conflit sur main.
---

# Workflow Git & Pull Request (`mini-erp-achats`)

Utiliser ce skill avant de démarrer une fonctionnalité ou avant de pousser une branche pour relecture.

## Étapes

1. **Démarrer depuis `main` à jour :**
   ```bash
   git checkout main
   git pull origin main
   git checkout -b feat/FXX-nom-module
   ```

2. **Avant de commiter :**
   - Vérifier `git status` et `git diff` : s'assurer de ne modifier que son module (`TODO (<VotrePrénom>)`).
   - Lancer `mvn clean test` et vérifier que tous les tests passent.

3. **Pousser et ouvrir la Pull Request :**
   ```bash
   git push -u origin feat/FXX-nom-module
   ```
   - Ouvrir la PR vers `main` sur GitHub.
   - Vérifier que le check CI (`CI Maven Build`) est vert ✅.
   - Mettre à jour le Google Sheet de suivi (`Statut Dev` → `Terminé`).
