package br.com.learnenglish.controller;

import br.com.learnenglish.dto.response.AdminQuestion;
import br.com.learnenglish.dto.request.QuestionForm;
import br.com.learnenglish.service.AdminService;
import br.com.learnenglish.service.AuthService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Administração")
@SecurityRequirement(name = "bearer")
public class AdminController {

    private static final String AUTHORIZATION = "Authorization";

    private final AuthService auth;
    private final AdminService admin;

    public AdminController(AuthService auth, AdminService admin) {
        this.auth = auth;
        this.admin = admin;
    }

    @GetMapping("/phases/{id}/questions")
    public List<AdminQuestion> list(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                                    @PathVariable("id") Long phaseId) {
        check(token);
        return admin.list(phaseId);
    }

    @PostMapping("/questions")
    @ResponseStatus(HttpStatus.CREATED)
    public AdminQuestion create(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                                @Valid @RequestBody QuestionForm form) {
        check(token);
        return admin.create(form);
    }

    @PutMapping("/questions/{id}")
    public AdminQuestion update(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                                @PathVariable("id") Long id, @Valid @RequestBody QuestionForm form) {
        check(token);
        return admin.update(id, form);
    }

    @DeleteMapping("/questions/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@RequestHeader(name = AUTHORIZATION, required = false) String token,
                       @PathVariable("id") Long id) {
        check(token);
        admin.remove(id);
    }

    private void check(String token) {
        admin.require(auth.authenticate(token));
    }
}
