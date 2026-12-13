---
name: docker-and-deployment-check
description: >-
  Procédure pour construire, démarrer et vérifier l'application mini-erp-achats
  dans Docker (WildFly 35 + JDK 21 + PostgreSQL 16).
---

# Vérification Docker & Déploiement (`mini-erp-achats`)

Utiliser ce skill pour tester l'application complète dans WildFly 35 + PostgreSQL 16.

## Étapes

1. **Valider la configuration Compose :**
   ```bash
   docker compose config --quiet
   ```

2. **Construire et démarrer les conteneurs :**
   ```bash
   docker compose up --build
   ```
   - Vérifier que `mini-erp-db` passe à l'état `healthy`.
   - Vérifier dans les logs de `mini-erp-app` que `mini-erp-achats.war` est déployé sans erreur JPA/JNDI (`MiniErpAchatsDS`) et que `DataInitializer` s'exécute.

3. **Vérifier l'accès web :**
   - Ouvrir `http://localhost:8080/mini-erp-achats/login.xhtml`.
   - Compte initial : `admin@entreprise.local` / `admin123`.

4. **Arrêter proprement :**
   ```bash
   docker compose down
   ```
