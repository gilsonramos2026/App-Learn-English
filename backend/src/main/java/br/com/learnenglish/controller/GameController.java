package br.com.learnenglish.controller;

import br.com.learnenglish.dto.request.AnswerRequest;
import br.com.learnenglish.dto.response.*;
import br.com.learnenglish.service.AuthService;
import br.com.learnenglish.service.LessonService;
import br.com.learnenglish.service.PhaseService;
import br.com.learnenglish.service.PlayerService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Jogo")
@SecurityRequirement(name = "bearer")
public class GameController {

    private static final String AUTHORIZATION = "Authorization";

    private final AuthService auth;
    private final PhaseService phases;
    private final LessonService lessons;
    private final PlayerService players;

    public GameController(AuthService auth, PhaseService phases, LessonService lessons, PlayerService players) {
        this.auth = auth;
        this.phases = phases;
        this.lessons = lessons;
        this.players = players;
    }

    @GetMapping("/players/me")
    public PlayerResponse me(@RequestHeader(name = AUTHORIZATION, required = false) String token) {
        return players.profile(auth.authenticate(token));
    }

    @DeleteMapping("/players/me")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(@RequestHeader(name = AUTHORIZATION, required = false) String token) {
        auth.deleteAccount(auth.authenticate(token).getId());
    }

    @GetMapping("/phases")
    public List<PhaseResponse> path(@RequestHeader(name = AUTHORIZATION, required = false) String token) {
        return phases.path(auth.authenticate(token).getId());
    }

    @PostMapping("/phases/{id}/lessons")
    @ResponseStatus(HttpStatus.CREATED)
    public LessonResponse startLesson(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                                      @PathVariable("id") Long phaseId) {
        return lessons.start(auth.authenticate(token).getId(), phaseId);
    }

    @PostMapping("/lessons/{id}/answers")
    public AnswerResponse answer(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                                 @PathVariable("id") UUID lessonId,
                                 @Valid @RequestBody AnswerRequest request) {
        return lessons.answer(auth.authenticate(token).getId(), lessonId, request);
    }

    @PostMapping("/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public LessonResponse startReview(@RequestHeader(name = AUTHORIZATION, required = false) String token) {
        return lessons.startReview(auth.authenticate(token).getId());
    }

    /** period=week para o ranking da semana; sem o parâmetro, o geral. */
    @GetMapping("/ranking")
    public List<RankingResponse> ranking(@RequestParam(name = "period", defaultValue = "all") String period) {
        return "week".equals(period) ? players.weeklyRanking() : players.ranking();
    }
}
