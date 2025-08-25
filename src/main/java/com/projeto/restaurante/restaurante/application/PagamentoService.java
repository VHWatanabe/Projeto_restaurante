package com.projeto.restaurante.restaurante.application;

import com.projeto.restaurante.restaurante.api.dto.PagamentoCreateDTO;
import com.projeto.restaurante.restaurante.api.dto.PagamentoDTO;
import com.projeto.restaurante.restaurante.common.BusinessException;
import com.projeto.restaurante.restaurante.common.NotFoundException;
import com.projeto.restaurante.restaurante.domain.Pagamento;
import com.projeto.restaurante.restaurante.domain.Pedido;
import com.projeto.restaurante.restaurante.domain.enums.StatusPagamento;
import com.projeto.restaurante.restaurante.domain.enums.StatusPedido;
import com.projeto.restaurante.restaurante.infrastructure.repository.PagamentoRepository;
import com.projeto.restaurante.restaurante.infrastructure.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class PagamentoService {
    private final PagamentoRepository pagamentoRepo;
    private final PedidoRepository pedidoRepo;

    @Transactional
    public PagamentoDTO iniciar(Long pedidoId, PagamentoCreateDTO dto) {
        Pedido pedido = pedidoRepo.findById(pedidoId)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));
        if (pedido.getStatus() == StatusPedido.CANCELADO)
            throw new BusinessException("Pedido cancelado");
        Pagamento pg = Pagamento.builder()
                .pedido(pedido)
                .valor(dto.valor())
                .metodo(dto.metodo())
                .build();
        pagamentoRepo.save(pg);
        return toDTO(pg);
    }

    @Transactional
    public PagamentoDTO aprovar(Long pagamentoId) {
        Pagamento pg = getPagamento(pagamentoId);
        pg.setStatus(StatusPagamento.APROVADO);
        return toDTO(pg);
    }

    @Transactional
    public PagamentoDTO recusar(Long pagamentoId) {
        Pagamento pg = getPagamento(pagamentoId);
        pg.setStatus(StatusPagamento.RECUSADO);
        return toDTO(pg);
    }

    @Transactional
    public PagamentoDTO estornar(Long pagamentoId) {
        Pagamento pg = getPagamento(pagamentoId);
        pg.setStatus(StatusPagamento.ESTORNADO);
        return toDTO(pg);
    }

    private Pagamento getPagamento(Long id) {
        return pagamentoRepo.findById(id).orElseThrow(() -> new NotFoundException("Pagamento não encontrado"));
    }

    private PagamentoDTO toDTO(Pagamento p) {
        return new PagamentoDTO(p.getId(), p.getPedido().getId(), p.getValor(), p.getMetodo(), p.getStatus());
    }
}
