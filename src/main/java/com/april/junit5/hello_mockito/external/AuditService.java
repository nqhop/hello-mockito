package com.april.junit5.hello_mockito.external;

/**
 * side-effect.
 * Service responsible for logging payment activities.
 */
public interface AuditService {

    /**
     * Logs a successful payment.
     */
    void logPayment(double amount, String transactionId);

    /**
     * Logs a failed payment.
     */
    void logPaymentFailure(double amount, String reason);
}