package br.com.learnenglish.dto.request;

import br.com.learnenglish.model.enums.QuestionType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Map;

public record QuestionForm(

        @NotNull(message = "Escolha a fase.")
        Long phaseId,

        @NotNull(message = "Escolha o tipo.")
        QuestionType type,

        @NotBlank(message = "Informe o enunciado.")
        @Size(max = 300, message = "Enunciado longo demais.")
        String prompt,

        @NotNull(message = "Informe as alternativas.")
        @Size(min = 4, max = 4, message = "São 4 alternativas.")
        List<@NotBlank(message = "Preencha todas as alternativas.")
        @Size(max = 150, message = "Alternativa longa demais.")
                String> options,

        @NotNull(message = "Marque a correta.")
        @Min(value = 0, message = "Alternativa inválida.")
        @Max(value = 3, message = "Alternativa inválida.")
        Integer correctIndex,

        @NotBlank(message = "Informe a frase completa.")
        @Size(max = 300, message = "Frase longa demais.")
        String fullSentence,

        @NotBlank(message = "Informe a tradução.")
        @Size(max = 300, message = "Tradução longa demais.")
        String translation,

        @NotBlank(message = "Informe a explicação.")
        @Size(max = 500, message = "Explicação longa demais.")
        String explanation,

        @Size(max = 40, message = "Envie no máximo 40 palavras.")
        Map<@Size(max = 60, message = "Palavra longa demais.")
                String,
                @NotBlank(message = "Informe a tradução da palavra.")
                @Size(max = 100, message = "Tradução da palavra longa demais.")
                        String> words) {
}
