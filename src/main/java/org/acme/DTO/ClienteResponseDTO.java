package org.acme.DTO;

import org.acme.model.Cliente;

import java.util.UUID;

public record ClienteResponseDTO(UUID uuid,
                                 String nome,
                                 String documento,
                                 String cep,
                                 String logradouro,
                                 String bairro,
                                 String numero,
                                 String complemento) {

    public static ClienteResponseDTO from(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getUuid(),
                cliente.getNome(),
                cliente.getDocumento(),
                cliente.getEndereco().getCep(),
                cliente.getEndereco().getLogradouro(),
                cliente.getEndereco().getBairro(),
                cliente.getEndereco().getNumber(),
                cliente.getEndereco().getComplement()
        );
    }
}
