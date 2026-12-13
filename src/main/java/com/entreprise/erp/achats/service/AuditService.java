package com.entreprise.erp.achats.service;

import com.entreprise.erp.achats.entity.JournalAudit;
import com.entreprise.erp.achats.repository.AuditRepository;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import java.util.List;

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
