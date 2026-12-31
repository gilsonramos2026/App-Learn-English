package br.com.learnenglish.service;

import br.com.learnenglish.model.enums.ExerciseMode;
import br.com.learnenglish.model.enums.QuestionType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Varia o formato ao longo da lição sem precisar gravar nada além da posição. */
public final class Exercises {

    private Exercises() {
    }

    public static ExerciseMode modeFor(int position, QuestionType type, String sentence) {
        if (type == QuestionType.PICTURE) return ExerciseMode.CHOICE;
        int size = TextMatcher.words(sentence).size();
        if (position == 2 && size >= 3 && size <= 9) return ExerciseMode.BUILD;
        if (position == 5 && size <= 9) return ExerciseMode.LISTEN;
        if (position == 8 && size <= 10) return ExerciseMode.SPEAK;
        return ExerciseMode.CHOICE;
    }

    /** Peças do exercício de montar, embaralhadas sempre do mesmo jeito para a mesma semente. */
    public static List<String> tiles(String sentence, long seed) {
        List<String> original = Arrays.asList(sentence.replaceAll("[.!?,;:]", "").trim().split("\\s+"));
        List<String> shuffled = new ArrayList<>(original);
        Collections.shuffle(shuffled, new Random(seed));
        if (shuffled.equals(original)) Collections.rotate(shuffled, 1);
        return shuffled;
    }
}
