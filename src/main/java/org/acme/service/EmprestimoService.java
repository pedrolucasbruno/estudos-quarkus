package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.acme.DTO.CriarEmprestimoRequestDTO;
import org.acme.model.Emprestimo;
import org.acme.model.Parcela;
import org.acme.repository.EmprestimoRepository;

import java.util.ArrayList;
import java.util.List;

import static jakarta.ws.rs.core.Response.Status.NO_CONTENT;
import static jakarta.ws.rs.core.Response.Status.OK;
import static jakarta.ws.rs.core.Response.status;

@ApplicationScoped
public class EmprestimoService {

    @Inject
    EmprestimoRepository emprestimoRepository;

    public Response CriarEmprestimo(CriarEmprestimoRequestDTO criarEmprestimoRequestDTO) {
        List<Parcela> parcelas = new ArrayList<>();
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setParcelas(parcelas);
        return status(OK).entity(emprestimo).build();
    }

    public Response consultarEmprestimos() {
        return status(OK).build();
    }

    public Response DeletarEmprestimo(String id) {
        return status(NO_CONTENT).build();
    }
}
