package br.com.learnenglish.model.entity;

import br.com.learnenglish.model.enums.QuestionType;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "question_seq")
    @SequenceGenerator(name = "question_seq", sequenceName = "question_seq", allocationSize = 1)
    private Long id;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "phase_id", nullable = false)
    private Long phaseId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private QuestionType type;

    @Column(nullable = false, length = 300)
    private String prompt;

    @Column(name = "option_a", nullable = false, length = 150)
    private String optionA;
    @Column(name = "option_b", nullable = false, length = 150)
    private String optionB;
    @Column(name = "option_c", nullable = false, length = 150)
    private String optionC;
    @Column(name = "option_d", nullable = false, length = 150)
    private String optionD;

    @Column(name = "correct_index", nullable = false)
    private int correctIndex;

    @Column(name = "full_sentence", nullable = false, length = 300)
    private String fullSentence;

    @Column(nullable = false, length = 300)
    private String translation;

    @Column(nullable = false, length = 500)
    private String explanation;

    protected Question() {
    }

    public Question(Long phaseId) {
        this.phaseId = phaseId;
    }

    public void update(QuestionType newType, String newPrompt, List<String> options, int newCorrectIndex,
                       String newFullSentence, String newTranslation, String newExplanation) {
        this.type = newType;
        this.prompt = newPrompt;
        this.optionA = options.get(0);
        this.optionB = options.get(1);
        this.optionC = options.get(2);
        this.optionD = options.get(3);
        this.correctIndex = newCorrectIndex;
        this.fullSentence = newFullSentence;
        this.translation = newTranslation;
        this.explanation = newExplanation;
    }

    public void deactivate() {
        this.active = false;
    }

    public boolean isActive() { return active; }
    public Long getPhaseId() { return phaseId; }
    public List<String> getOptions() {
        return List.of(optionA, optionB, optionC, optionD);
    }

    public Long getId() { return id; }
    public QuestionType getType() { return type; }
    public String getPrompt() { return prompt; }
    public int getCorrectIndex() { return correctIndex; }
    public String getFullSentence() { return fullSentence; }
    public String getTranslation() { return translation; }
    public String getExplanation() { return explanation; }
}
