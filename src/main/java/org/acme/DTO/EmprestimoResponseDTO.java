package org.acme.DTO;

import java.math.BigDecimal;

public record EmprestimoResponseDTO(
        String id,
        String clienteId,
        BigDecimal valorTotal,
        int quantidadeParcelas,
        String tipoAmortizacao,
        int taxaJurosMensal,
        String status,
        ParcelaResponseDTO parcelas
) {
}
