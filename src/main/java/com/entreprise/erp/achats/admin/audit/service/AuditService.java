package com.entreprise.erp.achats.admin.audit.service;

import java.util.List;

import com.entreprise.erp.achats.admin.audit.entity.JournalAudit;
import com.entreprise.erp.achats.admin.audit.repository.AuditRepository;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

@Stateless
public class AuditService {

    @EJB
    private AuditRepository auditRepository;

    public List<JournalAudit> listerTout() {
        return auditRepository.findAll();
    }

    public List<JournalAudit> listerParEntite(String entite, Long entiteId) {
        return auditRepository.findByEntite(entite, entiteId);
    }
}
