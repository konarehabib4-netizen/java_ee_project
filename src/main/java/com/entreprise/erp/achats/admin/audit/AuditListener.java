package com.entreprise.erp.achats.admin.audit;

import java.time.LocalDateTime;

import com.entreprise.erp.achats.admin.audit.entity.JournalAudit;
import com.entreprise.erp.achats.admin.audit.repository.AuditRepository;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;

@ApplicationScoped
public class AuditListener {

    @EJB
    private AuditRepository auditRepository;

    public void onAuditEvent(@Observes(during = TransactionPhase.AFTER_SUCCESS) AuditEvent event) {
        JournalAudit entry = new JournalAudit();
        entry.setEntite(event.getEntite());
        entry.setEntiteId(event.getEntiteId());
        entry.setAction(event.getAction());
        entry.setDetails(event.getDetails());
        entry.setEffectuePar(event.getUtilisateur());
        entry.setDateAction(LocalDateTime.now());
        auditRepository.save(entry);
    }
}
