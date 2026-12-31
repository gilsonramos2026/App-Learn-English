package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.Mistake;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MistakeRepository extends JpaRepository<Mistake, UUID> {

    List<Mistake> findByPlayerId(UUID playerId);

    Optional<Mistake> findByPlayerIdAndQuestionId(UUID playerId, Long questionId);

    void deleteByPlayerId(UUID playerId);
}
