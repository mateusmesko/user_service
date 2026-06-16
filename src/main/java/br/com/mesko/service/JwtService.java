package br.com.mesko.service;

import br.com.mesko.config.JwtProperties;
import br.com.mesko.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final JwtProperties props;

    public JwtService(JwtProperties props) {
        this.props = props;
    }

    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())

                // 🔥 NOVO: informações extras (claims)
                .claim("role", user.getRole())
                .claim("userId", user.getId())

                .issuedAt(new Date())
                .expiration(new Date(
                        System.currentTimeMillis() + props.expiration()
                ))

                .signWith(
                        Keys.hmacShaKeyFor(
                                props.secret().getBytes(StandardCharsets.UTF_8)
                        )
                )
                .compact();
    }
}
