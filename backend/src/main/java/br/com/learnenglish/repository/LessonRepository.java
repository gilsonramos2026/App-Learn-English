package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.Lesson;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {

    void deleteByPlayerId(UUID playerId);
}
