package br.com.learnenglish.dto.response;

import br.com.learnenglish.model.enums.ExerciseMode;
import br.com.learnenglish.model.enums.QuestionType;
import java.util.List;
import java.util.Map;

/** Sem gabarito. "audio" só vem no exercício de ouvir. */
public record QuestionResponse(
        Long id,
        QuestionType type,
        ExerciseMode mode,
        String prompt,
        List<String> options,
        List<String> words,
        String audio,
        Map<String, String> glossary
) {
}
