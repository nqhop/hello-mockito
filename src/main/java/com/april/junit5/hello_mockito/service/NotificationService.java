package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.callback.Callback;

/**
 * Service responsible for sending notifications.
 *
 * <p>This class delegates email sending to {@link EmailService}
 * and reacts to async callbacks.
 */
public class NotificationService {

    private final EmailService emailService;

    public NotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * Sends a notification asynchronously.
     *
     * <p>Returns true if the async call is triggered successfully.
     * Actual success is handled via callback.
     */
    public boolean sendNotificationAsync(String email, String message) {

        emailService.sendEmailAsync(email, message, new Callback() {
            @Override
            public void onSuccess(String result) {
                // In real system: log or update status
                System.out.println("SUCCESS: " + result);
            }

            @Override
            public void onFailure(Exception exception) {
                // Handle failure (log, retry, etc.)
                System.err.println("FAILED: " + exception.getMessage());
            }
        });

        // For simplicity: assume request always sent successfully
        return true;
    }
}