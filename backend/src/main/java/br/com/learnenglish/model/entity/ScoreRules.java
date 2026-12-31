package br.com.learnenglish.model.entity;

import br.com.learnenglish.model.enums.Level;

/** Regras de pontuacao. Uma fase tem 10 perguntas; as estrelas começam em 7 acertos. */
public final class ScoreRules {

    public static final int PASSING_SCORE = 7;
    public static final int QUESTIONS_PER_LESSON = 10;
    public static final int REVIEW_XP_PER_ANSWER = 5;
    public static final int DAILY_GOAL_XP = 50;

    private ScoreRules() {
    }

    public static int stars(int score) {
        if (score >= 10) return 3;
        if (score >= 9) return 2;
        return score >= PASSING_SCORE ? 1 : 0;
    }

    /** So a melhora sobre o recorde rende XP, para que repetir a mesma fase nao infle o ranking. */
    public static int earnedXp(int score, int previousBest, Level level) {
        return Math.max(0, score - previousBest) * level.xpPerAnswer();
    }
}
