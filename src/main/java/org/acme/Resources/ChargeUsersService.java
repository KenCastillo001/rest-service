package org.acme.Resources;

import tools.jackson.databind.ObjectMapper;
import io.quarkus.runtime.Startup;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

@Startup
@ApplicationScoped
public class ChargeUsersService {

    public record User(Long id, String username, String password) {}
    public record UsersFile(List<User> users) {}

    @Inject
    ObjectMapper mapper;

    private List<User> users;

    @PostConstruct
    void charge() {
        try (InputStream in = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("users.json")) {
            if (in == null) {
                throw new IllegalStateException("No se encontró users.json");
            }
            users = mapper.readValue(in, UsersFile.class).users();
        } catch (IOException e) {
            throw new IllegalStateException("users.json no es válido", e);
        }
    }

    public Optional<User> validate(String username, String password) {
        return users.stream()
                .filter(u -> u.username().equals(username)
                        && u.password().equals(password))
                .findFirst();
    }
}