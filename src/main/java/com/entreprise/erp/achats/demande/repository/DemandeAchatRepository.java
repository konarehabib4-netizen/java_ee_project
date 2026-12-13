package com.entreprise.erp.achats.demande.repository;

import com.entreprise.erp.achats.demande.entity.DemandeAchat;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class DemandeAchatRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Cherif) : Implémenter les méthodes d'accès aux données pour DemandeAchat (F04)
}
