package com.entreprise.erp.achats.admin.utilisateur.controller;

import java.io.Serializable;
import java.util.Optional;

import com.entreprise.erp.achats.admin.utilisateur.entity.Utilisateur;
import com.entreprise.erp.achats.admin.utilisateur.service.UtilisateurService;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named
@SessionScoped
public class SessionController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private UtilisateurService utilisateurService;

    private String email;
    private String motDePasse;
    private Utilisateur utilisateurConnecte;

    public String seConnecter() {
        Optional<Utilisateur> found = utilisateurService.authentifier(email, motDePasse);
        if (found.isPresent()) {
            utilisateurConnecte = found.get();
            return "/dashboard.xhtml?faces-redirect=true";
        }
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Identifiants invalides", null));
        return null;
    }

    public String seDeconnecter() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        utilisateurConnecte = null;
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isConnecte() {
        return utilisateurConnecte != null;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }
}
