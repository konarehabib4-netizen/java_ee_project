---
name: security-and-code-review
description: >-
  Checklist complète de revue de code, d'architecture et d'audit sécurité (OWASP / Jakarta EE 11)
  pour mini-erp-achats avant de commiter ou de fusionner une branche dans main.
---

# Revue de Code & Audit Sécurité (`mini-erp-achats`)

Utiliser ce skill pour relire une branche, un diff Git ou un module avant un merge sur `main`.

## 1. Inspecter les changements
- Exécuter `git status` et `git diff main...HEAD` (ou `git diff` pour les changements locaux).
- Vérifier qu'aucun fichier hors du périmètre assigné (`TODO (<Nom>)`) n'a été modifié sans accord.

## 2. Audit Sécurité (OWASP / Jakarta EE 11)
- **Injections JPQL / SQL :** aucune concaténation de variables dans `em.createQuery(...)` ou `em.createNativeQuery(...)` ; tous les paramètres doivent passer par `setParameter(...)`.
- **XSS (JSF / PrimeFaces) :** aucun `escape="false"` sur des données saisies par un utilisateur (`h:outputText`, `p:outputLabel`, `#{...}` échappent par défaut).
- **Contrôle d'accès côté serveur (RBAC & IDOR) :**
  - Ne jamais se fier uniquement au masquage UI (`rendered="..."`) dans `.xhtml`.
  - Vérifier le `Role` et la propriété du document côté serveur (`Service` / `Controller`) avant toute action sensible (administration, validation, règlement, suppression).
  - Vérifier que les routes privées restent couvertes par `AuthFilter`.
- **Séparation des tâches (SoD) :** vérifier qu'un utilisateur ne peut jamais valider, approuver ou régler un document qu'il a lui-même créé.
- **Authentification, Mots de passe & Session :**
  - Ne pas stocker ni comparer de nouveaux mots de passe en clair (hachage sécurisé requis dans `UtilisateurService`).
  - Vérifier l'invalidation de session à la déconnexion (`invalidateSession()`).
  - Aucun mot de passe, clé ou token dans les logs, `JournalAudit` ou `persistence.xml`.
- **Validation des entrées :** vérifier les contraintes Bean Validation (`@NotNull`, `@NotBlank`, `@Min`, `@DecimalMin`) et que les montants/quantités ne sont pas négatifs.

## 3. Contrôle Architecture & Clean Code
- Aucun `Controller` n'injecte directement un `Repository` (toujours passer par le `Service`).
- Utilisation exclusive de `BigDecimal` (montants), `LocalDate`/`LocalDateTime` (dates, jamais `Date` ni `@Temporal`), et `serialVersionUID = 1L` sur les classes `Serializable`.
- Gestion explicite de `MetierException` → `FacesMessage` dans les contrôleurs.
- Émission d'`AuditEvent` sur les actions métier critiques.
- Zéro import inutilisé, zéro `System.out.println`, zéro code dupliqué.

## 4. Validation build & tests
- Exécuter `mvn clean test` et confirmer que tous les tests passent sans erreur ni warning.
