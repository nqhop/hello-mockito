package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

/**
 * <h2>2. Common Use Cases for Mockito</h2>
 *
 * <h3>2.6. Testing with Multiple Mock Interactions</h3>
 *
 * <p>This use case demonstrates how Mockito can simulate multiple interactions
 * with mock objects, especially when the same method is called multiple times
 * with different outcomes.</p>
 *
 * <h3>Purpose of This Test</h3>
 * <p>This test verifies how {@link UserService} behaves when the same dependency
 * method is invoked multiple times with different return values, simulating
 * a change in system state.</p>
 *
 * <h3>Techniques Demonstrated</h3>
 * <ul>
 *   <li><b>Sequential stubbing</b>:
 *       Using {@code thenReturn(...).thenReturn(...)} to define different results
 *       for consecutive method calls.</li>
 *   <li><b>Multiple interactions</b>:
 *       Testing how the system reacts across multiple invocations.</li>
 *   <li><b>Interaction count verification</b>:
 *       Using {@code verify(..., times(n))} to ensure correct number of calls.</li>
 * </ul>
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link UserRepository#emailExists(String)} is stubbed to return
 *       {@code false} on the first call and {@code true} on the second call.</li>
 *   <li>This simulates a scenario where the email is initially available,
 *       but becomes unavailable after registration.</li>
 *   <li>The first user registration succeeds.</li>
 *   <li>The second registration with the same email fails.</li>
 *   <li>Verifies that {@code emailExists(...)} is called twice.</li>
 *   <li>Verifies that {@code sendWelcomeEmail(...)} is called only once.</li>
 * </ul>
 *
 * <h3>Key Insight</h3>
 * <p>Mockito allows simulation of state changes across multiple method calls,
 * making it possible to test workflows and behaviors that depend on previous
 * interactions.</p>
 *
 * <h3>Important Note</h3>
 * <p>Sequential stubbing is order-sensitive. The return values are consumed
 * in the order they are defined.</p>
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceMultipleMockInteractionTest {

    @Mock
    EmailService emailService;
    @Mock
    UserRepository userRepository;

    @Test
    void testMultipleUserOperations() {
        UserService userService = new UserService(userRepository, emailService);

        // Setup multiple return values
        when(userRepository.emailExists(anyString()))
                .thenReturn(false)  // First check: email available
                .thenReturn(true);  // Second check: email now exists

        when(emailService.sendWelcomeEmail(anyString(), anyString()))
                .thenReturn(true);

        // First registration should succeed
        assertTrue(userService.registerUser("user1@example.com", "User One"));

        // Second registration with same email should fail
        assertFalse(userService.registerUser("user1@example.com", "User Two"));

        // Verify call order and count
        verify(userRepository, times(2)).emailExists("user1@example.com");
        verify(emailService, times(1)).sendWelcomeEmail(anyString(), anyString());
    }
}
