package com.entreprise.erp.achats.devis.repository;

import com.entreprise.erp.achats.devis.entity.Devis;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class DevisRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Didia) : Implémenter les méthodes d'accès aux données Devis (F06)
}
