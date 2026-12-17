package com.metalgomes.resource;

import com.metalgomes.dto.OrcamentoResponse;
import com.metalgomes.dto.RespostaRequest;
import com.metalgomes.dto.SolicitacaoRequest;
import com.metalgomes.model.OrcamentoStatus;
import com.metalgomes.service.OrcamentoService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/orcamentos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrcamentoResource {

    private final OrcamentoService orcamentoService;

    public OrcamentoResource(OrcamentoService orcamentoService) {
        this.orcamentoService = orcamentoService;
    }

    @POST
    public Response criar(@Valid SolicitacaoRequest request) {
        try {
            return Response.status(Response.Status.CREATED)
                    .entity(orcamentoService.criar(request))
                    .build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErroResponse(e.getMessage()))
                    .build();
        }
    }

    @GET
    public List<OrcamentoResponse> listar(@QueryParam("status") OrcamentoStatus status)
    {
        return orcamentoService.listar(status);
    }

    @GET
    @Path("/{id}")
    public OrcamentoResponse buscarPorId(@PathParam("id") String id) {
        return orcamentoService.buscarPorId(id);
    }

    @PUT
    @Path("/{id}/resposta")
    public OrcamentoResponse responder(@PathParam("id") String id,
                                       @Valid RespostaRequest request) {
        return orcamentoService.responder(id, request);
    }

    public record ErroResponse(String message) {}
}
