package org.acme.DTO;

import java.util.UUID;

public record LoginResponse(
        UUID code,
        String token
) {}
