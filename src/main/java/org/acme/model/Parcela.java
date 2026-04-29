package org.acme.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.acme.DTO.ParcelaResponseDTO;
import org.acme.enums.StatusParcela;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Parcela {
    @Id
    private UUID UUID;
    private int ordem;
    private LocalDate dataVencimento;
    private BigDecimal valorAmortizacao;
    private BigDecimal valorJuros;
    private BigDecimal valorPrestacao;
    private StatusParcela status;
    private BigDecimal saldoDevedor;

    public ParcelaResponseDTO toParcelaResponseDTO() {
        return new ParcelaResponseDTO(
                this.UUID.toString(),
                this.ordem,
                this.dataVencimento.toString(),
                this.valorAmortizacao,
                this.valorJuros,
                this.valorPrestacao,
                this.status.name(),
                this.saldoDevedor
        );
    }
}
