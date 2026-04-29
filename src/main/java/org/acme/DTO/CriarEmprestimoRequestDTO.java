package org.acme.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.acme.enums.TipoAmortizacao;

import java.math.BigDecimal;

public record CriarEmprestimoRequestDTO(
        @NotBlank
        String clienteId,

        @NotBlank
        @Min(100)
        @Max(10000000)
        BigDecimal valorTotal,

        @NotBlank
        @Min(1)
        @Max(480)
        int quantidadeParcelas,

        @NotBlank
        TipoAmortizacao tipoAmortizacao) {}
