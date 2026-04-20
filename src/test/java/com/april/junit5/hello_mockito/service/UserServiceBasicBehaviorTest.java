package com.april.junit5.hello_mockito.service;


import com.april.junit5.hello_mockito.entity.User;
import com.april.junit5.hello_mockito.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * <h2>1. Creating Mock Objects with the Mockito API</h2>
 *
 * <p>Mockito provides multiple ways to create and initialize mock objects
 * for use in unit tests.
 *
 * <h3>Using {@link org.junit.jupiter.api.extension.ExtendWith @ExtendWith} with MockitoExtension</h3>
 * <ul>
 *     <li>Annotate the test class with
 *         {@code @ExtendWith(MockitoExtension.class)}.</li>
 *     <li>Use {@code @Mock} on fields to declare mock dependencies.</li>
 *     <li>{@code MockitoExtension} automatically initializes all
 *         {@code @Mock} annotated fields.
 *         <ul>
 *           <li>This is equivalent to calling
 *               {@code MockitoAnnotations.openMocks(this)} behind the scenes.</li>
 *         </ul>
 *     </li>
 *   </ul>
 *
 * <h3>Using {@code @Mock} with Manual Initialization</h3>
 * <ul>
 *   <li>Declare mocks using {@code @Mock} annotation.</li>
 *   <li>Manually initialize them by calling
 *       {@code MockitoAnnotations.openMocks(this)} in a setup method
 *       (e.g., {@code @BeforeEach}).</li>
 * </ul>
 *
 * <h3>Recommendation</h3>
 * <p>The {@code MockitoExtension} approach is preferred for JUnit 5
 * as it reduces boilerplate and ensures proper lifecycle management.
 */

@ExtendWith(MockitoExtension.class)
class UserServiceBasicBehaviorTest {

    @Mock
    UserRepository userRepository;

    @Mock
    EmailService emailService;

    @Test
    void testSuccessfulUserRegistration() {
        // Arrange: Configure mock behavior
        when(userRepository.emailExists("john@example.com")).thenReturn(false);
        when(emailService.sendWelcomeEmail("john@example.com", "John")).thenReturn(true);

        UserService userService = new UserService(userRepository, emailService);

        // Act: Execute the method under test
        boolean result = userService.registerUser("john@example.com", "John");

        // Assert: Verify the outcome
        assertTrue(result);

        // Verify interactions with mocks
        verify(userRepository).save(any(User.class));
        verify(emailService).sendWelcomeEmail("john@example.com", "John");
    }

    @Test
    void testUserRegistrationWithExistingEmail() {
        // Arrange: User already exists
        when(userRepository.emailExists("existing@example.com")).thenReturn(true);

        UserService userService = new UserService(userRepository, emailService);

        // Act & Assert
        assertFalse(userService.registerUser("existing@example.com", "Jane"));
    }
}