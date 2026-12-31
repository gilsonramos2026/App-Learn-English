package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.Phase;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhaseRepository extends JpaRepository<Phase, Long> {

    List<Phase> findAllByOrderByPositionAsc();

    Optional<Phase> findByPosition(int position);
}
