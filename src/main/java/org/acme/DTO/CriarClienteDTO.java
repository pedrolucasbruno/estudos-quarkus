package org.acme.DTO;

public record CriarClienteDTO(String nome,
                              String documento,
                              String cep,
                              String numero,
                              String complemento) {
}

