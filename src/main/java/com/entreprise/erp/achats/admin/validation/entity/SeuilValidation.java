package com.entreprise.erp.achats.admin.validation.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import com.entreprise.erp.achats.socle.entity.enums.Role;
import com.entreprise.erp.achats.socle.entity.enums.TypeDocument;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "seuils_validation")
public class SeuilValidation implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TypeDocument typeDocument;

    @NotNull
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal montantMin = BigDecimal.ZERO;

    @Column(precision = 18, scale = 2)
    private BigDecimal montantMax;

    @Min(1)
    @Column(nullable = false)
    private int niveau;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Role roleRequis;

    @Min(1)
    @Column(nullable = false)
    private int nbDevisMinimum = 1;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TypeDocument getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(TypeDocument typeDocument) {
        this.typeDocument = typeDocument;
    }

    public BigDecimal getMontantMin() {
        return montantMin;
    }

    public void setMontantMin(BigDecimal montantMin) {
        this.montantMin = montantMin;
    }

    public BigDecimal getMontantMax() {
        return montantMax;
    }

    public void setMontantMax(BigDecimal montantMax) {
        this.montantMax = montantMax;
    }

    public int getNiveau() {
        return niveau;
    }

    public void setNiveau(int niveau) {
        this.niveau = niveau;
    }

    public Role getRoleRequis() {
        return roleRequis;
    }

    public void setRoleRequis(Role roleRequis) {
        this.roleRequis = roleRequis;
    }

    public int getNbDevisMinimum() {
        return nbDevisMinimum;
    }

    public void setNbDevisMinimum(int nbDevisMinimum) {
        this.nbDevisMinimum = nbDevisMinimum;
    }
}
