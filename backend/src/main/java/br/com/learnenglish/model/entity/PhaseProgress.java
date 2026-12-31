package br.com.learnenglish.model.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "phase_progress")
public class PhaseProgress {

    @Id
    private UUID id;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Column(name = "phase_id", nullable = false)
    private Long phaseId;

    @Column(name = "best_score", nullable = false)
    private int bestScore;

    @Version
    @Column(nullable = false)
    private Long version;

    protected PhaseProgress() {
    }

    public PhaseProgress(UUID playerId, Long phaseId) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.phaseId = phaseId;
    }

    public void record(int score) {
        this.bestScore = Math.max(bestScore, score);
    }

    public Long getPhaseId() { return phaseId; }
    public int getBestScore() { return bestScore; }
}
