package org.acme.model;

import io.quarkus.hibernate.panache.PanacheEntity;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Parcela  extends PanacheEntity {
    private BigDecimal valor;
    private int numeroDaParcela;
    private boolean pago;
}
