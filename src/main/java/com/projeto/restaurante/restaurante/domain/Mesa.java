package com.projeto.restaurante.restaurante.domain;

import com.projeto.restaurante.restaurante.domain.enums.StatusMesa;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Mesa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private Integer numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private StatusMesa status = StatusMesa.LIVRE;
}
