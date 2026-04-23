package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.ClienteDTO;
import org.acme.model.Cliente;
import org.acme.model.Endereco;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static jakarta.ws.rs.core.Response.Status.*;
import static jakarta.ws.rs.core.Response.status;

@ApplicationScoped
public class ClienteService {
    private List<Cliente> clientes = new ArrayList<>();

    public Response consultaClientes() {
        return status(OK).entity(clientes).build();
    }

    public Response consultaClientePorDocumento(String documento) {
        Optional<Response> cliente = clientes.stream()
                .filter(c -> c.getDocumento().equals(documento))
                .findFirst()
                .map(c -> Response.ok(c).build());
        return cliente.orElse(status(NOT_FOUND).build());
    }

    public Response criarClient(ClienteDTO clienteDTO) {
        Endereco endereco = new Endereco(clienteDTO.cep(), clienteDTO.numero(), clienteDTO.complemento(), clienteDTO.logradouro(), clienteDTO.bairro());
        Cliente cliente = new Cliente(clienteDTO.nome(), clienteDTO.documento(), endereco);
        return status(CREATED).entity(cliente).build();
    }
}
