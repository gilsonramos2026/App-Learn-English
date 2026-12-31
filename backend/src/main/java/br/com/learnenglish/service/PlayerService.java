package br.com.learnenglish.service;

import br.com.learnenglish.dto.response.PlayerResponse;
import br.com.learnenglish.dto.response.RankingResponse;
import br.com.learnenglish.model.entity.DailyActivity;
import br.com.learnenglish.model.entity.Player;
import br.com.learnenglish.model.entity.ScoreRules;
import br.com.learnenglish.repository.DailyActivityRepository;
import br.com.learnenglish.repository.MistakeRepository;
import br.com.learnenglish.repository.PlayerRepository;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PlayerService {

    private final PlayerRepository players;
    private final MistakeRepository mistakes;
    private final DailyActivityRepository activities;
    private final AdminService admin;
    private final Clock clock;

    public PlayerService(PlayerRepository players, MistakeRepository mistakes, DailyActivityRepository activities,
                         AdminService admin, Clock clock) {
        this.players = players;
        this.mistakes = mistakes;
        this.activities = activities;
        this.admin = admin;
        this.clock = clock;
    }

    public PlayerResponse profile(Player player) {
        LocalDate today = LocalDate.now(clock);
        int todayXp = activities.findByPlayerIdAndStudyDate(player.getId(), today).map(DailyActivity::getXp).orElse(0);
        return new PlayerResponse(player.getNickname(), player.getXp(), player.currentStreak(today), todayXp,
                ScoreRules.DAILY_GOAL_XP, mistakes.findByPlayerId(player.getId()).size(), admin.isAdmin(player));
    }

    public List<RankingResponse> ranking() {
        List<RankingResponse> ranking = new ArrayList<>();
        for (Player player : players.findTop20ByXpGreaterThanOrderByXpDescCreatedAtAsc(0)) {
            ranking.add(new RankingResponse(ranking.size() + 1, player.getNickname(), player.getXp()));
        }
        return ranking;
    }

    /** Semana de segunda a domingo. */
    public List<RankingResponse> weeklyRanking() {
        LocalDate monday = LocalDate.now(clock).with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        List<RankingResponse> ranking = new ArrayList<>();
        for (var row : activities.rankingSince(monday, PageRequest.of(0, 20))) {
            ranking.add(new RankingResponse(ranking.size() + 1, row.nickname(), row.xp()));
        }
        return ranking;
    }
}
