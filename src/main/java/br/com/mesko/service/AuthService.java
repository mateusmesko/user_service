package br.com.mesko.service;

import br.com.mesko.dto.AuthRequest;
import br.com.mesko.entity.User;
import br.com.mesko.repository.UserRepository;
import br.com.mesko.request.LoginRequest;
import br.com.mesko.response.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final JwtService jwtService;

    public void register(AuthRequest req) {
        User user = new User();
        user.setUsername(req.username());
        user.setEmail(req.email());
        user.setPassword(req.password());

        repository.save(user);
    }

    public String login(AuthRequest req) {

        User user = repository.findByUsername(req.username())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!req.password().equals(user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(user);
    }
}