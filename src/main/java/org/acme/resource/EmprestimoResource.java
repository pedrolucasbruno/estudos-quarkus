package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.CriarEmprestimoRequestDTO;
import org.acme.service.EmprestimoService;

@Path("/emprestimos")
public class EmprestimoResource {

    @Inject
    private EmprestimoService emprestimoService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultarEmprestimos() {
        return emprestimoService.consultarEmprestimos();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response criarEmprestimo(CriarEmprestimoRequestDTO criarEmprestimoRequestDTO) {
        return emprestimoService.CriarEmprestimo(criarEmprestimoRequestDTO);
    }

    @DELETE
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public Response criarEmprestimo(@PathParam("id") String id) {
        return emprestimoService.DeletarEmprestimo(id);
    }
}
