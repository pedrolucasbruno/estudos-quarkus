package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.ClienteDTO;
import org.acme.model.Cliente;
import org.acme.model.Endereco;
import org.acme.service.ClienteService;

import java.util.ArrayList;
import java.util.List;

import static jakarta.ws.rs.core.Response.Status.*;
import static jakarta.ws.rs.core.Response.status;

@Path("/client")
public class ClientResource {
    public List<Cliente> clients = new ArrayList<>();

    @Inject
    public ClienteService clienteService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getClients() {
        Cliente cliente = new Cliente("John Doe", "123456789", new Endereco());
        clients.add(cliente);
        return status(OK).entity(clients).build();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public Response createClient(ClienteDTO clientDTO) {
        Endereco endereco = new Endereco(clientDTO.cep(), clientDTO.numero(), clientDTO.complemento(), clientDTO.logradouro(), clientDTO.bairro());
        Cliente client = new Cliente(clientDTO.nome(), clientDTO.documento(), endereco);
        return status(CREATED).entity(client).build();
    }
}
