---
name: security-and-code-review
description: >-
  Checklist de revue de code, d'architecture et d'audit sécurité pour mini-erp-achats
  avant de commiter ou de fusionner une branche dans main.
---

# Revue de Code & Audit Sécurité (`mini-erp-achats`)

Utiliser ce skill pour relire une branche, un diff Git ou un module avant un merge sur `main`.

## Étapes

1. **Inspecter les changements :**
   - Exécuter `git status` et `git diff main...HEAD` (ou `git diff` pour les changements locaux).

2. **Contrôle Sécurité :**
   - Vérifier qu'aucune requête `createQuery` / `createNativeQuery` ne concatène de variables (tout doit passer par `setParameter`).
   - Vérifier qu'aucun écran `.xhtml` n'utilise `escape="false"` sur des données utilisateur.
   - Vérifier que les contrôles de rôle (`Role`) et la règle SoD ne sont pas contournés.
   - Vérifier l'absence de secrets ou identifiants codés en dur.

3. **Contrôle Architecture & Clean Code :**
   - Vérifier qu'aucun `Controller` n'injecte directement un `Repository`.
   - Vérifier l'utilisation de `BigDecimal`, `LocalDate`/`LocalDateTime` (pas de `Date` / `@Temporal`), et `serialVersionUID = 1L` sur les classes `Serializable`.
   - Vérifier la gestion de `MetierException` -> `FacesMessage` dans les contrôleurs.
   - Vérifier l'absence d'imports inutilisés et de code dupliqué.

4. **Validation build :**
   - Exécuter `mvn clean compile` et rapporter le résultat exact.
