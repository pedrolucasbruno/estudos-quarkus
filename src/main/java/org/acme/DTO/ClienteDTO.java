package org.acme.DTO;

import org.acme.model.Endereco;

public record ClienteDTO(String nome,
                         String documento,
                         String cep,
                         String numero,
                         String complemento,
                         String logradouro,
                         String bairro) {
}
