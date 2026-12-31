package br.com.learnenglish.service;

import br.com.learnenglish.exception.ApiException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/** Envia pela API HTTPS da Mailjet: hospedagens gratuitas costumam bloquear SMTP. */
@Component
@ConditionalOnProperty(name = "app.mail.mode", havingValue = "mailjet")
public class BrevoEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(BrevoEmailSender.class);

    private final RestClient client;
    private final String from;

    public BrevoEmailSender(
            @Value("${app.mail.api-key:}") String apiKey,
            @Value("${app.mail.secret-key:}") String secretKey,
            @Value("${app.mail.from:}") String from) {
        if (apiKey.isBlank() || secretKey.isBlank() || from.isBlank()) {
            throw new IllegalStateException("Defina MAILJET_API_KEY, MAILJET_SECRET_KEY e MAIL_FROM, ou use APP_MAIL_MODE=log.");
        }
        String basicAuth = Base64.getEncoder().encodeToString((apiKey + ":" + secretKey).getBytes(StandardCharsets.UTF_8));
        this.client = RestClient.builder()
                .baseUrl("https://mailjet.com")
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Basic " + basicAuth)
                .build();
        this.from = from;
    }

    @Override
    public void sendCode(String email, String code) {
        Map<String, Object> message = Map.of(
                "Messages", List.of(Map.of(
                        "From", Map.of("Email", from, "Name", "English Path"),
                        "To", List.of(Map.of("Email", email)),
                        "Subject", "Seu código de acesso: " + code,
                        "TextPart", "Seu código do English Path é " + code + ". Ele vale por 5 minutos.")));
        try {
            client.post().uri("/send").contentType(MediaType.APPLICATION_JSON).body(message)
                    .retrieve().toBodilessEntity();
        } catch (RestClientException exception) {
            log.error("Falha ao enviar o e-mail de acesso via Mailjet", exception);
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "Não foi possível enviar o e-mail. Tente mais tarde.");
        }
    }
}

