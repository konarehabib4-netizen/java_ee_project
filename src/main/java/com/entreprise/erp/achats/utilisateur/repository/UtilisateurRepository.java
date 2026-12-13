package com.entreprise.erp.achats.utilisateur.repository;

import com.entreprise.erp.achats.utilisateur.entity.Service;
import com.entreprise.erp.achats.utilisateur.entity.Utilisateur;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class UtilisateurRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Habib) : Implémenter les méthodes d'accès aux données Utilisateur et Service (F01)
}
