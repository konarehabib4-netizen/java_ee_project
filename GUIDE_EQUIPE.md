# Guide d'équipe — Mini-ERP Achats & Fournisseurs (P2P)

Ce document explique comment démarrer le projet en local, comment fonctionne l'architecture Jakarta EE (sans `application.properties`) et quels fichiers chaque membre de l'équipe doit compléter.

---

## 1. Prérequis & Stack technique

- **Java :** JDK 21
- **Serveur d'applications :** WildFly 33+ (Jakarta EE 11)
- **Build :** Maven (`mvn clean package`)
- **UI :** Jakarta Faces (JSF) + PrimeFaces 14 + template `WEB-INF/templates/layout.xhtml`
- **Base de données :** JPA / Hibernate géré par WildFly via JTA (`persistence.xml`)
- **PDF :** OpenPDF (`com.github.librepdf:openpdf`)

---

## 2. Configuration de la base de données (pas d'`application.properties`)

Contrairement à Spring Boot, il n'y a **pas** de fichier `application.properties`.

1. **Côté code :** `src/main/resources/META-INF/persistence.xml` référence déjà la datasource JTA :
   ```xml
   <jta-data-source>java:jboss/datasources/MiniErpAchatsDS</jta-data-source>
   ```
   Hibernate crée et met à jour les tables automatiquement au démarrage (`jakarta.persistence.schema-generation.database.action = update`).

2. **Côté serveur (à faire une fois sur votre WildFly local) :**
   - Créez votre base de données (PostgreSQL, MySQL ou H2).
   - Ajoutez le driver JDBC dans WildFly et déclarez la datasource **`java:jboss/datasources/MiniErpAchatsDS`** dans `standalone.xml` (ou via `jboss-cli.sh`).

3. **Données initiales au premier démarrage :**
   `DataInitializer.java` crée automatiquement au premier lancement :
   - Le service `Direction Générale`
   - Le compte admin : **`admin@entreprise.local`** / **`admin123`**

---

## 3. Architecture & Conventions du projet

Chaque module suit toujours les mêmes couches (de bas en haut) :

1. **`entity`** : Entités JPA déjà en place.
   - Montants en **`BigDecimal`** (jamais `double`/`float`).
   - Dates en **`LocalDate`** ou **`LocalDateTime`** (ne pas utiliser `java.util.Date` ni `@Temporal`).
   - Toutes les classes `Serializable` doivent déclarer `private static final long serialVersionUID = 1L;`.
2. **`repository`** : EJB `@Stateless` utilisant `EntityManager` injecté par `@PersistenceContext(unitName = "miniErpAchatsPU")`.
   - Pas de `JpaRepository` (Spring Data) : utiliser `em.persist()`, `em.merge()`, `em.find()`, `em.createQuery(...)`.
3. **`dto` & `transformer`** : Objets `Serializable` pour la vue JSF + conversion `Entity <-> DTO`.
4. **`service`** : EJB `@Stateless` portant la logique métier.
   - Les transactions JTA sont automatiques sur les `@Stateless` (pas besoin de `@Transactional`).
   - En cas d'erreur métier, lever `new MetierException("Message clair")`.
   - Pour tracer une action dans le journal d'audit : injecter `@Inject private Event<AuditEvent> auditEvent;` et appeler `auditEvent.fire(...)`.
   - Pour les validations multi-niveaux : réutiliser `ValidationService` (déjà implémenté).
5. **`controller`** : Backing beans JSF (`@Named`, `@ViewScoped` ou `@SessionScoped`, `implements Serializable`).
6. **`webapp/pages/.../*.xhtml`** : Pages JSF/PrimeFaces utilisant le layout commun `WEB-INF/templates/layout.xhtml`.

---

## 4. Répartition des fonctionnalités par membre

Recherchez `TODO (<VotreNom>)` dans Eclipse (`Ctrl+H` / `Cmd+H` > *File Search*) pour retrouver instantanément tous vos points d'entrée.

### Habib — Administration & Référentiel (`F01`, `F02`, `F03`)
- **Utilisateurs, rôles & services (`F01`) :**
  - `admin/utilisateur/repository/UtilisateurRepository.java`
  - `admin/utilisateur/service/UtilisateurService.java` *(inclut l'authentification utilisée par `SessionController`)*
  - `admin/utilisateur/controller/AdminController.java`
  - `webapp/pages/admin/utilisateurs.xhtml`
- **Seuils de validation (`F02`) :**
  - `admin/utilisateur/controller/AdminController.java`
  - `webapp/pages/admin/seuils.xhtml`
- **Catalogue Articles & Fournisseurs (`F03`) :**
  - `referentiel/article/` (`ArticleRepository`, `ArticleService`, `ArticleController`) + `webapp/pages/referentiel/articles.xhtml`
  - `referentiel/fournisseur/` (`FournisseurRepository`, `FournisseurService`, `FournisseurController`) + `webapp/pages/referentiel/fournisseurs.xhtml`

### Cherif — Demandes d'Achat, Numérotation & Dashboard (`F04`, `F11`)
- **Numérotation séquentielle (`DA`, `BC`, `REC`) :**
  - `socle/util/NumeroGenerator.java`
- **Demandes d'Achat (`F04`) :**
  - `achat/demande/dto/` (`DemandeAchatDTO`, `LigneDemandeDTO`)
  - `achat/demande/repository/DemandeAchatRepository.java`
  - `achat/demande/transformer/DemandeAchatTransformer.java`
  - `achat/demande/service/DemandeAchatService.java`
  - `achat/demande/controller/DemandeAchatController.java`
  - `webapp/pages/achat/demandes.xhtml` & `demande-detail.xhtml`
- **Tableau de bord (`F11`) :**
  - `achat/demande/controller/DashboardController.java`
  - `webapp/dashboard.xhtml`

### Didia — Devis, Bons de Commande & Export PDF (`F06`, `F07`)
- **Devis & Comparatif (`F06`) :**
  - `achat/devis/dto/DevisDTO.java`
  - `achat/devis/repository/DevisRepository.java`
  - `achat/devis/transformer/DevisTransformer.java`
  - `achat/devis/service/DevisService.java`
  - `achat/devis/controller/DevisController.java`
  - `webapp/pages/achat/devis-comparatif.xhtml`
- **Bons de Commande & PDF (`F07`) :**
  - `achat/commande/dto/BonCommandeDTO.java`
  - `achat/commande/repository/CommandeRepository.java`
  - `achat/commande/transformer/CommandeTransformer.java`
  - `achat/commande/service/CommandeService.java`
  - `achat/commande/controller/CommandeController.java`
  - `socle/util/PdfExportService.java`
  - `webapp/pages/achat/commandes.xhtml` & `commande-detail.xhtml`

### Ashley — Réceptions, Facturation & Règlement (`F08`, `F09`, `F10`)
- **Réceptions marchandises (`F08`) :**
  - `logistique/reception/dto/ReceptionDTO.java`
  - `logistique/reception/repository/ReceptionRepository.java`
  - `logistique/reception/transformer/ReceptionTransformer.java`
  - `logistique/reception/service/ReceptionService.java`
  - `logistique/reception/controller/ReceptionController.java`
  - `webapp/pages/logistique/receptions.xhtml`
- **Factures, Rapprochement 3 voies & Règlement (`F09`, `F10`) :**
  - `finance/facture/dto/FactureDTO.java`
  - `finance/facture/repository/FactureRepository.java`
  - `finance/facture/transformer/FactureTransformer.java`
  - `finance/facture/service/FactureService.java`
  - `finance/facture/controller/FactureController.java`
  - `webapp/pages/finance/factures.xhtml`

---

## 5. Workflow Git & Build conseillé

1. Créer une branche par fonctionnalité depuis `main` :
   ```bash
   git checkout -b feat/F04-demandes-achat
   ```
2. Vérifier que le projet compile avant de commit/push :
   ```bash
   mvn clean package
   ```
3. Déployer `target/mini-erp-achats.war` sur WildFly pour tester les écrans.
4. Ouvrir une Pull Request vers `main` une fois la fonctionnalité testée (éviter de modifier les fichiers des autres modules sans coordination).
