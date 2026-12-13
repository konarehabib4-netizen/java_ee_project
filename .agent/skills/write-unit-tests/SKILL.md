---
name: write-unit-tests
description: >-
  Procédure pour écrire des tests unitaires JUnit 5 et Mockito sur les services métier
  de mini-erp-achats et vérifier le build avec mvn clean test.
---

# Écrire des Tests Unitaires (`JUnit 5 + Mockito`)

Utiliser ce skill après avoir implémenté ou modifié un `@Stateless` Service métier (`F01`..`F11`).

## Étapes

1. **Créer la classe de test miroir :**
   - Emplacement : `src/test/java/com/entreprise/erp/achats/<domaine>/<module>/service/<Nom>ServiceTest.java`.
   - Annoter avec `@ExtendWith(MockitoExtension.class)`.
   - Mocker les dépendances (`@Mock` sur le `Repository`, `Event<AuditEvent>`, `ValidationService`, `NumeroGenerator`) et injecter dans `@InjectMocks` sur le `Service`.

2. **Couvrir au minimum 3 types de cas :**
   - **Cas nominal :** comportement attendu, calculs `BigDecimal` exacts, appel à `repository.save(...)` et `auditEvent.fire(...)`.
   - **Cas d'erreur métier :** précondition non respectée levant `MetierException` (avec `verify(..., never()).save(...)`).
   - **Cas sécurité / SoD / RBAC (si applicable) :** refus d'auto-validation ou action non autorisée.

3. **Exécuter et valider :**
   - Lancer `mvn clean test`.
   - Vérifier que 100 % des tests passent (`Failures: 0, Errors: 0, Skipped: 0`).
