package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.PhaseProgress;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhaseProgressRepository extends JpaRepository<PhaseProgress, UUID> {

    List<PhaseProgress> findByPlayerId(UUID playerId);

    Optional<PhaseProgress> findByPlayerIdAndPhaseId(UUID playerId, Long phaseId);

    void deleteByPlayerId(UUID playerId);
}
