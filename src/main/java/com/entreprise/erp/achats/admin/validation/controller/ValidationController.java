package com.entreprise.erp.achats.admin.validation.controller;

import java.io.Serializable;
import java.util.List;

import com.entreprise.erp.achats.admin.utilisateur.controller.SessionController;
import com.entreprise.erp.achats.admin.validation.entity.Validation;
import com.entreprise.erp.achats.admin.validation.service.ValidationService;
import com.entreprise.erp.achats.socle.config.MetierException;
import com.entreprise.erp.achats.socle.entity.enums.Decision;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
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
        statuer(validationId, Decision.APPROUVE, "Validation approuvée.");
    }

    public void rejeter(Long validationId) {
        statuer(validationId, Decision.REJETE, "Validation rejetée.");
    }

    private void statuer(Long validationId, Decision decision, String messageSucces) {
        FacesContext context = FacesContext.getCurrentInstance();
        try {
            validationService.statuer(validationId, decision, commentaire,
                    sessionController.getUtilisateurConnecte());
            commentaire = null;
            enAttente = validationService.listerEnAttente();
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, messageSucces, null));
        } catch (MetierException e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
        }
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
