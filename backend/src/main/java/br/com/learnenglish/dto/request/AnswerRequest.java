package br.com.learnenglish.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Múltipla escolha envia optionIndex; montar, ouvir e falar enviam text. */
public record AnswerRequest(

        @NotNull(message = "Informe a pergunta.")
        Long questionId,

        @Min(value = 0, message = "Alternativa inválida.") @Max(value = 3, message = "Alternativa inválida.")
        Integer optionIndex,

        @Size(max = 300, message = "Resposta longa demais.")
        String text) {
}
