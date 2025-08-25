package com.projeto.restaurante.restaurante.domain;

import com.projeto.restaurante.restaurante.domain.enums.MetodoPagamento;
import com.projeto.restaurante.restaurante.domain.enums.StatusPagamento;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pagamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private Pedido pedido;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private MetodoPagamento metodo;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private StatusPagamento status = StatusPagamento.PENDENTE;
}
