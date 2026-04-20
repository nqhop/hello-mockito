package com.april.junit5.hello_mockito.service;

import com.april.junit5.hello_mockito.callback.Callback;

/**
 * Service responsible for sending emails asynchronously.
 *
 * <p>In production, this might call an external system.
 * In tests, it will be mocked.
 */
public interface EmailService {
    boolean sendWelcomeEmail(String email, String name);
    boolean sendVerificationEmail(String email, String verificationCode);

    /**
     * Sends an email asynchronously.
     *
     * @param email recipient email
     * @param content message content
     * @param callback callback to notify result
     */
    void sendEmailAsync(String email, String content, Callback callback);

}