---
description: Règles d'architecture Jakarta EE 11 et conventions package-by-feature pour mini-erp-achats.
---

# Architecture Jakarta EE — `mini-erp-achats`

1. **Séparation stricte en couches (package-by-feature) :**
   - `entity` : entités JPA pures (`jakarta.persistence.*`). Ne pas y mettre de logique métier complexe.
   - `repository` : EJB `@Stateless` injectant `@PersistenceContext(unitName = "miniErpAchatsPU") private EntityManager em;`. Uniquement de l'accès aux données (pas de Spring Data `JpaRepository`, pas de logique métier).
   - `dto` & `transformer` : objets `Serializable` destinés aux vues JSF et conversion bidirectionnelle `Entity <-> DTO`.
   - `service` : EJB `@Stateless` portant la logique métier, les transitions d'états et les transactions JTA (ne pas ajouter `@Transactional` Spring).
   - `controller` : backing beans JSF (`@Named`, `@ViewScoped` ou `@SessionScoped`, `implements Serializable`). **Ne jamais injecter un `Repository` directement dans un `Controller`** : passer par le `Service`.
   - `webapp/pages/**/*.xhtml` : vues JSF / PrimeFaces utilisant le template `/WEB-INF/templates/layout.xhtml`.

2. **Types imposés :**
   - Montants financiers : toujours `java.math.BigDecimal` (jamais `double` ou `float`).
   - Dates : toujours `java.time.LocalDate` ou `java.time.LocalDateTime` (jamais `java.util.Date` ni `@Temporal` qui est déprécié en JPA 3.2).
   - Sérialisation : toute classe `Serializable` (entités, DTOs, contrôleurs, exceptions) doit déclarer `private static final long serialVersionUID = 1L;`.

3. **Réutilisation obligatoire du socle :**
   - Erreurs métier : lever `MetierException` dans les services.
   - Journalisation : injecter `@Inject private Event<AuditEvent> auditEvent;` et émettre un `AuditEvent` lors des actions critiques.
   - Validation multi-niveaux : déléguer à `ValidationService`.

4. **Travail en équipe :**
   - Ne pas modifier les entités partagées ni les modules d'un autre collaborateur sans coordination préalable.
