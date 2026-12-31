package br.com.learnenglish.service;

import br.com.learnenglish.model.entity.WordTranslation;
import br.com.learnenglish.repository.WordTranslationRepository;
import java.util.ArrayList;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class Glossary {

    private static final Pattern WORD = Pattern.compile("[A-Za-z]+(?:'[A-Za-z]+)?");

    private final Map<String, String> translations;

    private final WordTranslationRepository custom;

    public Glossary(ObjectMapper json, WordTranslationRepository custom) throws IOException {
        this.custom = custom;
        try (InputStream input = new ClassPathResource("glossary.json").getInputStream()) {
            this.translations = json.readValue(input, new TypeReference<Map<String, String>>() { });
        }
    }

    /** As traduções cadastradas no painel têm prioridade sobre as do arquivo. */
    public Map<String, String> lookup(List<String> texts) {
        List<String> words = new ArrayList<>();
        for (String text : texts) {
            var matcher = WORD.matcher(text);
            while (matcher.find()) words.add(matcher.group().toLowerCase(Locale.ROOT));
        }
        Map<String, String> result = new LinkedHashMap<>();
        for (String word : words) {
            String translation = translations.get(word);
            if (translation != null) result.put(word, translation);
        }
        for (WordTranslation item : custom.findAllById(words)) result.put(item.getWord(), item.getTranslation());
        return result;
    }
}
