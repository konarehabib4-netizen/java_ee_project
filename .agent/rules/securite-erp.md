---
description: Règles de sécurité applicative Jakarta EE, JPA et JSF pour mini-erp-achats.
---

# Sécurité — `mini-erp-achats`

1. **Prévention des injections JPQL / SQL :**
   - Toujours utiliser des requêtes paramétrées (`query.setParameter("nom", valeur)`).
   - **Interdiction absolue** de concaténer des entrées utilisateur dans `em.createQuery(...)` ou `em.createNativeQuery(...)`.

2. **Protection XSS (JSF / PrimeFaces) :**
   - Utiliser les composants JSF/PrimeFaces standards (`h:outputText`, `p:outputLabel`, `#{...}`) qui échappent le HTML par défaut.
   - Ne jamais utiliser `escape="false"` sur des données saisies par un utilisateur.

3. **Authentification, Sessions & RBAC :**
   - Toutes les pages privées (`/dashboard.xhtml`, `/pages/*`) doivent rester protégées par `AuthFilter`.
   - Vérifier le rôle (`Role`) de l'utilisateur connecté (`SessionController`) avant d'autoriser des actions sensibles (administration, validation, règlement, suppression).
   - Lors de l'implémentation de l'authentification (`UtilisateurService`), ne pas comparer ni stocker de nouveaux mots de passe en clair en production (utiliser un hachage sécurisé).

4. **Séparation des tâches (SoD) :**
   - Ne jamais contourner la règle métier interdisant à un utilisateur de valider, approuver ou régler un document qu'il a lui-même créé.

5. **Secrets & Configuration :**
   - Ne jamais commiter de mots de passe réels, clés API ou identifiants de base de données dans `persistence.xml` ou le code source (la datasource `java:jboss/datasources/MiniErpAchatsDS` est configurée côté WildFly).
