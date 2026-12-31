package br.com.learnenglish.service;

import br.com.learnenglish.exception.ApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.mail.mode", havingValue = "smtp")
public class BrevoEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(BrevoEmailSender.class);

    private final JavaMailSender mailSender;
    private final String from;

    public BrevoEmailSender(
            JavaMailSender mailSender,
            @Value("${app.mail.from:}") String from) {
        if (from.isBlank()) {
            throw new IllegalStateException("Defina MAIL_FROM ou use APP_MAIL_MODE=log.");
        }
        this.mailSender = mailSender;
        this.from = from;
    }

    @Override
    public void sendCode(String email, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("English Path <" + from + ">");
        message.setTo(email);
        message.setSubject("Seu código de acesso: " + code);
        message.setText("Seu código do English Path é " + code + ". Ele vale por 5 minutos.");
        try {
            mailSender.send(message);
        } catch (MailException exception) {
            log.error("Falha ao enviar o e-mail de acesso via SMTP", exception);
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "Não foi possível enviar o e-mail. Tente mais tarde.");
        }
    }
}