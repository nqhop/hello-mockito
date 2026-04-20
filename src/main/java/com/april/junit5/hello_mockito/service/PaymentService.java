package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.external.AuditService;
import com.april.junit5.hello_mockito.external.PaymentGateway;
import com.april.junit5.hello_mockito.dto.PaymentResult;

/**
 * Service responsible for processing payments.
 *
 * <p>This class delegates payment execution to {@link PaymentGateway}
 * and records audit logs via {@link AuditService}.
 */
public class PaymentService {

    private final PaymentGateway paymentGateway;
    private final AuditService auditService;

    public PaymentService(PaymentGateway paymentGateway, AuditService auditService) {
        this.paymentGateway = paymentGateway;
        this.auditService = auditService;
    }

    /**
     * Processes a payment and records audit logs.
     *
     * <h2>Behavior</h2>
     * <ul>
     *   <li>If payment succeeds → log success</li>
     *   <li>If payment fails → log failure</li>
     * </ul>
     */
    public PaymentResult processPayment(double amount, String cardNumber) {

        PaymentResult result = paymentGateway.processPayment(amount, cardNumber);

        if (result.isSuccess()) {
            auditService.logPayment(amount, result.getTransactionId());
        } else {
            auditService.logPaymentFailure(amount, result.getTransactionId());
        }

        return result;
    }
}