package com.april.junit5.hello_mockito.service;


import org.junit.jupiter.api.Test;
import com.april.junit5.hello_mockito.repository.UserRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * <h2>2. Common Use Cases for Mockito</h2>
 *
 * <h3>2.5. Partial Mocking with Spies</h3>
 *
 * <p>Mockito allows partial mocking through the use of <b>spies</b>, where a real
 * object is used but specific methods can be selectively overridden.
 *
 * <p>This approach is useful when you want to test real business logic while
 * controlling the behavior of certain internal methods.
 *
 * <h3>Purpose of This Test</h3>
 * <p>This test verifies how {@link UserService} behaves when one of its internal
 * methods is overridden using a Mockito spy.
 *
 * <h3>Techniques Demonstrated</h3>
 * <ul>
 *   <li><b>{@code spy(...)}:</b> Creates a partial mock of a real object. So Mockito can intercept certain methods</li>
 *   <li><b>{@code doReturn(...).when(...)}</b>:
 *       Overrides specific method behavior without calling the real method.</li>
 *   <li><b>Real method execution</b>:
 *       All non-mocked methods retain their original implementation.</li>
 *   <li><b>Interaction verification</b>:
 *       Ensures that the overridden method is invoked as expected.</li>
 * </ul>
 *
 * <h3>Applied in This Test</h3>
 * <ul>
 *   <li>{@link UserService} is partially mocked using a spy.</li>
 *   <li>The method {@code isValidEmail(...)} is overridden to return {@code true}.</li>
 *   <li>The {@code registerUser(...)} method executes real logic.</li>
 *   <li>Verifies that {@code isValidEmail(...)} is invoked during execution.</li>
 * </ul>
 *
 * <h3>Important Note</h3>
 * <p>When using spies, prefer {@code doReturn(...).when(...)} instead of
 * {@code when(...).thenReturn(...)} to avoid unintended execution of real methods.
 *
 * <h3>Key Insight</h3>
 * <p>Partial mocking is powerful but should be used carefully. Frequent use of
 * spies may indicate that the class under test has too many responsibilities
 * and could benefit from better design or separation of concerns.
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceOverrideSpecificMethodsTest {

    @Mock
    UserRepository userRepository;

    @Mock
    EmailService emailService;

    @Test
    void testUserServiceWithSpy() {
        // Create a spy of the real UserService
        // So now userService = real logic + method overrided
        UserService userService = spy(new UserService(userRepository, emailService));

        // Mock only specific methods. In this case always return true
        doReturn(true).when(userService).isValidEmail("test@example.com");

        when(emailService.sendWelcomeEmail("test@example.com", "Test User"))
                .thenReturn(true);

        // Real method calls will work, but isValidEmail is mocked
        boolean result = userService.registerUser("test@example.com", "Test User");

        assertTrue(result);
        verify(userService).isValidEmail("test@example.com");
    }
}
