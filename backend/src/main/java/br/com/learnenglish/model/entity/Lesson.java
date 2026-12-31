package br.com.learnenglish.model.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Table(name = "lesson")
public class Lesson {

    @Id
    private UUID id;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phase_id")
    private Phase phase;

    @Column(name = "question_ids", nullable = false, length = 200)
    private String questionIds;

    @Column(nullable = false)
    private int position;

    @Column(name = "correct_count", nullable = false)
    private int correctCount;

    @Column(name = "xp_earned", nullable = false)
    private int xpEarned;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Version
    @Column(nullable = false)
    private Long version;

    protected Lesson() {
    }

    public Lesson(UUID playerId, Phase phase, List<Long> ids) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.phase = phase;
        this.questionIds = ids.stream().map(String::valueOf).collect(Collectors.joining(","));
        this.createdAt = Instant.now();
    }

    public boolean isReview() {
        return phase == null;
    }

    public List<Long> getQuestionIds() {
        return Arrays.stream(questionIds.split(",")).map(Long::valueOf).toList();
    }

    public boolean isFinished() {
        return position >= getQuestionIds().size();
    }

    public void register(boolean correct) {
        if (isFinished()) throw new IllegalStateException("Licao ja concluida");
        if (correct) correctCount++;
        position++;
    }

    public void reward(int xp) {
        this.xpEarned = xp;
    }

    public UUID getId() { return id; }
    public UUID getPlayerId() { return playerId; }
    public Phase getPhase() { return phase; }
    public int getPosition() { return position; }
    public int getCorrectCount() { return correctCount; }
    public int getXpEarned() { return xpEarned; }
}
