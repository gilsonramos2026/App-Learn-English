package br.com.learnenglish.model.entity;

import jakarta.persistence.*;
import java.time.Duration;
import java.time.Instant;

@Entity
@Table(name = "access_code")
public class AccessCode {

    private static final int MAX_ATTEMPTS = 5;

    @Id
    @Column(length = 120)
    private String email;

    @Column(name = "code_hash", nullable = false, length = 64)
    private String codeHash;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(nullable = false)
    private int attempts;

    protected AccessCode() {
    }

    public AccessCode(String email) {
        this.email = email;
    }

    public boolean wasSentWithin(Duration interval, Instant now) {
        return sentAt != null && now.isBefore(sentAt.plus(interval));
    }

    public void renew(String hash, Instant now) {
        this.codeHash = hash;
        this.sentAt = now;
        this.expiresAt = now.plus(Duration.ofMinutes(5));
        this.attempts = 0;
    }

    public boolean isUsable(Instant now) {
        return attempts < MAX_ATTEMPTS && now.isBefore(expiresAt);
    }

    public void registerFailure() {
        attempts++;
    }

    public String getCodeHash() { return codeHash; }
}
