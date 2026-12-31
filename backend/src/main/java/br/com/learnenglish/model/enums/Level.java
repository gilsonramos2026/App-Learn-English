package br.com.learnenglish.model.enums;

public enum Level {
    BEGINNER(10),
    INTERMEDIATE(20),
    ADVANCED(30);

    private final int xpPerAnswer;

    Level(int xpPerAnswer) {
        this.xpPerAnswer = xpPerAnswer;
    }

    public int xpPerAnswer() {

        return xpPerAnswer;
    }
}
