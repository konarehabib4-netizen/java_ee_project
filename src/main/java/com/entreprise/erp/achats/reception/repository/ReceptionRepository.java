package com.entreprise.erp.achats.reception.repository;

import com.entreprise.erp.achats.reception.entity.Reception;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ReceptionRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Ashley) : Implémenter les méthodes d'accès aux données Reception (F08)
}
