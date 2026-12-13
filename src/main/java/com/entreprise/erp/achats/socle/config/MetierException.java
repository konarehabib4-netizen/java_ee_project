package com.entreprise.erp.achats.socle.config;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class MetierException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public MetierException(String message) {
        super(message);
    }

    public MetierException(String message, Throwable cause) {
        super(message, cause);
    }
}
