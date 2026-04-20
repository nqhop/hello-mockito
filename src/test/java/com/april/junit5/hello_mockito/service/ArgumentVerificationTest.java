package com.april.junit5.hello_mockito.service;

import org.junit.jupiter.api.Test;
import com.april.junit5.hello_mockito.entity.User;
import com.april.junit5.hello_mockito.repository.UserRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;

/**
 * <h2>2. Common Use Cases for Mockito</h2>
 *
 * <h3>2.2. Argument Verification and Capturing</h3>
 *
 * <p>Mockito provides powerful argument verification capabilities to ensure
 * that methods are invoked with the correct parameters.
 *
 * <p>This test class demonstrates how to verify and inspect arguments passed
 * to mocked dependencies in order to validate business logic.
 *
 * <h3>Techniques Demonstrated</h3>
 * <ul>
 *   <li><b>Exact argument verification</b>:
 *       Ensures methods are called with precise expected values.</li>
 *   <li><b>Argument matchers ({@code argThat})</b>:
 *       Allows flexible validation of complex objects.</li>
 *   <li><b>ArgumentCaptor</b>:
 *       Captures arguments for detailed inspection and assertions.</li>
 * </ul>
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link UserService} is the class under test.</li>
 *   <li>{@link UserRepository} and {@link EmailService} are mocked dependencies.</li>
 *   <li>Verifies that the correct {@link User} object is created and passed
 *       to the repository.</li>
 *   <li>Ensures business rules (e.g., new users are unverified) are enforced.</li>
 * </ul>
 *
 * <h3>Key Insight</h3>
 * <p>Argument verification is essential when testing data transformation,
 * object construction, and business rules before interacting with dependencies.
 */

@ExtendWith(MockitoExtension.class)
public class ArgumentVerificationTest {

    @Mock
    UserRepository userRepository;

    @Mock
    EmailService emailService;

    @Test
    void testArgumentVerification() {
        UserService userService = new UserService(userRepository, emailService);

        userService.registerUser("john@example.com", "John Doe");

        // Verify exact parameters
        verify(emailService).sendWelcomeEmail("john@example.com", "John Doe");

        // Verify with argument matchers
        verify(userRepository).save(argThat(user ->
                user.getEmail().equals("john@example.com") &&
                        user.getName().equals("John Doe")
        ));

        // Capture arguments for complex verification
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        User capturedUser = userCaptor.getValue();
        assertEquals("john@example.com", capturedUser.getEmail());
        assertFalse(capturedUser.isVerified()); // New users start unverified
    }
}
