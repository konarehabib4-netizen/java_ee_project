package com.entreprise.erp.achats.admin.utilisateur.service;

import com.entreprise.erp.achats.admin.utilisateur.repository.UtilisateurRepository;
import com.entreprise.erp.achats.admin.utilisateur.entity.Utilisateur;
import jakarta.ejb.Stateless;
import java.util.Optional;

@Stateless
public class UtilisateurService {

    public Optional<Utilisateur> authentifier(String email, String motDePasse) {
        // TODO (Habib) : Implémenter l'authentification via UtilisateurRepository (F01)
        return Optional.empty();
    }

    // TODO (Habib) : Implémenter CRUD comptes, rôles, services et activation/désactivation (F01)
}
