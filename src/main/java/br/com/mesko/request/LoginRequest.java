package br.com.mesko.request;

public record LoginRequest(
        String username,
        String password
) {}
