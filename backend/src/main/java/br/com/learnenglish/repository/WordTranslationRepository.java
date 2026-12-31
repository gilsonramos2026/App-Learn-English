package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.WordTranslation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordTranslationRepository extends JpaRepository<WordTranslation, String> {
}
