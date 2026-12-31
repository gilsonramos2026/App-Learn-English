package br.com.learnenglish.service;

import br.com.learnenglish.exception.ApiException;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/** Envia pela API HTTPS da Brevo: hospedagens gratuitas costumam bloquear SMTP. */
@Component
@ConditionalOnProperty(name = "app.mail.mode", havingValue = "brevo")
public class BrevoEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(BrevoEmailSender.class);

    private final RestClient client;
    private final String from;

    public BrevoEmailSender(@Value("${app.mail.api-key}") String apiKey, @Value("${app.mail.from}") String from) {
        if (apiKey.isBlank() || from.isBlank()) {
            throw new IllegalStateException("Defina BREVO_API_KEY e MAIL_FROM, ou use APP_MAIL_MODE=log.");
        }
        this.client = RestClient.builder().baseUrl("https://api.brevo.com/v3").defaultHeader("api-key", apiKey).build();
        this.from = from;
    }

    @Override
    public void sendCode(String email, String code) {
        Map<String, Object> message = Map.of(
                "sender", Map.of("name", "English Path", "email", from),
                "to", List.of(Map.of("email", email)),
                "subject", "Seu código de acesso: " + code,
                "textContent", "Seu código do English Path é " + code + ". Ele vale por 5 minutos.");
        try {
            client.post().uri("/smtp/email").contentType(MediaType.APPLICATION_JSON).body(message)
                    .retrieve().toBodilessEntity();
        } catch (RestClientException exception) {
            log.error("Falha ao enviar o e-mail de acesso", exception);
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "Não foi possível enviar o e-mail. Tente mais tarde.");
        }
    }
}
