package br.com.learnenglish.service;

import br.com.learnenglish.dto.request.CodeRequest;
import br.com.learnenglish.dto.response.SessionResponse;
import br.com.learnenglish.dto.request.VerifyRequest;
import br.com.learnenglish.exception.ApiException;
import br.com.learnenglish.model.entity.AccessCode;
import br.com.learnenglish.model.entity.Player;
import br.com.learnenglish.repository.AccessCodeRepository;
import br.com.learnenglish.repository.DailyActivityRepository;
import br.com.learnenglish.repository.MistakeRepository;
import br.com.learnenglish.repository.LessonRepository;
import br.com.learnenglish.repository.PhaseProgressRepository;
import br.com.learnenglish.repository.PlayerRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Locale;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Login sem senha: código de uso único por e-mail e depois um token guardado no aparelho. */
@Service
@Transactional
public class AuthService {

    private final PlayerRepository players;
    private final AccessCodeRepository accessCodes;
    private final LessonRepository lessons;
    private final PhaseProgressRepository progress;
    private final EmailSender mail;
    private final MistakeRepository mistakes;
    private final DailyActivityRepository activities;
    private final SecureRandom random = new SecureRandom();

    public AuthService(PlayerRepository players, AccessCodeRepository accessCodes, LessonRepository lessons,
                       PhaseProgressRepository progress, EmailSender mail,
                       MistakeRepository mistakes, DailyActivityRepository activities) {
        this.players = players;
        this.accessCodes = accessCodes;
        this.lessons = lessons;
        this.progress = progress;
        this.mail = mail;
        this.mistakes = mistakes;
        this.activities = activities;
    }

    public void requestCode(CodeRequest request) {
        String email = normalize(request.email());
        Instant now = Instant.now();
        AccessCode accessCode = accessCodes.lockByEmail(email).orElseGet(() -> new AccessCode(email));
        if (accessCode.wasSentWithin(Duration.ofSeconds(60), now)) {
            throw new ApiException(HttpStatus.TOO_MANY_REQUESTS, "Aguarde um minuto para pedir outro código.");
        }
        String code = String.format("%06d", random.nextInt(1_000_000));
        accessCode.renew(hash(email + ":" + code), now);
        accessCodes.save(accessCode);
        mail.sendCode(email, code);
    }

    // noRollbackFor: a contagem de tentativas erradas precisa ser gravada mesmo respondendo erro
    @Transactional(noRollbackFor = ApiException.class)
    public SessionResponse verify(VerifyRequest request) {
        String email = normalize(request.email());
        Instant now = Instant.now();
        AccessCode accessCode = accessCodes.lockByEmail(email)
                .filter(found -> found.isUsable(now))
                .orElseThrow(AuthService::invalidCode);
        if (!accessCode.getCodeHash().equals(hash(email + ":" + request.code()))) {
            accessCode.registerFailure();
            throw invalidCode();
        }

        Player player = players.findByEmail(email).orElseGet(() -> {
            String nickname = request.nickname() == null ? "" : request.nickname().strip();
            if (nickname.length() < 2) {
                throw new ApiException(HttpStatus.UNPROCESSABLE_ENTITY,
                        "Primeiro acesso: informe um apelido com pelo menos 2 letras.");
            }
            return new Player(nickname, email);
        });
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        player.openSession(hash(token), now.plus(Duration.ofDays(90)));
        players.save(player);
        accessCodes.delete(accessCode);
        return new SessionResponse(token, player.getNickname(), player.getXp());
    }

    public void logout(String authorization) {
        authenticate(authorization).closeSession();
    }

    @Transactional(readOnly = true)
    public Player authenticate(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) throw unauthorized();
        return players.findByTokenHash(hash(authorization.substring(7)))
                .filter(player -> player.hasValidSession(Instant.now()))
                .orElseThrow(AuthService::unauthorized);
    }

    /** Exclusao de conta (LGPD). */
    public void deleteAccount(UUID playerId) {
        mistakes.deleteByPlayerId(playerId);
        activities.deleteByPlayerId(playerId);
        lessons.deleteByPlayerId(playerId);
        progress.deleteByPlayerId(playerId);
        players.deleteById(playerId);
    }

    private static String normalize(String email) {
        return email.strip().toLowerCase(Locale.ROOT);
    }

    private static ApiException invalidCode() {
        return new ApiException(HttpStatus.UNAUTHORIZED, "Código inválido ou expirado.");
    }

    private static ApiException unauthorized() {
        return new ApiException(HttpStatus.UNAUTHORIZED, "Sua sessão expirou. Entre novamente.");
    }

    private static String hash(String value) {
        try {
            return HexFormat.of().formatHex(
                    MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(exception);
        }
    }
}
