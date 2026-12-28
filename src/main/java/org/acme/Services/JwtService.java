package org.acme.Services;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Duration;
import java.util.Set;

@ApplicationScoped
public class JwtService {
    public String generateToken(String username,Set<String> roles) {
        return Jwt.issuer("https://miapp.com/issuer")
                .upn(username)
                .groups(roles)
                .expiresIn(3600)
                .sign();
    }

    ;
}
