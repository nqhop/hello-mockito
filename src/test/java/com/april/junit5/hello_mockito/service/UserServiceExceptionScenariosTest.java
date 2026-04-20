package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.entity.User;
import com.april.junit5.hello_mockito.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * <h2>2. Common Use Cases for Mockito</h2>
 *
 * <h3>2.3. Testing Exception Scenarios</h3>
 *
 * <p>Mockito makes it easy to test how application code behaves when
 * dependencies throw exceptions. This is essential for verifying
 * robustness and proper error handling in business logic.
 *
 * <h3>Purpose of This Test</h3>
 * <p>This test class validates how {@link UserService} reacts when
 * the {@link UserRepository} encounters a failure (e.g., database
 * connection issues).
 *
 * <h3>Techniques Demonstrated</h3>
 * <ul>
 *   <li><b>Exception stubbing</b>:
 *       Using Mockito to simulate failures from dependencies.</li>
 *   <li><b>{@code assertThrows}</b>:
 *       Verifying that the expected exception is propagated.</li>
 *   <li><b>Interaction verification</b>:
 *       Ensuring no unintended side effects occur after failure.</li>
 * </ul>
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link UserRepository} is mocked to throw a {@link RuntimeException}
 *       when saving a user.</li>
 *   <li>{@link UserService} is expected to propagate the exception.</li>
 *   <li>{@link EmailService} must <b>not</b> be invoked if the operation fails.</li>
 * </ul>
 *
 * <h3>Key Insight</h3>
 * <p>Testing exception scenarios ensures that failures in external systems
 * (e.g., databases, APIs) do not lead to inconsistent behavior or unintended
 * side effects in the application.
 */

@ExtendWith(MockitoExtension.class)
public class UserServiceExceptionScenariosTest {

    @Mock
    UserRepository userRepository;

    @Mock
    EmailService emailService;

    @Test
    void testDatabaseConnectionFailure() {
        // Simulate database failure (correct way for void method)
        doThrow(new RuntimeException("Database connection failed"))
                .when(userRepository)
                .save(any(User.class));

        UserService userService = new UserService(userRepository, emailService);

        // Verify exception handling
        assertThrows(RuntimeException.class, () -> {
            userService.registerUser("test@example.com", "Test User");
        });

        // Ensure email is not sent when database fails
        verify(emailService, never()).sendWelcomeEmail(anyString(), anyString());
    }
}
