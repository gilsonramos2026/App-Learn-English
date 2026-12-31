package br.com.learnenglish.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Limita pedidos de código por hora, por IP e no total, para proteger a cota de e-mails.
 * Vale para uma instância só; o limite total cobre quem falsificar o IP.
 */
@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private static final Duration WINDOW = Duration.ofHours(1);
    private static final String TOTAL = "*";

    private final Map<String, Deque<Instant>> hits = new HashMap<>();
    private final Clock clock;
    private final int perClient;
    private final int total;

    public RateLimitFilter(Clock clock, @Value("${app.rate-limit.per-ip:10}") int perClient,
                           @Value("${app.rate-limit.total:60}") int total) {
        this.clock = clock;
        this.perClient = perClient;
        this.total = total;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !("POST".equals(request.getMethod()) && request.getRequestURI().endsWith("/api/auth/code"));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        if (allow(clientOf(request))) {
            chain.doFilter(request, response);
            return;
        }
        response.setStatus(429);
        response.setContentType("application/problem+json;charset=UTF-8");
        response.getWriter().write(
                "{\"status\":429,\"detail\":\"Muitos pedidos de código. Tente de novo mais tarde.\"}");
    }

    private synchronized boolean allow(String client) {
        Instant limit = clock.instant().minus(WINDOW);
        hits.values().forEach(queue -> {
            while (!queue.isEmpty() && queue.peekFirst().isBefore(limit)) queue.removeFirst();
        });
        hits.values().removeIf(Deque::isEmpty);
        Deque<Instant> own = hits.computeIfAbsent(client, key -> new ArrayDeque<>());
        Deque<Instant> all = hits.computeIfAbsent(TOTAL, key -> new ArrayDeque<>());
        if (own.size() >= perClient || all.size() >= total) return false;
        own.addLast(clock.instant());
        all.addLast(clock.instant());
        return true;
    }

    private static String clientOf(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        return forwarded == null ? request.getRemoteAddr() : forwarded.split(",")[0].trim();
    }
}
