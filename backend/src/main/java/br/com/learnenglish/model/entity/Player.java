package br.com.learnenglish.model.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "player")
public class Player {

    @Id
    private UUID id;

    @Column(nullable = false, length = 30)
    private String nickname;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false)
    private int streak;

    @Column(name = "last_study_date")
    private LocalDate lastStudyDate;

    @Column(name = "token_hash", nullable = false, unique = true, length = 64)
    private String tokenHash;

    @Column(name = "token_expires_at", nullable = false)
    private Instant tokenExpiresAt;

    @Column(nullable = false)
    private long xp;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Version
    @Column(nullable = false)
    private Long version;

    protected Player() {
    }

    public Player(String nickname, String email) {
        this.id = UUID.randomUUID();
        this.nickname = nickname;
        this.email = email;
        this.createdAt = Instant.now();
    }

    public void openSession(String newTokenHash, Instant expiresAt) {
        this.tokenHash = newTokenHash;
        this.tokenExpiresAt = expiresAt;
    }

    /** Invalida o token atual: mesmo quem o tiver copiado perde o acesso. */
    public void closeSession() {
        this.tokenExpiresAt = Instant.EPOCH;
    }

    public boolean hasValidSession(Instant now) {
        return tokenExpiresAt != null && now.isBefore(tokenExpiresAt);
    }

    public void addXp(int amount) {
        this.xp += amount;
    }

    /** Conta um dia de estudo: dias seguidos somam, um dia sem estudar reinicia. */
    public void study(LocalDate today) {
        if (today.equals(lastStudyDate)) return;
        streak = today.minusDays(1).equals(lastStudyDate) ? streak + 1 : 1;
        lastStudyDate = today;
    }

    public int currentStreak(LocalDate today) {
        return lastStudyDate == null || lastStudyDate.isBefore(today.minusDays(1)) ? 0 : streak;
    }

    public String getEmail() { return email; }
    public UUID getId() { return id; }
    public String getNickname() { return nickname; }
    public long getXp() { return xp; }
}
