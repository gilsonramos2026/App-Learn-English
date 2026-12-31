package br.com.learnenglish.dto.response;

public record SessionResponse(
        String token,
        String nickname,
        long xp
) {
}
