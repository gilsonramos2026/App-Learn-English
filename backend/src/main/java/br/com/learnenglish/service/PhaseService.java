package br.com.learnenglish.service;

import br.com.learnenglish.dto.response.PhaseResponse;
import br.com.learnenglish.mapper.LessonMapper;
import br.com.learnenglish.model.entity.Phase;
import br.com.learnenglish.model.entity.PhaseProgress;
import br.com.learnenglish.repository.PhaseProgressRepository;
import br.com.learnenglish.repository.PhaseRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PhaseService {

    private final PhaseRepository phases;
    private final PhaseProgressRepository progress;
    private final LessonMapper mapper;

    public PhaseService(PhaseRepository phases, PhaseProgressRepository progress, LessonMapper mapper) {
        this.phases = phases;
        this.progress = progress;
        this.mapper = mapper;
    }

    /** A trilha em ordem: cada fase abre quando a anterior foi concluida. */
    public List<PhaseResponse> path(UUID playerId) {
        Map<Long, Integer> bestScores = new HashMap<>();
        for (PhaseProgress item : progress.findByPlayerId(playerId)) {
            bestScores.put(item.getPhaseId(), item.getBestScore());
        }
        List<PhaseResponse> path = new ArrayList<>();
        boolean unlocked = true;
        for (Phase phase : phases.findAllByOrderByPositionAsc()) {
            boolean completed = bestScores.containsKey(phase.getId());
            int best = bestScores.getOrDefault(phase.getId(), 0);
            path.add(mapper.toPhase(phase, unlocked, completed, best));
            unlocked = completed;
        }
        return path;
    }
}
