package org.acme.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.acme.DTO.ConsultoriaDeTaxasDTO;
import org.acme.enums.TipoAmortizacao;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/ws")
@RegisterRestClient(configKey = "consultoria-taxas")
public interface ConsultoriaDeTaxasClient {

    @GET
    @Path("/taxas/elegibilidade")
    ConsultoriaDeTaxasDTO getByIdAndType(String clienteId, TipoAmortizacao tipoAmortizacao);
}
