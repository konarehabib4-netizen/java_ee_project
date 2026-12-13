package com.entreprise.erp.achats.commande.entity;

import com.entreprise.erp.achats.commun.entity.DocumentValidable;
import com.entreprise.erp.achats.devis.entity.Devis;
import com.entreprise.erp.achats.fournisseur.entity.Fournisseur;
import com.entreprise.erp.achats.commun.entity.enums.StatutBC;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "bons_commande")
@PrimaryKeyJoinColumn(name = "id")
public class BonCommande extends DocumentValidable {

    @Temporal(TemporalType.DATE)
    private Date dateLivraisonPrevue;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatutBC statut = StatutBC.BROUILLON;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "devis_id", nullable = false, unique = true)
    private Devis devis;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "fournisseur_id", nullable = false)
    private Fournisseur fournisseur;

    @OneToMany(mappedBy = "bonCommande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignes = new ArrayList<>();

    public Date getDateLivraisonPrevue() {
        return dateLivraisonPrevue;
    }

    public void setDateLivraisonPrevue(Date dateLivraisonPrevue) {
        this.dateLivraisonPrevue = dateLivraisonPrevue;
    }

    public StatutBC getStatut() {
        return statut;
    }

    public void setStatut(StatutBC statut) {
        this.statut = statut;
    }

    public Devis getDevis() {
        return devis;
    }

    public void setDevis(Devis devis) {
        this.devis = devis;
    }

    public Fournisseur getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }

    public List<LigneCommande> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommande> lignes) {
        this.lignes = lignes;
    }
}
