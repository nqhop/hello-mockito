package com.april.junit5.hello_mockito.external;

import com.april.junit5.hello_mockito.dto.PaymentResult;

/**
 * External payment provider interface.
 *
 * <p>This is typically implemented by a third-party integration
 * (e.g., Stripe, PayPal). In tests, it will be mocked.
 */
public interface PaymentGateway {

    /**
     * Processes a payment.
     *
     * @param amount the payment amount
     * @param cardNumber the card number
     * @return the payment result
     */
    PaymentResult processPayment(double amount, String cardNumber);
}