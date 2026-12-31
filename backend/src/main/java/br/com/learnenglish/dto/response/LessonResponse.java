package br.com.learnenglish.dto.response;

import java.util.UUID;

public record LessonResponse(
        UUID id,
        String phaseTitle,
        boolean review,
        int position,
        int total,
        int correctCount,
        int xpEarned,
        int stars,
        boolean finished,
        QuestionResponse question
) {
}
