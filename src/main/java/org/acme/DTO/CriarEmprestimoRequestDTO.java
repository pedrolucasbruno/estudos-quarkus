package org.acme.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.acme.enums.TipoAmortizacao;

import java.math.BigDecimal;

public record CriarEmprestimoRequestDTO(
        String clientId,
        TipoAmortizacao tipoAmortizacao,
        @Min(1)
        @Max(480)
        int quantidadeParcelas,
        BigDecimal valorEmprestimo) {
}
