package br.com.mesko.dto;

public record AuthRequest(
        String username,
        String email,
        String password,
        String role
) {}
