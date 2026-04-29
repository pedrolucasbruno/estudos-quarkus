package org.acme.DTO;

import java.math.BigDecimal;

public record ParcelaResponseDTO(
        String id,
        int ordem,
        String dataVencimento,
        BigDecimal valorAmortizacao,
        BigDecimal valorJuros,
        BigDecimal valorPrestacao,
        String status,
        BigDecimal saldoDevedor
) {}
