package br.com.learnenglish.repository;

import br.com.learnenglish.dto.response.RankingRow;
import br.com.learnenglish.model.entity.DailyActivity;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DailyActivityRepository extends JpaRepository<DailyActivity, UUID> {

    Optional<DailyActivity> findByPlayerIdAndStudyDate(UUID playerId, LocalDate studyDate);

    void deleteByPlayerId(UUID playerId);

    @Query("""
            select new br.com.learnenglish.dto.response.RankingRow(p.nickname, sum(a.xp))
            from DailyActivity a, Player p
            where p.id = a.playerId and a.studyDate >= :start
            group by p.id, p.nickname, p.createdAt
            having sum(a.xp) > 0
            order by sum(a.xp) desc, p.createdAt asc
            """)
    List<RankingRow> rankingSince(@Param("start") LocalDate start, Pageable page);
}
