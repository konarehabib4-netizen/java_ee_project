package com.entreprise.erp.achats.referentiel.article.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "articles")
public class Article implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 60)
    private String reference;

    @NotBlank
    @Column(nullable = false, length = 200)
    private String designation;

    @NotBlank
    @Column(nullable = false, length = 30)
    private String unite;

    @Column(precision = 15, scale = 2)
    private BigDecimal prixIndicatif;

    public Article() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public BigDecimal getPrixIndicatif() {
        return prixIndicatif;
    }

    public void setPrixIndicatif(BigDecimal prixIndicatif) {
        this.prixIndicatif = prixIndicatif;
    }
}
