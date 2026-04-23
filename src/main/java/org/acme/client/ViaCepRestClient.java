package org.acme.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.acme.DTO.CEPResponseDTO;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/ws")
@RegisterRestClient(configKey = "via-cep")
public interface ViaCepRestClient {

    @GET
    @Path("/{cep}/json")
    CEPResponseDTO getByCep(@PathParam("cep") String cep);
}