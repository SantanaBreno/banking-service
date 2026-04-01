package br.com.banking.controller;

import br.com.banking.dto.Agencia;
import br.com.banking.service.AgenciaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import org.jboss.resteasy.reactive.RestResponse;

@Path("/agencia")
public class AgenciaController {

    @Inject
    private AgenciaService agenciaService;

    @POST
    public RestResponse<Void> cadastrar(Agencia agencia, @Context UriInfo uriInfo) {
        agenciaService.register(agencia);
        return RestResponse.created(uriInfo.getAbsolutePath());
    }

    @GET
    @Path("{id}")
    public RestResponse<Agencia> buscarPorId(Long id) {
        agenciaService.searchById(id);
        return RestResponse.ok();
    }

    @DELETE
    @Path("{id}")
    public RestResponse<Void> deletar(Long id) {
        agenciaService.delete(id);
        return RestResponse.ok();
    }

    @PUT
    public RestResponse<Void> alterar(Agencia agencia) {
        agenciaService.update(agencia);
        return RestResponse.ok();
    }
}
