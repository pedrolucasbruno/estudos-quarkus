package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.CriarClienteRequestDTO;
import org.acme.DTO.CriarEmprestimoRequestDTO;
import org.acme.enums.TipoAmortizacao;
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
    public Response criarClient(CriarClienteRequestDTO criarClienteDTO) {
        return clienteService.criarClient(criarClienteDTO);
    }

    @GET
    @Path("/clientes/{clienteId}/taxas/{tipoAmortizacao}/elegibilidade")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaElegibilidade(@PathParam("clienteId") String clienteId, @PathParam("tipoAmortizacao") TipoAmortizacao tipoAmortizacao) {
        return clienteService.consultaElegibilidade(clienteId, tipoAmortizacao);
    }

    @GET
    @Path("/enum/{enumType}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultaEnum(@PathParam("enumType") TipoAmortizacao enumType) {
        String enumResponse = "Vazio";
        if (enumType == TipoAmortizacao.PRICE) {
            enumResponse = TipoAmortizacao.PRICE.toString();
        } else if (enumType == TipoAmortizacao.SAC) {
            enumResponse = TipoAmortizacao.SAC.toString();
        }
        System.out.println(TipoAmortizacao.PRICE);
        System.out.println(TipoAmortizacao.SAC);
        return Response.status(200).entity(enumResponse).build();
    }
}
