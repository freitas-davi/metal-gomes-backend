package com.metalgomes.resource;

import com.metalgomes.dto.PortfolioItemResponse;
import com.metalgomes.dto.PortfolioUpdateRequest;
import com.metalgomes.dto.PortfolioUploadForm;
import com.metalgomes.service.FileStorageService;
import com.metalgomes.service.PortfolioService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;

import java.io.File;
import java.net.URLConnection;
import java.util.List;

@Path("/portfolio")
public class PortfolioResource {

    private final PortfolioService portfolioService;
    private final FileStorageService fileStorageService;

    public PortfolioResource(PortfolioService portfolioService, FileStorageService fileStorageService) {
        this.portfolioService = portfolioService;
        this.fileStorageService = fileStorageService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<PortfolioItemResponse> listar(@QueryParam("category") String category) {
        return portfolioService.listar(category);
    }

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    public Response criar(@BeanParam @Valid PortfolioUploadForm form) {
        try {
            return Response.status(Response.Status.CREATED)
                    .entity(portfolioService.criar(form))
                    .build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErroResponse(e.getMessage()))
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public PortfolioItemResponse atualizar(@PathParam("id") String id, @Valid PortfolioUpdateRequest request) {
        return portfolioService.atualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response remover(@PathParam("id") String id) {
        portfolioService.remover(id);
        return Response.noContent().build();
    }

    /**
     * Serve o arquivo de imagem gravado em disco. Caminho público, sem
     * dependência de resource estático empacotado no jar.
     */
    @GET
    @Path("/imagens/{nomeArquivo}")
    public RestResponse<File> servirImagem(@PathParam("nomeArquivo") String nomeArquivo) {
        if (nomeArquivo.contains("..") || nomeArquivo.contains("/") || nomeArquivo.contains("\\")) {
            return RestResponse.status(Response.Status.BAD_REQUEST);
        }

        File arquivo = fileStorageService.caminhoDe(nomeArquivo).toFile();
        if (!arquivo.isFile()) {
            return RestResponse.status(Response.Status.NOT_FOUND);
        }

        String contentType = URLConnection.guessContentTypeFromName(nomeArquivo);
        return RestResponse.ResponseBuilder.ok(arquivo)
                .header("Content-Type", contentType != null ? contentType : "application/octet-stream")
                .header("Cache-Control", "public, max-age=31536000, immutable")
                .build();
    }

    public record ErroResponse(String message) {}
}
