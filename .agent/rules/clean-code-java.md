---
description: Règles de Clean Code Java et JSF pour le projet mini-erp-achats.
---

# Clean Code — `mini-erp-achats`

1. **Fonctions courtes et ciblées :**
   - Chaque méthode doit avoir une responsabilité unique, une imbrication faible et utiliser des retours anticipés (*early returns*) pour les cas d'erreur ou de garde.
   - Extraire toute logique dupliquée dans une méthode ou classe utilitaire partagée.

2. **Gestion explicite des erreurs :**
   - Dans les services : valider les préconditions et lever `MetierException` avec un message clair en français.
   - Dans les contrôleurs JSF : capturer `MetierException` et afficher le message à l'utilisateur via `FacesContext.getCurrentInstance().addMessage(...)` (`FacesMessage.SEVERITY_ERROR`). Ne jamais avaler silencieusement une exception.

3. **Propreté du code :**
   - Aucun import inutilisé, aucune variable morte, aucun `System.out.println` (utiliser un logger ou `AuditEvent` si pertinent).
   - Préserver les commentaires et `TODO (<Nom>)` des autres modules non concernés par la tâche en cours.
   - Toujours vérifier la compilation avec `mvn clean compile` après modification.
