package br.com.learnenglish.service;

import br.com.learnenglish.dto.request.AnswerRequest;
import br.com.learnenglish.dto.response.AnswerResponse;
import br.com.learnenglish.dto.response.LessonResponse;
import br.com.learnenglish.dto.response.QuestionResponse;
import br.com.learnenglish.exception.ApiException;
import br.com.learnenglish.mapper.LessonMapper;
import br.com.learnenglish.model.entity.DailyActivity;
import br.com.learnenglish.model.enums.ExerciseMode;
import br.com.learnenglish.model.entity.Lesson;
import br.com.learnenglish.model.entity.Mistake;
import br.com.learnenglish.model.entity.Phase;
import br.com.learnenglish.model.entity.PhaseProgress;
import br.com.learnenglish.model.entity.Player;
import br.com.learnenglish.model.entity.Question;
import br.com.learnenglish.model.enums.QuestionType;
import br.com.learnenglish.model.entity.ScoreRules;
import br.com.learnenglish.repository.DailyActivityRepository;
import br.com.learnenglish.repository.LessonRepository;
import br.com.learnenglish.repository.MistakeRepository;
import br.com.learnenglish.repository.PhaseProgressRepository;
import br.com.learnenglish.repository.PhaseRepository;
import br.com.learnenglish.repository.PlayerRepository;
import br.com.learnenglish.repository.QuestionRepository;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LessonService {

    private final LessonRepository lessons;
    private final PhaseRepository phases;
    private final QuestionRepository questions;
    private final PhaseProgressRepository progress;
    private final PlayerRepository players;
    private final MistakeRepository mistakes;
    private final DailyActivityRepository activities;
    private final Glossary glossary;
    private final LessonMapper mapper;
    private final Clock clock;

    public LessonService(LessonRepository lessons, PhaseRepository phases, QuestionRepository questions,
                         PhaseProgressRepository progress, PlayerRepository players, MistakeRepository mistakes,
                         DailyActivityRepository activities, Glossary glossary, LessonMapper mapper, Clock clock) {
        this.lessons = lessons;
        this.phases = phases;
        this.questions = questions;
        this.progress = progress;
        this.players = players;
        this.mistakes = mistakes;
        this.activities = activities;
        this.glossary = glossary;
        this.mapper = mapper;
        this.clock = clock;
    }

    public LessonResponse start(UUID playerId, Long phaseId) {
        Phase phase = phases.findById(phaseId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Fase não encontrada."));
        if (!isUnlocked(playerId, phase)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Conclua a fase anterior para liberar esta.");
        }
        List<Long> ids = new ArrayList<>();
        for (Question question : questions.findByPhaseIdAndActiveTrue(phaseId)) ids.add(question.getId());
        return create(playerId, phase, ids);
    }

    public LessonResponse startReview(UUID playerId) {
        List<Long> wrong = mistakes.findByPlayerId(playerId).stream().map(Mistake::getQuestionId).toList();
        List<Long> ids = new ArrayList<>(questions.findAllById(wrong).stream()
                .filter(Question::isActive).map(Question::getId).toList());
        if (ids.isEmpty()) throw new ApiException(HttpStatus.CONFLICT, "Você não tem erros para revisar.");
        return create(playerId, null, ids);
    }

    public AnswerResponse answer(UUID playerId, UUID lessonId, AnswerRequest request) {
        Lesson lesson = lessons.findById(lessonId)
                .filter(found -> found.getPlayerId().equals(playerId))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lição não encontrada."));
        if (lesson.isFinished()) throw new ApiException(HttpStatus.CONFLICT, "Essa lição já foi concluída.");

        Question question = currentQuestion(lesson);
        if (!question.getId().equals(request.questionId())) {
            throw new ApiException(HttpStatus.CONFLICT, "Essa pergunta já foi respondida.");
        }
        Verdict verdict = judge(lesson, question, request);
        boolean correct = verdict != Verdict.WRONG;
        remember(playerId, question.getId(), correct);
        lesson.register(correct);
        if (lesson.isFinished()) finish(lesson);
        lessons.flush();

        return new AnswerResponse(correct, verdict == Verdict.ALMOST, question.getCorrectIndex(), question.getFullSentence(),
                question.getTranslation(), question.getExplanation(),
                glossary.lookup(List.of(question.getFullSentence())), toResponse(lesson));
    }

    private LessonResponse create(UUID playerId, Phase phase, List<Long> ids) {
        Collections.shuffle(ids);
        List<Long> drawn = ids.subList(0, Math.min(ids.size(), ScoreRules.QUESTIONS_PER_LESSON));
        return toResponse(lessons.save(new Lesson(playerId, phase, drawn)));
    }

    private Verdict judge(Lesson lesson, Question question, AnswerRequest request) {
        String sentence = question.getFullSentence();
        ExerciseMode mode = Exercises.modeFor(lesson.getPosition(), question.getType(), sentence);
        if (mode == ExerciseMode.CHOICE) {
            if (request.optionIndex() == null) {
                throw new ApiException(HttpStatus.BAD_REQUEST, "Escolha uma alternativa.");
            }
            return verdict(question.getCorrectIndex() == request.optionIndex());
        }
        if (request.text() == null) throw new ApiException(HttpStatus.BAD_REQUEST, "Envie a sua resposta.");
        return switch (mode) {
            case LISTEN -> TextMatcher.compareTyped(sentence, request.text());
            case SPEAK -> verdict(TextMatcher.closeEnough(sentence, request.text()));
            default -> verdict(TextMatcher.sameSentence(sentence, request.text()));
        };
    }

    private static Verdict verdict(boolean correct) {
        return correct ? Verdict.EXACT : Verdict.WRONG;
    }

    private void remember(UUID playerId, Long questionId, boolean correct) {
        var existing = mistakes.findByPlayerIdAndQuestionId(playerId, questionId);
        if (correct) existing.ifPresent(mistakes::delete);
        else if (existing.isEmpty()) mistakes.save(new Mistake(playerId, questionId));
    }

    private void finish(Lesson lesson) {
        int xp = lesson.isReview() ? lesson.getCorrectCount() * ScoreRules.REVIEW_XP_PER_ANSWER : record(lesson);
        lesson.reward(xp);

        LocalDate today = LocalDate.now(clock);
        Player player = players.findById(lesson.getPlayerId()).orElseThrow();
        player.addXp(xp);
        player.study(today);
        DailyActivity activity = activities.findByPlayerIdAndStudyDate(player.getId(), today)
                .orElseGet(() -> new DailyActivity(player.getId(), today));
        activity.addXp(xp);
        activities.save(activity);
    }

    private int record(Lesson lesson) {
        Phase phase = lesson.getPhase();
        PhaseProgress record = progress.findByPlayerIdAndPhaseId(lesson.getPlayerId(), phase.getId())
                .orElseGet(() -> new PhaseProgress(lesson.getPlayerId(), phase.getId()));
        int xp = ScoreRules.earnedXp(lesson.getCorrectCount(), record.getBestScore(), phase.getLevel());
        record.record(lesson.getCorrectCount());
        progress.save(record);
        return xp;
    }

    /** Terminar a fase anterior, com qualquer nota, libera a próxima. */
    private boolean isUnlocked(UUID playerId, Phase phase) {
        return phases.findByPosition(phase.getPosition() - 1)
                .map(previous -> progress.findByPlayerIdAndPhaseId(playerId, previous.getId()).isPresent())
                .orElse(true);
    }

    private Question currentQuestion(Lesson lesson) {
        return questions.findById(lesson.getQuestionIds().get(lesson.getPosition())).orElseThrow();
    }

    private LessonResponse toResponse(Lesson lesson) {
        return mapper.toLesson(lesson, lesson.isFinished() ? null : present(lesson, currentQuestion(lesson)));
    }

    /** Monta a pergunta de acordo com o formato, sem entregar o gabarito. */
    private QuestionResponse present(Lesson lesson, Question question) {
        String sentence = question.getFullSentence();
        ExerciseMode mode = Exercises.modeFor(lesson.getPosition(), question.getType(), sentence);
        String prompt = question.getPrompt();
        List<String> options = List.of();
        List<String> words = List.of();
        String audio = null;
        Map<String, String> hints = Map.of();

        switch (mode) {
            case CHOICE -> {
                options = question.getOptions();
                List<String> english = new ArrayList<>(List.of(prompt));
                if (question.getType() == QuestionType.COMPLETE) english.addAll(options);
                // nas figuras, traduzir as opções entregaria a resposta
                if (question.getType() != QuestionType.PICTURE) hints = glossary.lookup(english);
            }
            case BUILD -> {
                prompt = question.getTranslation();
                words = Exercises.tiles(sentence, lesson.getId().getLeastSignificantBits() + question.getId());
            }
            case LISTEN -> {
                prompt = "";
                audio = sentence;
            }
            case SPEAK -> {
                prompt = sentence;
                hints = glossary.lookup(List.of(sentence));
            }
        }
        return new QuestionResponse(question.getId(), question.getType(), mode, prompt, options, words, audio, hints);
    }
}
