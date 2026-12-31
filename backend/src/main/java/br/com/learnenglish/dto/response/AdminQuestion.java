package br.com.learnenglish.dto.response;

import br.com.learnenglish.model.enums.QuestionType;
import java.util.List;

public record AdminQuestion(
        Long id,
        Long phaseId,
        QuestionType type,
        String prompt,
        List<String> options,
        int correctIndex,
        String fullSentence,
        String translation,
        String explanation
) {
}
