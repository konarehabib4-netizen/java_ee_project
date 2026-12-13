# Instructions GitHub Copilot — `mini-erp-achats`

Respecter toutes les règles définies dans `AGENTS.md` à la racine du projet :

- **Stack :** Java 21, Jakarta EE 11 (`jakarta.*`, jamais `javax.*`), JSF / PrimeFaces 14, JPA 3.2 (JTA `miniErpAchatsPU`), JUnit 5 + Mockito.
- **Architecture :** `entity` → `repository` (`@Stateless` + `EntityManager`, pas de `JpaRepository`) → `dto`/`transformer` → `service` (`@Stateless`, pas de `@Transactional` Spring) → `controller` (`@Named`, `@ViewScoped`/`@SessionScoped`, jamais injecter un `Repository` directement) → `.xhtml`.
- **Types :** `BigDecimal` pour les montants, `LocalDate`/`LocalDateTime` pour les dates (jamais `Date`/`@Temporal`), `serialVersionUID = 1L` sur toute classe `Serializable`.
- **Sécurité :** requêtes JPQL paramétrées (`setParameter`), jamais `escape="false"` en JSF sur données utilisateur, vérification `Role` et SoD côté serveur, aucun secret codé en dur.
- **Périmètre :** ne modifier que les fichiers du module assigné (`TODO (<Prénom>)`) et valider avec `mvn clean test`.
