package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.CEPResponseDTO;
import org.acme.DTO.ClienteResponseDTO;
import org.acme.DTO.CriarClienteDTO;
import org.acme.client.ViaCepRestClient;
import org.acme.model.Cliente;
import org.acme.model.Endereco;
import org.acme.repository.ClienteRepository;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static jakarta.ws.rs.core.Response.Status.*;
import static jakarta.ws.rs.core.Response.status;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    @Inject
    @RestClient
    private ViaCepRestClient viaCepRestClient;

    public Response consultaClientes() {
        List<ClienteResponseDTO> clienteResponseDTOs = clienteRepository.streamAll().map(ClienteResponseDTO::from).toList();
        return status(OK).entity(clienteResponseDTOs).build();
    }

    public Response consultaClientePorDocumento(String documento) {
        Optional<Cliente> cliente = clienteRepository.find("documento", documento).firstResultOptional();
        return status(OK).entity(cliente).build();
    }

    @Transactional
    public Response criarClient(CriarClienteDTO criarClienteDTO) {

        CEPResponseDTO cepResponseDTO = viaCepRestClient.getByCep(criarClienteDTO.cep());
        Endereco endereco = new Endereco(criarClienteDTO.cep(),
                                         criarClienteDTO.numero(),
                                         criarClienteDTO.complemento(),
                                         cepResponseDTO.logradouro(),
                                         cepResponseDTO.bairro());
        Cliente cliente = new Cliente(UUID.randomUUID() , criarClienteDTO.nome(), criarClienteDTO.documento(), endereco);
        clienteRepository.persist(cliente);
        return status(CREATED).entity(cliente).build();
    }
}
