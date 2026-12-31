package br.com.learnenglish;

import static org.assertj.core.api.Assertions.assertThat;

import br.com.learnenglish.model.enums.ExerciseMode;
import br.com.learnenglish.model.enums.Level;
import br.com.learnenglish.model.entity.Player;
import br.com.learnenglish.model.enums.QuestionType;
import br.com.learnenglish.model.entity.ScoreRules;
import br.com.learnenglish.service.Exercises;
import br.com.learnenglish.service.TextMatcher;
import br.com.learnenglish.service.Verdict;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class RulesTest {

    @Test
    void starsAndXpFollowTheScore() {
        assertThat(ScoreRules.stars(6)).isZero();
        assertThat(ScoreRules.stars(7)).isEqualTo(1);
        assertThat(ScoreRules.stars(10)).isEqualTo(3);
        assertThat(ScoreRules.earnedXp(9, 7, Level.BEGINNER)).isEqualTo(2 * Level.BEGINNER.xpPerAnswer());
        assertThat(ScoreRules.earnedXp(5, 7, Level.BEGINNER)).isZero();
    }

    @Test
    void typedTextMustMatchButSpeechHasSomeTolerance() {
        assertThat(TextMatcher.sameSentence("It is a cat.", "it is a  CAT")).isTrue();
        assertThat(TextMatcher.sameSentence("It is a cat.", "it is a cut")).isFalse();
        assertThat(TextMatcher.closeEnough("I am a new student.", "i am a new students")).isTrue();
        assertThat(TextMatcher.closeEnough("It is a cat.", "it was the cut")).isFalse();
        assertThat(TextMatcher.closeEnough("It is a cat.", "")).isFalse();
    }

    @Test
    void oneTypoInALongWordIsAlmostRightButGrammarIsNot() {
        assertThat(TextMatcher.compareTyped("She is a teacher.", "she is a teacher")).isEqualTo(Verdict.EXACT);
        assertThat(TextMatcher.compareTyped("She is a teacher.", "she is a techer")).isEqualTo(Verdict.ALMOST);
        assertThat(TextMatcher.compareTyped("She is a teacher.", "she is a teahcer")).isEqualTo(Verdict.ALMOST);
        assertThat(TextMatcher.compareTyped("He speaks English.", "he speak english")).isEqualTo(Verdict.WRONG);
        assertThat(TextMatcher.compareTyped("It is a cat.", "it is a cut")).isEqualTo(Verdict.WRONG);
        assertThat(TextMatcher.compareTyped("I am not here.", "I'm not here")).isEqualTo(Verdict.EXACT);
        assertThat(TextMatcher.compareTyped("We do not eat meat.", "we don't eat meat")).isEqualTo(Verdict.EXACT);
    }

    @Test
    void picturesStayMultipleChoiceAndTilesAreShuffled() {
        assertThat(Exercises.modeFor(2, QuestionType.PICTURE, "It is a cat.")).isEqualTo(ExerciseMode.CHOICE);
        assertThat(Exercises.modeFor(2, QuestionType.COMPLETE, "She is my sister.")).isEqualTo(ExerciseMode.BUILD);
        assertThat(Exercises.tiles("She is my sister.", 7))
                .containsExactlyInAnyOrder("She", "is", "my", "sister")
                .isNotEqualTo(java.util.List.of("She", "is", "my", "sister"));
    }

    @Test
    void streakGrowsOnConsecutiveDaysAndResetsAfterAGap() {
        Player player = new Player("Ana", "ana@test.com");
        LocalDate day = LocalDate.of(2026, 1, 1);
        player.study(day);
        player.study(day);
        player.study(day.plusDays(1));
        assertThat(player.currentStreak(day.plusDays(2))).isEqualTo(2);
        assertThat(player.currentStreak(day.plusDays(3))).isZero();
        player.study(day.plusDays(5));
        assertThat(player.currentStreak(day.plusDays(5))).isEqualTo(1);
    }
}
