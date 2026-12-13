package com.entreprise.erp.achats.achat.commande.repository;

import com.entreprise.erp.achats.achat.commande.entity.BonCommande;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class CommandeRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Didia) : Implémenter les méthodes d'accès aux données BonCommande (F07)
}
