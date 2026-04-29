package org.acme.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.acme.enums.TipoAmortizacao;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Emprestimo {
    @Id
    private UUID id;

    @Column
    private String clientId;

    @Column
    private TipoAmortizacao tipoAmortizacao;

    @OneToMany
    private List<Parcela> parcelas;
}
