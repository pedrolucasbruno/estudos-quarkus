package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.ConsultoriaDeTaxasDTO;
import org.acme.DTO.CriarEmprestimoRequestDTO;
import org.acme.DTO.EmprestimoResponseDTO;
import org.acme.client.ConsultoriaDeTaxasClient;
import org.acme.enums.StatusEmprestimo;
import org.acme.enums.StatusParcela;
import org.acme.enums.TipoAmortizacao;
import org.acme.exception.EmprestimoNaoEncontradoException;
import org.acme.model.Emprestimo;
import org.acme.model.Parcela;
import org.acme.repository.EmprestimoRepository;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static jakarta.ws.rs.core.Response.Status.*;
import static jakarta.ws.rs.core.Response.status;

@ApplicationScoped
public class EmprestimoService {

    @Inject
    EmprestimoRepository emprestimoRepository;

    @Inject
    @RestClient
    ConsultoriaDeTaxasClient consultoriaDeTaxasClient;


    public Response consultarEmprestimos() {
        var a = emprestimoRepository.streamAll().toList();
        List<EmprestimoResponseDTO> emprestimoResponseDTOs = new ArrayList<>();
        a.forEach(e -> emprestimoResponseDTOs.add(e.toEmprestimoResponseDTO()));
        return status(OK).entity(emprestimoResponseDTOs).build();
    }

    @Transactional
    public Response criarEmprestimo(CriarEmprestimoRequestDTO criarEmprestimoRequestDTO) {
        try {
            ConsultoriaDeTaxasDTO consultoriaDeTaxas = consultoriaDeTaxasClient.getByIdAndType(
                    criarEmprestimoRequestDTO.clienteId(),
                    criarEmprestimoRequestDTO.tipoAmortizacao()
            );

            Emprestimo emprestimo;
            if (criarEmprestimoRequestDTO.tipoAmortizacao() == TipoAmortizacao.SAC) {
                emprestimo = calcularEmprestimoSAC(criarEmprestimoRequestDTO, consultoriaDeTaxas.taxaJurosMensal());
            } else if (criarEmprestimoRequestDTO.tipoAmortizacao() == TipoAmortizacao.PRICE) {
                emprestimo = calcularEmprestimoPRICE(criarEmprestimoRequestDTO, consultoriaDeTaxas.taxaJurosMensal());
            } else {
                return status(BAD_REQUEST).entity("Tipo de amortização não suportado.").build();
            }
            emprestimoRepository.persist(emprestimo);
            return status(OK).entity(emprestimo.toEmprestimoResponseDTO()).build();
        } catch (Exception e) {
            return status(BAD_REQUEST)
                    .entity("Dados inválidos ou empréstimo rejeitado devido à avaliação de crédito na API externa.")
                    .build();
        }
    }

    @Transactional
    public Response deletarEmprestimo(String id) {
        //TODO: Continuar tratamento de erros.
        try {
            if (emprestimoRepository.find("id", UUID.fromString(id)).stream().toList().isEmpty()) {
                throw new EmprestimoNaoEncontradoException("id", "Contrato de empréstimo não encontrado.");
            }
            emprestimoRepository.delete("id", UUID.fromString(id));
            return status(NO_CONTENT).build();
        } catch (Exception e) {
            return status(NOT_FOUND).entity("Contrato de empréstimo não encontrado.").build();
        }
    }

    private Emprestimo calcularEmprestimoSAC(CriarEmprestimoRequestDTO criarEmprestimoRequestDTO, int taxaJurosMensal) {
        BigDecimal valorTotal = criarEmprestimoRequestDTO.valorTotal();
        int quantidadeParcelas = criarEmprestimoRequestDTO.quantidadeParcelas();
        BigDecimal taxaPercentual = BigDecimal.valueOf(taxaJurosMensal)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal amortizacaoConstante = valorTotal
                .divide(BigDecimal.valueOf(quantidadeParcelas), 3, RoundingMode.HALF_UP);

        List<Parcela> parcelas = new ArrayList<>();
        BigDecimal saldoDevedor = valorTotal;

        for (int i = 1; i <= quantidadeParcelas; i++) {
            BigDecimal valorJuros = saldoDevedor.multiply(taxaPercentual);

            BigDecimal valorPrestacao = amortizacaoConstante.add(valorJuros);

            BigDecimal novoSaldoDevedor = saldoDevedor.subtract(amortizacaoConstante);

            LocalDate dataVencimento = LocalDate.now().plusMonths(i);

            Parcela parcela = new Parcela();
            parcela.setUUID(UUID.randomUUID());
            parcela.setOrdem(i);
            parcela.setDataVencimento(dataVencimento);
            parcela.setValorAmortizacao(amortizacaoConstante);
            parcela.setValorJuros(valorJuros);
            parcela.setValorPrestacao(valorPrestacao);
            parcela.setStatus(StatusParcela.PENDENTE);
            parcela.setSaldoDevedor(novoSaldoDevedor.setScale(2, RoundingMode.HALF_UP));

            parcelas.add(parcela);
            saldoDevedor = novoSaldoDevedor;
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(UUID.randomUUID());
        emprestimo.setClienteId(criarEmprestimoRequestDTO.clienteId());
        emprestimo.setValorTotal(valorTotal);
        emprestimo.setQuantidadeParcelas(quantidadeParcelas);
        emprestimo.setTipoAmortizacao(TipoAmortizacao.SAC);
        emprestimo.setTaxaJurosMensal(taxaJurosMensal);
        emprestimo.setStatus(StatusEmprestimo.PENDENTE);
        emprestimo.setParcelas(parcelas);

        return emprestimo;
    }

    private Emprestimo calcularEmprestimoPRICE(CriarEmprestimoRequestDTO criarEmprestimoRequestDTO, int taxaJurosMensal) {
        BigDecimal valorTotal = criarEmprestimoRequestDTO.valorTotal();
        int quantidadeParcelas = criarEmprestimoRequestDTO.quantidadeParcelas();
        BigDecimal taxaPercentual = BigDecimal.valueOf(taxaJurosMensal)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal umaMailTaxa = BigDecimal.ONE.add(taxaPercentual);
        BigDecimal numerador = taxaPercentual.multiply(
                umaMailTaxa.pow(quantidadeParcelas)
        );
        BigDecimal denominador = umaMailTaxa.pow(quantidadeParcelas).subtract(BigDecimal.ONE);

        BigDecimal fatorPrestacao = numerador.divide(
                denominador,
                6,
                RoundingMode.HALF_UP
        );

        BigDecimal prestacaoFixa = valorTotal
                .multiply(fatorPrestacao)
                .setScale(2, RoundingMode.HALF_UP);

        List<Parcela> parcelas = new ArrayList<>();
        BigDecimal saldoDevedor = valorTotal;

        for (int i = 1; i <= quantidadeParcelas; i++) {
            BigDecimal valorJuros = saldoDevedor
                    .multiply(taxaPercentual)
                    .setScale(2, RoundingMode.HALF_UP);

            BigDecimal valorAmortizacao = prestacaoFixa.subtract(valorJuros);

            BigDecimal novoSaldoDevedor = saldoDevedor.subtract(valorAmortizacao);

            LocalDate dataVencimento = LocalDate.now().plusMonths(i);

            Parcela parcela = new Parcela();
            parcela.setUUID(UUID.randomUUID());
            parcela.setOrdem(i);
            parcela.setDataVencimento(dataVencimento);
            parcela.setValorAmortizacao(valorAmortizacao.setScale(2, RoundingMode.HALF_UP));
            parcela.setValorJuros(valorJuros);
            parcela.setValorPrestacao(prestacaoFixa);
            parcela.setStatus(StatusParcela.PENDENTE);
            parcela.setSaldoDevedor(novoSaldoDevedor.setScale(2, RoundingMode.HALF_UP));

            parcelas.add(parcela);
            saldoDevedor = novoSaldoDevedor;
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(UUID.randomUUID());
        emprestimo.setClienteId(criarEmprestimoRequestDTO.clienteId());
        emprestimo.setValorTotal(valorTotal);
        emprestimo.setQuantidadeParcelas(quantidadeParcelas);
        emprestimo.setTipoAmortizacao(TipoAmortizacao.PRICE);
        emprestimo.setTaxaJurosMensal(taxaJurosMensal);
        emprestimo.setStatus(StatusEmprestimo.PENDENTE);
        emprestimo.setParcelas(parcelas);

        return emprestimo;
    }
}
