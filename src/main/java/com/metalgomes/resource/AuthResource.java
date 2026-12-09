package com.metalgomes.resource;

import io.smallrye.jwt.build.Jwt;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Duration;
import java.util.Set;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @ConfigProperty(name = "admin.senha")
    String adminSenha;

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    @POST
    @Path("/login")
    public Response login(LoginRequest request) {
        if (request == null || !adminSenha.equals(request.senha)) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new ErrorResponse("Senha inválida"))
                    .build();
        }

        long expiresInSeconds = Duration.ofDays(7).toSeconds();

        String token = Jwt.issuer(issuer)
                .subject("admin")
                .groups(Set.of("admin"))
                .expiresIn(expiresInSeconds)
                .sign();

        return Response.ok(new TokenResponse(token, expiresInSeconds)).build();
    }

    public record LoginRequest(String senha) {}
    public record TokenResponse(String token, long expiresIn) {}
    public record ErrorResponse(String message) {}
}
