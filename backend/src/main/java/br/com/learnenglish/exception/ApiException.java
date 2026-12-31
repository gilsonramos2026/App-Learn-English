package br.com.learnenglish.exception;

import org.springframework.http.HttpStatus;

/** Erro de negocio. A mensagem, em portugues, e exibida ao usuario. */
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
