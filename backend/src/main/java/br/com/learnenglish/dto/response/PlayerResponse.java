package br.com.learnenglish.dto.response;

public record PlayerResponse(
        String nickname,
        long xp,
        int streak,
        int todayXp,
        int dailyGoal,
        int mistakes,
        boolean admin
) {
}
