package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.AccessCode;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccessCodeRepository extends JpaRepository<AccessCode, String> {

    /** Trava a linha: tentativas paralelas nao conseguem driblar o limite. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from AccessCode c where c.email = :email")
    Optional<AccessCode> lockByEmail(@Param("email") String email);
}
