package com.entreprise.erp.achats.admin.validation.controller;

import java.io.Serializable;
import java.util.List;

import com.entreprise.erp.achats.admin.utilisateur.controller.SessionController;
import com.entreprise.erp.achats.admin.validation.entity.Validation;
import com.entreprise.erp.achats.admin.validation.service.ValidationService;
import com.entreprise.erp.achats.socle.entity.enums.Decision;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class ValidationController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private ValidationService validationService;

    @Inject
    private SessionController sessionController;

    private List<Validation> enAttente;
    private String commentaire;

    @PostConstruct
    public void init() {
        enAttente = validationService.listerEnAttente();
    }

    public void approuver(Long validationId) {
        validationService.statuer(validationId, Decision.APPROUVE, commentaire,
                sessionController.getUtilisateurConnecte());
        enAttente = validationService.listerEnAttente();
    }

    public void rejeter(Long validationId) {
        validationService.statuer(validationId, Decision.REJETE, commentaire,
                sessionController.getUtilisateurConnecte());
        enAttente = validationService.listerEnAttente();
    }

    public List<Validation> getEnAttente() {
        return enAttente;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}
