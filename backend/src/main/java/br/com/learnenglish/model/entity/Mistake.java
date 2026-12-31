package br.com.learnenglish.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "mistake")
public class Mistake {

    @Id
    private UUID id;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Column(name = "question_id", nullable = false)
    private Long questionId;

    protected Mistake() {
    }

    public Mistake(UUID playerId, Long questionId) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.questionId = questionId;
    }

    public Long getQuestionId() { return questionId; }
}
