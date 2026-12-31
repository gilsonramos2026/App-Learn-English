package br.com.learnenglish.dto.response;

import br.com.learnenglish.model.enums.Level;

public record PhaseResponse(
        Long id,
        Level level,
        int position,
        String title,
        String icon,
        boolean unlocked,
        boolean completed,
        int bestScore,
        int stars
) {
}
