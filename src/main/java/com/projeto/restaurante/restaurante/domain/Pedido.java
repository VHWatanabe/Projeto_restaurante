package com.projeto.restaurante.restaurante.domain;

import com.projeto.restaurante.restaurante.domain.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pedido {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Mesa mesa;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private StatusPedido status = StatusPedido.ABERTO;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PedidoItem> itens = new ArrayList<>();

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal total = BigDecimal.ZERO;

    @Version
    private Long versao;

    public void recalcTotal() {
        this.total = itens.stream().map(PedidoItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void addItem(PedidoItem item) {
        item.setPedido(this);
        this.itens.add(item);
        recalcTotal();
    }

    public void removeItem(Long itemId) {
        this.itens.removeIf(i -> i.getId().equals(itemId));
        recalcTotal();
    }
}
