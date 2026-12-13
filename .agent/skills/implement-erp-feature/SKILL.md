---
name: implement-erp-feature
description: >-
  Procédure complète pour implémenter une fonctionnalité (F01 à F11) dans mini-erp-achats
  en respectant l'architecture Jakarta EE, le Clean Code et la sécurité.
---

# Implémenter une fonctionnalité dans `mini-erp-achats`

Utiliser ce skill lorsqu'un développeur demande d'implémenter un module ou un `TODO (<Nom>)` existant.

## Étapes

1. **Identifier le périmètre :**
   - Rechercher `TODO (<Nom>)` ou la fonctionnalité (`F01`..`F11`) dans `src/main/java` et `src/main/webapp`.
   - Vérifier les entités JPA concernées et les enums dans `socle/entity/enums/`.
   - Ne pas modifier les fichiers d'un autre module sans demande explicite.

2. **Implémenter couche par couche (de bas en haut) :**
   - **Repository (`@Stateless`) :** écrire les requêtes JPQL avec `em` et des paramètres nommés (`setParameter`).
   - **DTO & Transformer :** définir les champs `Serializable` (avec `serialVersionUID = 1L`, `BigDecimal`, `LocalDate`/`LocalDateTime`) et les méthodes `toDTO` / `toEntity`.
   - **Service (`@Stateless`) :** implémenter les règles métier, lever `MetierException` en cas d'invalidité, émettre `AuditEvent` pour les actions critiques, et appeler `ValidationService` si le document est soumis à validation.
   - **Controller (`@Named`, `@ViewScoped`) :** appeler uniquement le `Service`, capturer `MetierException` et afficher les `FacesMessage`.
   - **Vue `.xhtml` :** utiliser `/WEB-INF/templates/layout.xhtml` et les composants PrimeFaces sans `escape="false"`.

3. **Vérifier :**
   - Lancer `mvn clean compile` et confirmer 0 erreur et 0 warning.
