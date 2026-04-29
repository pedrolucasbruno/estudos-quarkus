package org.acme.repository;

import io.quarkus.hibernate.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.model.Emprestimo;

@ApplicationScoped
public class EmprestimoRepository implements PanacheRepository<Emprestimo> {
}
