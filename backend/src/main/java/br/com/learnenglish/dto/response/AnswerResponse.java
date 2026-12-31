package br.com.learnenglish.dto.response;

import java.util.Map;

public record AnswerResponse(
        boolean correct,
        boolean almost,
        int correctIndex,
        String fullSentence,
        String translation,
        String explanation,
        Map<String, String> glossary,
        LessonResponse lesson
) {
}
