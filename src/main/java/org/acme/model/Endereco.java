package org.acme.model;

import io.quarkus.hibernate.panache.PanacheEntity;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Endereco extends PanacheEntity {
    private String cep;
    private String number;
    private String complement;
    private String logradouro;
    private String bairro;
}
