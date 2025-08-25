package com.projeto.restaurante.restaurante.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Produto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nome;

    private String descricao;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal preco;

    @ManyToOne(optional=false)
    private Categoria categoria;

    @Column(nullable=false)
    private boolean disponivel = true;
}
