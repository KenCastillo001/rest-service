package org.acme.DTO;

public record LoginRequest(
        String username,
        String password
) {}
