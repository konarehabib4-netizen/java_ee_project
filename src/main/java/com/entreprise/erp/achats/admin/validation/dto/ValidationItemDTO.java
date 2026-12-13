package com.entreprise.erp.achats.admin.validation.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.entreprise.erp.achats.socle.entity.enums.Decision;

public class ValidationItemDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long validationId;
    private Long documentId;
    private String documentNumero;
    private BigDecimal montantTotal;
    private int niveau;
    private Decision decision;
    private String commentaire;
    private LocalDateTime dateDecision;
    private String creeParNom;

    public Long getValidationId() {
        return validationId;
    }

    public void setValidationId(Long validationId) {
        this.validationId = validationId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getDocumentNumero() {
        return documentNumero;
    }

    public void setDocumentNumero(String documentNumero) {
        this.documentNumero = documentNumero;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public Decision getDecision() {
        return decision;
    }

    public void setDecision(Decision decision) {
        this.decision = decision;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDateTime getDateDecision() {
        return dateDecision;
    }

    public void setDateDecision(LocalDateTime dateDecision) {
        this.dateDecision = dateDecision;
    }

    public String getCreeParNom() {
        return creeParNom;
    }

    public void setCreeParNom(String creeParNom) {
        this.creeParNom = creeParNom;
    }
}
