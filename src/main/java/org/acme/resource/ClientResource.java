package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.ClienteDTO;
import org.acme.service.ClienteService;

@Path("/client")
public class ClientResource {


    @Inject
    public ClienteService clienteService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaClientes() {
        return clienteService.consultaClientes();
    }

    @GET
    @Path("/{documento}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaClientePorDocumento(@PathParam("documento") String documento) {
        return clienteService.consultaClientePorDocumento(documento);
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response criarClient(ClienteDTO clienteDTO) {
        return clienteService.criarClient(clienteDTO);
    }
}
