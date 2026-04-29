package org.acme.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.acme.DTO.ConsultoriaDeTaxasDTO;
import org.acme.enums.TipoAmortizacao;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/v1")
@RegisterRestClient(configKey = "consultoria-taxas")
public interface ConsultoriaDeTaxasClient {

    @GET
    @Path("/taxas/elegibilidade")
    ConsultoriaDeTaxasDTO getByIdAndType(@QueryParam("clienteId") String clienteId,
                                         @QueryParam("tipoAmortizacao") TipoAmortizacao tipoAmortizacao);
}
