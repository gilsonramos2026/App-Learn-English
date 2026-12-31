package br.com.learnenglish.service;

import br.com.learnenglish.exception.ApiException;
import java.net.http.HttpClient;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
@ConditionalOnProperty(name = "app.mail.mode", havingValue = "webhook")
public class BrevoEmailSender implements EmailSender {

    private static final Logger log = LoggerFactory.getLogger(BrevoEmailSender.class);

    private final RestClient client;

    public BrevoEmailSender(@Value("${app.mail.webhook-url:}") String webhookUrl) {
        if (webhookUrl.isBlank()) {
            throw new IllegalStateException("Defina GMAIL_WEBHOOK_URL ou use APP_MAIL_MODE=log.");
        }
        HttpClient httpClient = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        this.client = RestClient.builder()
                .baseUrl(webhookUrl)
                .requestFactory(new JdkClientHttpRequestFactory(httpClient))
                .build();
    }

    @Override
    public void sendCode(String email, String code) {
        Map<String, String> payload = Map.of(
                "to", email,
                "subject", "Seu código de acesso: " + code,
                "text", "Seu código do English Path é " + code + ". Ele vale por 5 minutos.");
        try {
            client.post().contentType(MediaType.APPLICATION_JSON).body(payload)
                    .retrieve().toBodilessEntity();
        } catch (RestClientException exception) {
            log.error("Falha ao enviar o e-mail de acesso via Google Apps Script", exception);
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "Não foi possível enviar o e-mail. Tente mais tarde.");
        }
    }
}