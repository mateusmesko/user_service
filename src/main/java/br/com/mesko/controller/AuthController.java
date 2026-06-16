package br.com.mesko.controller;

import br.com.mesko.dto.AuthRequest;
import br.com.mesko.entity.User;
import br.com.mesko.repository.UserRepository;
import br.com.mesko.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final AuthService authService;

    public AuthController(
            AuthService authService,
            UserRepository userRepository
    ) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public void register(@RequestBody AuthRequest req) {
        authService.register(req);
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest req) {
        return authService.login(req);
    }

    @GetMapping("/users")
    public List<User> findAll() {

        return userRepository.findAll();
    }
}