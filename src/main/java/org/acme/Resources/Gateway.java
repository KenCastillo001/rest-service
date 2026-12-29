package org.acme.Resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.LoginRequest;
import org.acme.DTO.LoginResponse;
import org.acme.Services.JwtService;

import java.util.Set;
import java.util.UUID;

@Path("/home")
public class Gateway {
    @Inject
    JwtService jwt;
    @Inject
    ChargeUsersService users;

    @POST
    @Path("/authenticate")
    public LoginResponse authenticate(LoginRequest req) {
        if (req == null || users.validate(req.username(), req.password()).isEmpty()) {
            throw new NotAuthorizedException("Bearer");   // responde 401
        }
        UUID code = UUID.randomUUID();
        String token = jwt.generateToken(req.username(), Set.of("user"));
        return new LoginResponse(code, token);
    }

    @POST
    @Path("/logout")
    @Produces(MediaType.TEXT_PLAIN)
    public String logout() {


        return "Hello from Quarkus REST";
    }
}
