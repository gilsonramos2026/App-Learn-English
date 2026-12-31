package br.com.learnenglish.dto.response;

public record RankingResponse(
        int rank,
        String nickname,
        long xp
) {
}
