package com.projeto.restaurante.restaurante.domain;

import com.projeto.restaurante.restaurante.domain.enums.EtapaCozinha;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CozinhaTicket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional=false)
    private Pedido pedido;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private EtapaCozinha etapa = EtapaCozinha.PREPARO;

    @Column(nullable=false)
    private OffsetDateTime criadoEm = OffsetDateTime.now();
}
