package com.entreprise.erp.achats.admin.audit.controller;

import java.io.Serializable;
import java.util.List;

import com.entreprise.erp.achats.admin.audit.entity.JournalAudit;
import com.entreprise.erp.achats.admin.audit.service.AuditService;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named
@ViewScoped
public class AuditController implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private AuditService auditService;

    private List<JournalAudit> journaux;

    @PostConstruct
    public void init() {
        journaux = auditService.listerTout();
    }

    public List<JournalAudit> getJournaux() {
        return journaux;
    }
}
