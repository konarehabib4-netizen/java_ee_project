package com.entreprise.erp.achats.admin.audit;

import java.io.Serializable;

import com.entreprise.erp.achats.admin.utilisateur.entity.Utilisateur;

public class AuditEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String entite;
    private final Long entiteId;
    private final String action;
    private final String details;
    private final Utilisateur utilisateur;

    public AuditEvent(String entite, Long entiteId, String action, String details, Utilisateur utilisateur) {
        this.entite = entite;
        this.entiteId = entiteId;
        this.action = action;
        this.details = details;
        this.utilisateur = utilisateur;
    }

    public String getEntite() {
        return entite;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public String getAction() {
        return action;
    }

    public String getDetails() {
        return details;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
}
