package com.entreprise.erp.achats.facture.repository;

import com.entreprise.erp.achats.facture.entity.Facture;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class FactureRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Ashley) : Implémenter les méthodes d'accès aux données Facture (F09, F10)
}
