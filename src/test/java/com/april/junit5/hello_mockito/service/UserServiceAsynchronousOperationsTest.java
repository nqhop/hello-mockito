package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.callback.Callback;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

/**
 * <h2>2. Common Use Cases for Mockito</h2>
 *
 * <h3>2.4. Testing Asynchronous Operations</h3>
 *
 * <p>When testing code that performs asynchronous operations, Mockito can be
 * used to simulate async behavior and verify that the correct callbacks are
 * invoked.
 *
 * <h3>Purpose of This Test</h3>
 * <p>This test class verifies that {@link NotificationService} correctly
 * interacts with the asynchronous {@link EmailService} and handles callback
 * execution.
 *
 * <h3>Techniques Demonstrated</h3>
 * <ul>
 *   <li><b>{@code doAnswer(...)} for async simulation</b>:
 *       Intercepts method calls and manually triggers callback behavior.</li>
 *   <li><b>Callback invocation</b>:
 *       Simulates asynchronous success by calling {@code onSuccess(...)}.</li>
 *   <li><b>Interaction verification</b>:
 *       Ensures the async method is called with correct parameters.</li>
 * </ul>
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link EmailService} is mocked to simulate asynchronous execution.</li>
 *   <li>{@link NotificationService} is the class under test.</li>
 *   <li>The {@link Callback} is triggered manually to emulate async completion.</li>
 * </ul>
 *
 * <h3>Key Insight</h3>
 * <p>Asynchronous behavior can be tested in a synchronous way by controlling
 * callback execution with Mockito. This allows developers to verify logic
 * without relying on real threading or external systems.
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceAsynchronousOperationsTest {

    @Mock
    EmailService emailService;

    @Test
    void testAsynchronousEmailSending() {
        // Mock async email service
        doAnswer(invocation -> {
            String email = invocation.getArgument(0);
            Callback callback = invocation.getArgument(2);
            // Simulate async success
            callback.onSuccess("Email sent to " + email);
            return null;
        }).when(emailService).sendEmailAsync(anyString(), anyString(), any(Callback.class));

        NotificationService service = new NotificationService(emailService);

        boolean result = service.sendNotificationAsync("user@example.com", "Welcome!");

        assertTrue(result);
        verify(emailService).sendEmailAsync(eq("user@example.com"), eq("Welcome!"), any(Callback.class));
    }
}
