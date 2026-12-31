package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.Player;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, UUID> {

    Optional<Player> findByEmail(String email);

    Optional<Player> findByTokenHash(String tokenHash);

    List<Player> findTop20ByXpGreaterThanOrderByXpDescCreatedAtAsc(long xp);
}
