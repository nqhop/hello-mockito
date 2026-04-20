package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.external.AuditService;
import com.april.junit5.hello_mockito.external.PaymentGateway;
import com.april.junit5.hello_mockito.dto.PaymentResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * <h2>2. Common Use Cases for Mockito</h2>

 * <h3>2.1. Testing Services with External Dependencies</h3>
 *
 * <p>Mockito is commonly used to test classes that depend on external systems
 * such as databases, web services, or file systems.
 *
 * <p>Instead of invoking real external components, Mockito allows developers
 * to replace them with mock objects, enabling fast, reliable, and isolated tests.
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link PaymentGateway} simulates an external payment provider.</li>
 *   <li>{@link AuditService} simulates a logging/auditing system.</li>
 *   <li>{@link PaymentService} is the class under test.</li>
 * </ul>
 *
 * <h3>Testing Strategy</h3>
 * <ul>
 *   <li>Mock external dependencies using {@code @Mock}.</li>
 *   <li>Define behavior using {@code when(...)} (stubbing).</li>
 *   <li>Verify interactions using {@code verify(...)}.</li>
 *   <li>Focus only on business logic, not external systems.</li>
 * </ul>
 *
 * <h3>Benefits</h3>
 * <ul>
 *   <li>Tests run faster (no real I/O).</li>
 *   <li>Tests are deterministic and reliable.</li>
 *   <li>Easy to simulate edge cases (failures, exceptions).</li>
 * </ul>
 */
@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    PaymentGateway paymentGateway;

    @Mock
    AuditService auditService;

    @Test
    void testSuccessfulPayment() {
        // Arrange
        when(paymentGateway.processPayment(anyDouble(), anyString()))
                .thenReturn(new PaymentResult(true, "TX123"));

        PaymentService service = new PaymentService(paymentGateway, auditService);

        // Act
        PaymentResult result = service.processPayment(100.0, "4111111111111111");

        // Assert
        assertTrue(result.isSuccess());
        assertEquals("TX123", result.getTransactionId());

        // Verify audit was called
        verify(auditService).logPayment(eq(100.0), eq("TX123"));
    }

    @Test
    void testPaymentFailure() {
        // Test error handling
        when(paymentGateway.processPayment(anyDouble(), anyString()))
                .thenReturn(new PaymentResult(false, "DECLINED"));

        PaymentService service = new PaymentService(paymentGateway, auditService);

        PaymentResult result = service.processPayment(100.0, "4111111111111111");

        assertFalse(result.isSuccess());
        verify(auditService).logPaymentFailure(eq(100.0), eq("DECLINED"));
    }
}