package br.com.learnenglish.repository;

import br.com.learnenglish.model.entity.Question;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByPhaseIdAndActiveTrue(Long phaseId);

    List<Question> findByPhaseIdAndActiveTrueOrderByIdAsc(Long phaseId);
}
