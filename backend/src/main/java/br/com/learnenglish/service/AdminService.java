package br.com.learnenglish.service;

import br.com.learnenglish.dto.response.AdminQuestion;
import br.com.learnenglish.dto.request.QuestionForm;
import br.com.learnenglish.exception.ApiException;
import br.com.learnenglish.mapper.LessonMapper;
import br.com.learnenglish.model.entity.Player;
import br.com.learnenglish.model.entity.Question;
import br.com.learnenglish.model.entity.ScoreRules;
import br.com.learnenglish.model.entity.WordTranslation;
import br.com.learnenglish.repository.WordTranslationRepository;
import br.com.learnenglish.repository.PhaseRepository;
import br.com.learnenglish.repository.QuestionRepository;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * O administrador é quem entra com o e-mail definido em ADMIN_EMAIL.
 */
@Service
@Transactional
public class AdminService {

    private final QuestionRepository questions;
    private final PhaseRepository phases;
    private final LessonMapper mapper;
    private final String adminEmail;
    private final WordTranslationRepository translations;

    public AdminService(QuestionRepository questions, PhaseRepository phases, LessonMapper mapper,
                        @Value("${app.admin-email:}") String adminEmail,
                        WordTranslationRepository translations) {
        this.translations = translations;
        this.questions = questions;
        this.phases = phases;
        this.mapper = mapper;
        this.adminEmail = adminEmail.strip();
    }

    public boolean isAdmin(Player player) {
        return !adminEmail.isEmpty() && adminEmail.equalsIgnoreCase(player.getEmail());
    }

    public void require(Player player) {
        if (!isAdmin(player)) throw new ApiException(HttpStatus.FORBIDDEN, "Área restrita ao administrador.");
    }

    @Transactional(readOnly = true)
    public List<AdminQuestion> list(Long phaseId) {
        return questions.findByPhaseIdAndActiveTrueOrderByIdAsc(phaseId).stream().map(mapper::toAdmin).toList();
    }

    public AdminQuestion create(QuestionForm form) {
        requirePhase(form.phaseId());
        Question question = new Question(form.phaseId());
        apply(question, form);
        return mapper.toAdmin(questions.save(question));
    }

    public AdminQuestion update(Long id, QuestionForm form) {
        Question question = find(id);
        if (!question.getPhaseId().equals(form.phaseId())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "A pergunta não pode mudar de fase.");
        }
        apply(question, form);
        return mapper.toAdmin(question);
    }

    /**
     * Desativa em vez de apagar: lições antigas continuam apontando para a pergunta.
     */
    public void remove(Long id) {
        Question question = find(id);
        if (questions.findByPhaseIdAndActiveTrue(question.getPhaseId()).size() <= ScoreRules.QUESTIONS_PER_LESSON) {
            throw new ApiException(HttpStatus.CONFLICT, "A fase precisa de pelo menos 10 perguntas.");
        }
        question.deactivate();
    }

    private Question find(Long id) {
        return questions.findById(id).filter(Question::isActive)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Pergunta não encontrada."));
    }

    private void requirePhase(Long phaseId) {
        if (!phases.existsById(phaseId)) throw new ApiException(HttpStatus.NOT_FOUND, "Fase não encontrada.");
    }

    private void apply(Question question, QuestionForm form) {
        question.update(form.type(), form.prompt().strip(), form.options().stream().map(String::strip).toList(),
                form.correctIndex(), form.fullSentence().strip(), form.translation().strip(),
                form.explanation().strip());
        if (form.words() != null) {
            form.words().forEach((word, translation) -> translations.save(
                    new WordTranslation(word.strip().toLowerCase(Locale.ROOT), translation.strip())));
        }
    }
}
