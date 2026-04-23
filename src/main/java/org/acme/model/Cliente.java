package org.acme.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class Cliente {
    private final UUID uuid = UUID.randomUUID();
    private String nome;
    private String documento;
    private Endereco endereco;

    public Cliente(String nome, String documento, Endereco endereco) {
        this.nome = nome;
        this.documento = documento;
        this.endereco = endereco;
    }
}
