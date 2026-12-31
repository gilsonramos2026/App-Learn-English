package br.com.learnenglish.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record VerifyRequest(
        @NotBlank(message = "Informe o e-mail.")
        @Email(message = "Informe um e-mail válido.")
        @Size(max = 120, message = "O e-mail pode ter até 120 caracteres.")
        String email,

        @NotBlank(message = "Informe o código.")
        @Pattern(regexp = "[0-9]{6}", message = "O código tem 6 dígitos.")
        String code,

        @Size(max = 30, message = "O apelido pode ter até 30 caracteres.")
        String nickname) {
}
