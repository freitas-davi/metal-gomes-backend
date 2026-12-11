package com.metalgomes.security;

import io.quarkus.security.identity.SecurityIdentity;
import jakarta.annotation.Priority;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.util.Set;

@Provider
@Priority(Priorities.AUTHORIZATION)
public class AdminFilter implements ContainerRequestFilter {

    private final SecurityIdentity identity;

    public AdminFilter(SecurityIdentity identity) {
        this.identity = identity;
    }

    private static final java.util.Set<String> PUBLIC_PATHS = Set.of(
            "/auth/login",
            "/q/health",
            "/q/openapi",
            "/q/swagger-ui"
    );

    @Override
    public void filter(ContainerRequestContext ctx) {
        String path = ctx.getUriInfo().getPath();
        boolean isGet = ctx.getMethod().equals("GET");

        boolean isPublic = PUBLIC_PATHS.stream().anyMatch(path::startsWith)
                || path.startsWith("/orcamentos") && ctx.getMethod().equals("POST")
                || path.startsWith("/portfolio") && isGet;

        if (isPublic) return;

        if (identity == null || identity.isAnonymous() || !identity.getRoles().contains("admin")) {
            ctx.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                        .entity("{\"message\":\"Não autorizado\"}")
                        .type("application/json")
                        .build()
            );
        }
    }
}
