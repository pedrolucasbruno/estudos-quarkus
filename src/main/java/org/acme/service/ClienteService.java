package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.*;
import org.acme.client.ConsultoriaDeTaxasClient;
import org.acme.client.ViaCepRestClient;
import org.acme.enums.TipoAmortizacao;
import org.acme.exception.ClienteDuplicadoException;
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
    ClienteRepository clienteRepository;

    @Inject
    @RestClient
    ViaCepRestClient viaCepRestClient;

    @Inject
    @RestClient
    ConsultoriaDeTaxasClient consultoriaDeTaxasClient;

    public Response consultaClientes() {
        List<ClienteResponseDTO> clienteResponseDTOs = clienteRepository.streamAll().map(ClienteResponseDTO::from).toList();
        return status(OK).entity(clienteResponseDTOs).build();
    }

    public Response consultaClientePorDocumento(String documento) {
        Optional<Cliente> cliente = clienteRepository.find("documento", documento).firstResultOptional();
        return status(OK).entity(cliente).build();
    }

    @Transactional
    public Response criarClient(CriarClienteRequestDTO criarClienteRequestDTO) {
        if (clienteRepository.count("documento", criarClienteRequestDTO.documento()) > 0) {
            throw new ClienteDuplicadoException("documento", "Já existe um cliente cadastrado com esse documento.");
        }

        CEPResponseDTO cepResponseDTO = viaCepRestClient.getByCep(criarClienteRequestDTO.cep());
        Endereco endereco = new Endereco(criarClienteRequestDTO.cep(),
                                         criarClienteRequestDTO.numero(),
                                         criarClienteRequestDTO.complemento(),
                                         cepResponseDTO.logradouro(),
                                         cepResponseDTO.bairro());
        Cliente cliente = new Cliente(UUID.randomUUID(),
                                      criarClienteRequestDTO.nome(),
                                      criarClienteRequestDTO.documento(),
                                      endereco);
        clienteRepository.persistAndFlush(cliente);
        return status(CREATED).entity(cliente).build();
    }

    public Response consultaElegibilidade(String clienteId, TipoAmortizacao tipoAmortizacao) {
        ConsultoriaDeTaxasDTO consultoriaDeTaxasDTO = consultoriaDeTaxasClient.getByIdAndType(clienteId, tipoAmortizacao);
        return status(OK).entity(consultoriaDeTaxasDTO).build();
    }
}
