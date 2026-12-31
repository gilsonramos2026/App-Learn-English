package br.com.learnenglish.service;

public interface EmailSender {
    void sendCode(
            String email,
            String code);
}
