package com.entreprise.erp.achats.achat.demande.entity;

import java.util.ArrayList;
import java.util.List;

import com.entreprise.erp.achats.socle.entity.DocumentValidable;
import com.entreprise.erp.achats.socle.entity.enums.StatutDA;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "demandes_achat")
@PrimaryKeyJoinColumn(name = "id")
public class DemandeAchat extends DocumentValidable {

    private static final long serialVersionUID = 1L;

    @NotBlank
    @Column(nullable = false, length = 500)
    private String motif;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatutDA statut = StatutDA.BROUILLON;

    @OneToMany(mappedBy = "demandeAchat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneDemande> lignes = new ArrayList<>();

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public StatutDA getStatut() {
        return statut;
    }

    public void setStatut(StatutDA statut) {
        this.statut = statut;
    }

    public List<LigneDemande> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneDemande> lignes) {
        this.lignes = lignes;
    }
}
