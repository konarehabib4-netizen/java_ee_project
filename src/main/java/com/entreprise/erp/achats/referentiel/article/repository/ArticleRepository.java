package com.entreprise.erp.achats.referentiel.article.repository;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class ArticleRepository {

    @PersistenceContext(unitName = "miniErpAchatsPU")
    private EntityManager em;

    // TODO (Habib) : Implémenter les méthodes d'accès aux données Article (F03)
}
