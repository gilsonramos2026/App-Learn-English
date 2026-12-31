package br.com.learnenglish.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "daily_activity")
public class DailyActivity {

    @Id
    private UUID id;

    @Column(name = "player_id", nullable = false)
    private UUID playerId;

    @Column(name = "study_date", nullable = false)
    private LocalDate studyDate;

    @Column(nullable = false)
    private int xp;

    @Version
    @Column(nullable = false)
    private Long version;

    protected DailyActivity() {
    }

    public DailyActivity(UUID playerId, LocalDate studyDate) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.studyDate = studyDate;
    }

    public void addXp(int amount) {
        this.xp += amount;
    }

    public int getXp() { return xp; }
}
