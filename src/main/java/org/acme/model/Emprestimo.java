package org.acme.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.acme.DTO.EmprestimoResponseDTO;
import org.acme.enums.StatusEmprestimo;
import org.acme.enums.StatusParcela;
import org.acme.enums.TipoAmortizacao;

import java.math.BigDecimal;
import java.util.Comparator;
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
    private String clienteId;

    @Column
    private BigDecimal valorTotal;

    @Column
    private int quantidadeParcelas;

    @Column
    private TipoAmortizacao tipoAmortizacao;

    @Column
    private int taxaJurosMensal;

    @Column
    private StatusEmprestimo status;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Parcela> parcelas;

    public EmprestimoResponseDTO toEmprestimoResponseDTO() {
        return new EmprestimoResponseDTO(
                this.id.toString(),
                this.clienteId,
                this.valorTotal,
                this.quantidadeParcelas,
                this.tipoAmortizacao.name(),
                this.taxaJurosMensal,
                this.status.name(),
                this.parcelas
                        .stream()
                        .sorted(Comparator.comparingInt(Parcela::getOrdem))
                        .filter(p -> p.getStatus() == StatusParcela.PENDENTE)
                        .findFirst()
                        .map(Parcela::toParcelaResponseDTO)
                        .orElse(null)
        );
    }
}
