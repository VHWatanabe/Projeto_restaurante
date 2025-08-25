package com.projeto.restaurante.restaurante.infrastructure.repository;

import com.projeto.restaurante.restaurante.domain.*;
import com.projeto.restaurante.restaurante.domain.enums.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByStatus(StatusPedido status);
    List<Pedido> findByMesa_Id(Long mesaId);
}