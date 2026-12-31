package br.com.learnenglish.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "word_translation")
public class WordTranslation {

    @Id
    @Column(length = 60)
    private String word;

    @Column(nullable = false, length = 100)
    private String translation;

    protected WordTranslation() {
    }

    public WordTranslation(String word, String translation) {
        this.word = word;
        this.translation = translation;
    }

    public String getWord() { return word; }
    public String getTranslation() { return translation; }
}
