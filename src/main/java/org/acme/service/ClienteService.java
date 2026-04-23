package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.CEPResponseDTO;
import org.acme.DTO.ClienteResponseDTO;
import org.acme.DTO.CriarClienteDTO;
import org.acme.client.ViaCepRestClient;
import org.acme.model.Cliente;
import org.acme.model.Endereco;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static jakarta.ws.rs.core.Response.Status.*;
import static jakarta.ws.rs.core.Response.status;

@ApplicationScoped
public class ClienteService {
    private final List<Cliente> clientes = new ArrayList<>();

    @Inject
    @RestClient
    private ViaCepRestClient viaCepRestClient;

    public Response consultaClientes() {

        List<ClienteResponseDTO> clienteResponseDTOs = new ArrayList<>();
        clientes.forEach(c -> {
            ClienteResponseDTO clienteResponseDTO = ClienteResponseDTO.from(c);
            clienteResponseDTOs.add(clienteResponseDTO);
        });
        return status(OK).entity(clienteResponseDTOs).build();
    }

    public Response consultaClientePorDocumento(String documento) {

        Optional<Response> cliente = clientes.stream()
                .filter(c -> c.getDocumento().equals(documento))
                .findFirst()
                .map(c -> Response.ok(ClienteResponseDTO.from(c)).build());
        return cliente.orElse(status(NOT_FOUND).build());
    }

    public Response criarClient(CriarClienteDTO criarClienteDTO) {

        CEPResponseDTO cepResponseDTO = viaCepRestClient.getByCep(criarClienteDTO.cep());
        Endereco endereco = new Endereco(criarClienteDTO.cep(),
                                         criarClienteDTO.numero(),
                                         criarClienteDTO.complemento(),
                                         cepResponseDTO.logradouro(),
                                         cepResponseDTO.bairro());
        Cliente cliente = new Cliente(criarClienteDTO.nome(), criarClienteDTO.documento(), endereco);
        clientes.add(cliente);
        return status(CREATED).entity(cliente).build();
    }
}
