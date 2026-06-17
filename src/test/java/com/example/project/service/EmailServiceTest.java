package com.example.project.service;

import com.example.project.model.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(Boolean.class))).thenReturn(helper);
    }

    @Test
    void sendHtmlEmail_ToNull_ThrowsMessagingException() {
        // Arrange
        String[] to = null;
        String[] cc = new String[0];
        String[] bcc = new String[0];
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    void sendHtmlEmail_ToEmptyArray_ThrowsMessagingException() {
        // Arrange
        String[] to = new String[0];
        String[] cc = new String[0];
        String[] bcc = new String[0];
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    void sendHtmlEmail_CcNull_ThrowsNoException() {
        // Arrange
        String[] to = new String[0];
        String[] cc = null;
        String[] bcc = new String[0];
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }

    @Test
    void sendHtmlEmail_BccNull_ThrowsNoException() {
        // Arrange
        String[] to = new String[0];
        String[] cc = new String[0];
        String[] bcc = null;
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);
    }

    @Test
    void sendHtmlEmail_ValidInput_SendsEmail() {
        // Arrange
        String[] to = new String[]{"test@example.com"};
        String[] cc = new String[]{"cc@example.com"};
        String[] bcc = new String[]{"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
    }

    @Test
    void sendHtmlEmail_FromConfiguredUsername_SetsFromAddress() {
        // Arrange
        String[] to = new String[]{"test@example.com"};
        String[] cc = new String[]{"cc@example.com"};
        String[] bcc = new String[]{"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verify(helper).setFrom("configured-username");
    }

    @Test
    void sendHtmlEmail_FromNull_DoesNotSetFromAddress() {
        // Arrange
        String[] to = new String[]{"test@example.com"};
        String[] cc = new String[]{"cc@example.com"};
        String[] bcc = new String[]{"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Mock mailFrom to be null
        when(emailService.mailFrom).thenReturn(null);

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verify(helper, never()).setFrom(any());
    }
}