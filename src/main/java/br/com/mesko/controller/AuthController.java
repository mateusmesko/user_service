package br.com.mesko.controller;

import br.com.mesko.dto.AuthRequest;
import br.com.mesko.request.LoginRequest;
import br.com.mesko.response.LoginResponse;
import br.com.mesko.response.TokenResponse;
import br.com.mesko.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService
    ) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public void register(@RequestBody AuthRequest req) {
        authService.register(req);
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest req) {
        return authService.login(req);
    }
}