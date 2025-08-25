package com.projeto.restaurante.restaurante.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PedidoItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    private Pedido pedido;

    @ManyToOne(optional=false)
    private Produto produto;

    @Column(nullable=false)
    private Integer quantidade;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal precoUnitario;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal subtotal;

    @PrePersist @PreUpdate
    public void prePersist() {
        if (precoUnitario == null && produto != null) {
            this.precoUnitario = produto.getPreco();
        }
        this.subtotal = precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
