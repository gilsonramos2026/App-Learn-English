package br.com.learnenglish.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** SOMENTE DESENVOLVIMENTO: escreve o código no log. */
@Component
@ConditionalOnProperty(name = "app.mail.mode", havingValue = "log")
public class LogEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(LogEmailSender.class);

    @Override
    public void sendCode(String email, String code) {
        log.warn("[DESENVOLVIMENTO] Código de acesso para {}: {}", email, code);
    }
}
