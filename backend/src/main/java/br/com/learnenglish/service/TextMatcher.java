package br.com.learnenglish.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Compara o que a pessoa escreveu ou falou com a frase esperada. */
public final class TextMatcher {

    private static final double SPEECH_THRESHOLD = 0.8;
    private static final Map<String, String> NUMBERS = Map.of(
            "1", "one", "2", "two", "3", "three", "4", "four", "5", "five",
            "6", "six", "7", "seven", "8", "eight", "9", "nine", "10", "ten");

    /** Formas contraídas valem o mesmo que as formas por extenso. */
    private static final Map<String, String> CONTRACTIONS = Map.ofEntries(
            Map.entry("i'm", "i am"), Map.entry("im", "i am"),
            Map.entry("you're", "you are"), Map.entry("we're", "we are"), Map.entry("they're", "they are"),
            Map.entry("he's", "he is"), Map.entry("she's", "she is"), Map.entry("it's", "it is"),
            Map.entry("what's", "what is"), Map.entry("that's", "that is"), Map.entry("let's", "let us"),
            Map.entry("i'll", "i will"), Map.entry("i've", "i have"),
            Map.entry("don't", "do not"), Map.entry("dont", "do not"),
            Map.entry("doesn't", "does not"), Map.entry("doesnt", "does not"),
            Map.entry("didn't", "did not"), Map.entry("didnt", "did not"),
            Map.entry("isn't", "is not"), Map.entry("isnt", "is not"),
            Map.entry("aren't", "are not"), Map.entry("arent", "are not"),
            Map.entry("can't", "can not"), Map.entry("cannot", "can not"), Map.entry("won't", "will not"));

    /** Palavras menores que isso precisam estar exatas: "cat" e "cut" são coisas diferentes. */
    private static final int MIN_LENGTH_FOR_TYPO = 5;

    private TextMatcher() {
    }

    public static List<String> words(String text) {
        String clean = text.toLowerCase(Locale.ROOT).replace('\u2019', '\'').replaceAll("[^a-z0-9' ]+", " ");
        List<String> result = new ArrayList<>();
        for (String word : clean.split("\\s+")) {
            if (word.isEmpty()) continue;
            String expanded = CONTRACTIONS.get(word);
            if (expanded != null) result.addAll(List.of(expanded.split(" ")));
            else result.add(NUMBERS.getOrDefault(word, word));
        }
        return result;
    }

    public static boolean sameSentence(String expected, String answer) {
        return words(expected).equals(words(answer));
    }

    /** Texto digitado: tolera um único erro de digitação, em uma palavra longa. */
    public static Verdict compareTyped(String expected, String answer) {
        List<String> a = words(expected);
        List<String> b = words(answer);
        if (a.equals(b)) return Verdict.EXACT;
        if (a.size() != b.size()) return Verdict.WRONG;
        int typos = 0;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).equals(b.get(i))) continue;
            if (!isTypo(a.get(i), b.get(i)) || ++typos > 1) return Verdict.WRONG;
        }
        return Verdict.ALMOST;
    }

    /**
     * Uma letra trocada, faltando, sobrando ou invertida com a vizinha. Diferença no fim da palavra
     * não conta como digitação, porque costuma ser gramática: "speak"/"speaks", "liked"/"likes".
     */
    private static boolean isTypo(String expected, String typed) {
        if (expected.length() < MIN_LENGTH_FOR_TYPO) return false;
        int start = 0;
        while (start < expected.length() && start < typed.length() && expected.charAt(start) == typed.charAt(start)) {
            start++;
        }
        int endExpected = expected.length();
        int endTyped = typed.length();
        while (endExpected > start && endTyped > start
                && expected.charAt(endExpected - 1) == typed.charAt(endTyped - 1)) {
            endExpected--;
            endTyped--;
        }
        if (endExpected == expected.length()) return false;
        int left = endExpected - start;
        int right = endTyped - start;
        if (left <= 1 && right <= 1) return true;
        return left == 2 && right == 2 && expected.charAt(start) == typed.charAt(start + 1)
                && expected.charAt(start + 1) == typed.charAt(start);
    }

    /** Fala: aceita quando pelo menos 80% das palavras foram entendidas na ordem certa. */
    public static boolean closeEnough(String expected, String heard) {
        List<String> a = words(expected);
        List<String> b = words(heard);
        if (a.isEmpty() || b.isEmpty()) return false;
        int[][] common = new int[a.size() + 1][b.size() + 1];
        for (int i = 1; i <= a.size(); i++) {
            for (int j = 1; j <= b.size(); j++) {
                common[i][j] = a.get(i - 1).equals(b.get(j - 1))
                        ? common[i - 1][j - 1] + 1
                        : Math.max(common[i - 1][j], common[i][j - 1]);
            }
        }
        return (double) common[a.size()][b.size()] / Math.max(a.size(), b.size()) >= SPEECH_THRESHOLD;
    }
}
