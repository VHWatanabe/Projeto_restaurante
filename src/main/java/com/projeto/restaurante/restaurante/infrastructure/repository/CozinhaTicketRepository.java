package com.projeto.restaurante.restaurante.infrastructure.repository;

import com.projeto.restaurante.restaurante.domain.*;
import com.projeto.restaurante.restaurante.domain.enums.EtapaCozinha;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CozinhaTicketRepository extends JpaRepository<CozinhaTicket, Long> {
    List<CozinhaTicket> findByEtapa(EtapaCozinha etapa);
    CozinhaTicket findByPedido_Id(Long pedidoId);
}