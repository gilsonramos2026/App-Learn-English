package br.com.learnenglish.controller;

import br.com.learnenglish.dto.request.CodeRequest;
import br.com.learnenglish.dto.response.SessionResponse;
import br.com.learnenglish.dto.request.VerifyRequest;
import br.com.learnenglish.service.AuthService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Login")
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @PostMapping("/code")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void requestCode(@Valid @RequestBody CodeRequest request) {
        auth.requestCode(request);
    }

    @PostMapping("/verify")
    public SessionResponse verify(@Valid @RequestBody VerifyRequest request) {
        return auth.verify(request);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "bearer")
    public void logout(@RequestHeader(name = "Authorization", required = false) String token) {
        auth.logout(token);
    }
}
