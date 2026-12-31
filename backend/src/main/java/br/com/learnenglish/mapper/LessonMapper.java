package br.com.learnenglish.mapper;

import br.com.learnenglish.dto.response.AdminQuestion;
import br.com.learnenglish.dto.response.LessonResponse;
import br.com.learnenglish.dto.response.PhaseResponse;
import br.com.learnenglish.dto.response.QuestionResponse;
import br.com.learnenglish.model.entity.Lesson;
import br.com.learnenglish.model.entity.Phase;
import br.com.learnenglish.model.entity.Question;
import br.com.learnenglish.model.entity.ScoreRules;
import org.springframework.stereotype.Component;

@Component
public class LessonMapper {

    public PhaseResponse toPhase(
            Phase phase,
            boolean unlocked,
            boolean completed,
            int bestScore) {
        return new PhaseResponse(
                phase.getId(),
                phase.getLevel(),
                phase.getPosition(),
                phase.getTitle(),
                phase.getIcon(),
                unlocked,
                completed,
                bestScore,
                ScoreRules.stars(bestScore)
        );
    }

    public LessonResponse toLesson(
            Lesson lesson,
            QuestionResponse question) {
        boolean review = lesson.isReview();
        return new LessonResponse(lesson.getId(), review ? "Revisão de erros" :
                lesson.getPhase().getTitle(),
                review,
                lesson.getPosition(),
                lesson.getQuestionIds().size(),
                lesson.getCorrectCount(),
                lesson.getXpEarned(),
                review ? 0 :
                        ScoreRules.stars(lesson.getCorrectCount()),
                lesson.isFinished(),
                question);
    }

    public AdminQuestion toAdmin(Question question) {
        return new AdminQuestion(
                question.getId(),
                question.getPhaseId(),
                question.getType(),
                question.getPrompt(),
                question.getOptions(),
                question.getCorrectIndex(),
                question.getFullSentence(),
                question.getTranslation(),
                question.getExplanation());
    }
}
