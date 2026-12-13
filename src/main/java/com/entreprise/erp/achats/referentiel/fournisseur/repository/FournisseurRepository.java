package com.entreprise.erp.achats.referentiel.fournisseur.repository;

import com.entreprise.erp.achats.referentiel.fournisseur.entity.Fournisseur;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class FournisseurRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Habib) : Implémenter les méthodes d'accès aux données Fournisseur (F03)
}
