package com.entreprise.erp.achats.admin.validation.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.entreprise.erp.achats.admin.audit.AuditEvent;
import com.entreprise.erp.achats.admin.utilisateur.entity.Utilisateur;
import com.entreprise.erp.achats.admin.validation.entity.SeuilValidation;
import com.entreprise.erp.achats.admin.validation.entity.Validation;
import com.entreprise.erp.achats.admin.validation.repository.ValidationRepository;
import com.entreprise.erp.achats.socle.config.MetierException;
import com.entreprise.erp.achats.socle.entity.DocumentValidable;
import com.entreprise.erp.achats.socle.entity.enums.Decision;
import com.entreprise.erp.achats.socle.entity.enums.TypeDocument;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

@Stateless
public class ValidationService {

    @EJB
    private ValidationRepository validationRepository;

    @Inject
    private Event<AuditEvent> auditEvent;

    public void initialiserCircuit(DocumentValidable document, TypeDocument typeDocument) {
        BigDecimal montant = document.getMontantTotal();
        List<SeuilValidation> seuils = validationRepository.findSeuilsByType(typeDocument);
        for (SeuilValidation seuil : seuils) {
            boolean auDessusMin = montant.compareTo(seuil.getMontantMin()) >= 0;
            if (auDessusMin) {
                Validation v = new Validation();
                v.setDocument(document);
                v.setNiveau(seuil.getNiveau());
                v.setDecision(Decision.EN_ATTENTE);
                validationRepository.save(v);
            }
        }
    }

    public void statuer(Long validationId, Decision decision, String commentaire, Utilisateur valideur) {
        Validation v = validationRepository.findById(validationId);
        if (v == null) {
            throw new MetierException("Étape de validation introuvable.");
        }
        // Règle impérative de séparation des tâches (SoD)
        if (v.getDocument().getCreePar().getId().equals(valideur.getId())) {
            throw new MetierException("Violation SoD : vous ne pouvez pas valider votre propre document.");
        }
        if (decision == Decision.REJETE && (commentaire == null || commentaire.isBlank())) {
            throw new MetierException("Un commentaire est obligatoire en cas de rejet.");
        }
        v.setDecision(decision);
        v.setCommentaire(commentaire);
        v.setDateDecision(LocalDateTime.now());
        v.setValideur(valideur);
        validationRepository.save(v);

        auditEvent.fire(new AuditEvent("Validation", v.getId(), decision.name(),
                "Validation niveau " + v.getNiveau() + " sur " + v.getDocument().getNumero(), valideur));
    }

    public List<Validation> listerEnAttente() {
        return validationRepository.findEnAttente();
    }

    public List<SeuilValidation> listerSeuils() {
        return validationRepository.findAllSeuils();
    }

    public SeuilValidation enregistrerSeuil(SeuilValidation seuil) {
        return validationRepository.saveSeuil(seuil);
    }
}
