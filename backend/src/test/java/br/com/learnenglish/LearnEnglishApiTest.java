package br.com.learnenglish;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import br.com.learnenglish.repository.QuestionRepository;
import br.com.learnenglish.service.EmailSender;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@ActiveProfiles("local")
@ActiveProfiles("local")
@SpringBootTest(properties = {
        "app.mail.mode=log",
        "app.admin-email=admin@test.com",
        "app.rate-limit.per-ip=1000",
        "app.rate-limit.total=1000"
})
@AutoConfigureMockMvc
class LearnEnglishApiTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;
    @Autowired QuestionRepository questions;
    @MockitoBean EmailSender mail;

    @Test
    void finishingAPhaseUnlocksTheNextAndRewardsOnlyImprovement() throws Exception {
        String token = signIn("unlock@test.com");
        JsonNode path = fetch("/api/phases", token);
        assertThat(path.size()).isEqualTo(18);
        assertThat(path.get(1).path("unlocked").asBoolean()).isFalse();
        send("/api/phases/2/lessons", token, Map.of(), 403);

        assertThat(playPhase(token, 1, new HashSet<>()).path("xpEarned").asInt()).isEqualTo(100);
        assertThat(fetch("/api/phases", token).get(1).path("unlocked").asBoolean()).isTrue();
        assertThat(playPhase(token, 1, new HashSet<>()).path("xpEarned").asInt()).isZero();

        JsonNode me = fetch("/api/players/me", token);
        assertThat(me.path("streak").asInt()).isEqualTo(1);
        assertThat(me.path("todayXp").asInt()).isEqualTo(100);
        assertThat(me.path("admin").asBoolean()).isFalse();
        assertThat(fetch("/api/ranking?period=week", token).toString()).contains("\"xp\":100");
    }

    @Test
    void finishingWithEveryAnswerWrongStillUnlocksTheNext() throws Exception {
        String token = signIn("allwrong@test.com");
        JsonNode lesson = send("/api/phases/1/lessons", token, Map.of(), 201);
        while (!lesson.path("finished").asBoolean()) {
            long id = lesson.at("/question/id").asLong();
            int wrong = (questions.findById(id).orElseThrow().getCorrectIndex() + 1) % 4;
            lesson = send(answerUrl(lesson), token, Map.of("questionId", id, "optionIndex", wrong), 200).path("lesson");
        }
        JsonNode path = fetch("/api/phases", token);
        assertThat(path.get(0).path("completed").asBoolean()).isTrue();
        assertThat(path.get(0).path("stars").asInt()).isZero();
        assertThat(path.get(1).path("unlocked").asBoolean()).isTrue();
        assertThat(path.get(2).path("unlocked").asBoolean()).isFalse();
    }

    @Test
    void sentencePhaseMixesBuildListenAndSpeak() throws Exception {
        String token = signIn("modes@test.com");
        playPhase(token, 1, new HashSet<>());
        playPhase(token, 2, new HashSet<>());

        Set<String> modes = new HashSet<>();
        assertThat(playPhase(token, 3, modes).path("correctCount").asInt()).isEqualTo(10);
        assertThat(modes).contains("CHOICE", "BUILD", "LISTEN", "SPEAK");
    }

    @Test
    void wrongAnswersGoToTheReviewUntilFixed() throws Exception {
        String token = signIn("review@test.com");
        send("/api/reviews", token, Map.of(), 409);
        JsonNode lesson = send("/api/phases/1/lessons", token, Map.of(), 201);
        long id = lesson.at("/question/id").asLong();
        int wrong = (questions.findById(id).orElseThrow().getCorrectIndex() + 1) % 4;
        lesson = send(answerUrl(lesson), token, Map.of("questionId", id, "optionIndex", wrong), 200).path("lesson");
        finish(token, lesson, new HashSet<>());
        assertThat(fetch("/api/players/me", token).path("mistakes").asInt()).isEqualTo(1);

        JsonNode review = send("/api/reviews", token, Map.of(), 201);
        assertThat(review.path("review").asBoolean()).isTrue();
        assertThat(finish(token, review, new HashSet<>()).path("xpEarned").asInt()).isEqualTo(5);
        assertThat(fetch("/api/players/me", token).path("mistakes").asInt()).isZero();
    }

    @Test
    void sameQuestionCannotBeAnsweredTwice() throws Exception {
        String token = signIn("twice@test.com");
        JsonNode lesson = send("/api/phases/1/lessons", token, Map.of(), 201);
        Object answer = correctAnswer(lesson);
        send(answerUrl(lesson), token, answer, 200);
        send(answerUrl(lesson), token, answer, 409);
    }

    @Test
    void codeIsBlockedAfterFiveFailures() throws Exception {
        String email = "attempts@test.com";
        String code = requestCode(email);
        String wrong = code.equals("000000") ? "111111" : "000000";
        for (int i = 0; i < 5; i++) {
            send("/api/auth/verify", null, Map.of("email", email, "code", wrong), 401);
        }
        send("/api/auth/verify", null, Map.of("email", email, "code", code, "nickname", "Bia"), 401);
    }

    @Test
    void onlyTheAdminManagesQuestions() throws Exception {
        String player = signIn("player@test.com");
        mvc.perform(get("/api/admin/phases/1/questions").header("Authorization", "Bearer " + player))
                .andExpect(status().isForbidden());

        String admin = signIn("admin@test.com");
        assertThat(fetch("/api/admin/phases/1/questions", admin).size()).isEqualTo(20);
        var form = Map.of("phaseId", 1, "type", "PICTURE", "prompt", "🦊",
                "options", List.of("fox", "dog", "cat", "cow"), "correctIndex", 0,
                "fullSentence", "It is a fox.", "translation", "É uma raposa.", "explanation", "Fox: raposa.");
        long id = send("/api/admin/questions", admin, form, 201).path("id").asLong();
        assertThat(id).isGreaterThanOrEqualTo(1000);
        mvc.perform(delete("/api/admin/questions/" + id).header("Authorization", "Bearer " + admin))
                .andExpect(status().isNoContent());
        assertThat(fetch("/api/admin/phases/1/questions", admin).size()).isEqualTo(20);
    }

    @Test
    void deletingTheAccountEndsTheSession() throws Exception {
        String token = signIn("leaving@test.com");
        playPhase(token, 1, new HashSet<>());
        mvc.perform(delete("/api/players/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/players/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void logoutRevokesTheTokenOnTheServer() throws Exception {
        String token = signIn("logout@test.com");
        mvc.perform(post("/api/auth/logout").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/players/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void swaggerDocumentIsPublished() throws Exception {
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk());
    }

    private JsonNode playPhase(String token, long phaseId, Set<String> modes) throws Exception {
        return finish(token, send("/api/phases/" + phaseId + "/lessons", token, Map.of(), 201), modes);
    }

    private JsonNode finish(String token, JsonNode lesson, Set<String> modes) throws Exception {
        while (!lesson.path("finished").asBoolean()) {
            modes.add(lesson.at("/question/mode").asText());
            lesson = send(answerUrl(lesson), token, correctAnswer(lesson), 200).path("lesson");
        }
        return lesson;
    }

    private String answerUrl(JsonNode lesson) {
        return "/api/lessons/" + lesson.path("id").asText() + "/answers";
    }

    private Object correctAnswer(JsonNode lesson) {
        long id = lesson.at("/question/id").asLong();
        var question = questions.findById(id).orElseThrow();
        return lesson.at("/question/mode").asText().equals("CHOICE")
                ? Map.of("questionId", id, "optionIndex", question.getCorrectIndex())
                : Map.of("questionId", id, "text", question.getFullSentence());
    }

    private String requestCode(String email) throws Exception {
        mvc.perform(post("/api/auth/code").contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(Map.of("email", email)))).andExpect(status().isAccepted());
        var code = ArgumentCaptor.forClass(String.class);
        verify(mail).sendCode(eq(email), code.capture());
        return code.getValue();
    }

    private String signIn(String email) throws Exception {
        String code = requestCode(email);
        return send("/api/auth/verify", null, Map.of("email", email, "code", code, "nickname", "Ana"), 200)
                .path("token").asText();
    }

    private JsonNode fetch(String url, String token) throws Exception {
        return json.readTree(mvc.perform(get(url).header("Authorization", "Bearer " + token))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8));
    }

    private JsonNode send(String url, String token, Object body, int expected) throws Exception {
        var request = post(url).contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(body));
        if (token != null) request.header("Authorization", "Bearer " + token);
        return json.readTree(mvc.perform(request).andExpect(status().is(expected))
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8));
    }
}

