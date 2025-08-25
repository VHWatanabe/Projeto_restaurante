package com.projeto.restaurante.restaurante.application;

import com.projeto.restaurante.restaurante.api.dto.*;
import com.projeto.restaurante.restaurante.common.BusinessException;
import com.projeto.restaurante.restaurante.common.NotFoundException;
import com.projeto.restaurante.restaurante.domain.*;
import com.projeto.restaurante.restaurante.domain.enums.*;
import com.projeto.restaurante.restaurante.infrastructure.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ProdutoRepository produtoRepo;
    private final MesaRepository mesaRepo;
    private final PedidoItemRepository itemRepo;
    private final CozinhaTicketRepository ticketRepo;

    @Transactional
    public PedidoDTO criar(PedidoCreateDTO dto) {
        Pedido p = new Pedido();
        if (dto.mesaId() != null) {
            Mesa mesa = mesaRepo.findById(dto.mesaId())
                    .orElseThrow(() -> new NotFoundException("Mesa não encontrada"));
            p.setMesa(mesa);
            mesa.setStatus(StatusMesa.OCUPADA);
        }
        pedidoRepo.save(p);
        return toDTO(p);
    }

    @Transactional(readOnly = true)
    public List<PedidoDTO> listar(StatusPedido status, Long mesaId) {
        List<Pedido> list;
        if (status != null) list = pedidoRepo.findByStatus(status);
        else if (mesaId != null) list = pedidoRepo.findByMesa_Id(mesaId);
        else list = pedidoRepo.findAll();
        return list.stream().map(this::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public PedidoDTO buscar(Long id) { return toDTO(getPedido(id)); }

    @Transactional
    public PedidoDTO adicionarItem(Long pedidoId, PedidoItemAddDTO dto) {
        Pedido p = getPedido(pedidoId);
        if (p.getStatus() != StatusPedido.ABERTO)
            throw new BusinessException("Só é permitido adicionar itens em pedidos ABERTOS");
        Produto prod = produtoRepo.findById(dto.produtoId())
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));
        if (!prod.isDisponivel()) throw new BusinessException("Produto indisponível");

        PedidoItem item = PedidoItem.builder()
                .pedido(p).produto(prod).quantidade(dto.quantidade())
                .precoUnitario(prod.getPreco()).build();
        itemRepo.save(item);
        p.addItem(item);
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO atualizarQuantidade(Long pedidoId, Long itemId, PedidoItemUpdateDTO dto) {
        Pedido p = getPedido(pedidoId);
        PedidoItem item = p.getItens().stream().filter(i -> i.getId().equals(itemId))
                .findFirst().orElseThrow(() -> new NotFoundException("Item não encontrado"));
        if (p.getStatus() != StatusPedido.ABERTO)
            throw new BusinessException("Só é permitido alterar itens em pedidos ABERTOS");
        item.setQuantidade(dto.quantidade());
        itemRepo.save(item);
        p.recalcTotal();
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO removerItem(Long pedidoId, Long itemId) {
        Pedido p = getPedido(pedidoId);
        if (p.getStatus() != StatusPedido.ABERTO)
            throw new BusinessException("Só é permitido remover itens em pedidos ABERTOS");
        p.removeItem(itemId);
        itemRepo.deleteById(itemId);
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO confirmar(Long id) {
        Pedido p = getPedido(id);
        if (p.getItens().isEmpty()) throw new BusinessException("Não é possível confirmar sem itens");
        if (p.getStatus() != StatusPedido.ABERTO) throw new BusinessException("Pedido não está ABERTO");
        p.setStatus(StatusPedido.CONFIRMADO);

        if (ticketRepo.findByPedido_Id(p.getId()) == null) {
            CozinhaTicket t = CozinhaTicket.builder().pedido(p).build();
            ticketRepo.save(t);
        }
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO marcarEmPreparo(Long id) {
        Pedido p = getPedido(id);
        if (p.getStatus() != StatusPedido.CONFIRMADO)
            throw new BusinessException("Pedido deve estar CONFIRMADO");
        p.setStatus(StatusPedido.EM_PREPARO);
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO marcarPronto(Long id) {
        Pedido p = getPedido(id);
        if (p.getStatus() != StatusPedido.EM_PREPARO)
            throw new BusinessException("Pedido deve estar EM_PREPARO");
        p.setStatus(StatusPedido.PRONTO);
        CozinhaTicket t = ticketRepo.findByPedido_Id(p.getId());
        if (t != null) t.setEtapa(EtapaCozinha.FINALIZADO);
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO entregar(Long id) {
        Pedido p = getPedido(id);
        if (p.getStatus() != StatusPedido.PRONTO)
            throw new BusinessException("Pedido deve estar PRONTO");
        p.setStatus(StatusPedido.ENTREGUE);
        if (p.getMesa() != null) p.getMesa().setStatus(StatusMesa.LIVRE);
        return toDTO(p);
    }

    @Transactional
    public PedidoDTO cancelar(Long id) {
        Pedido p = getPedido(id);
        if (p.getStatus() == StatusPedido.ENTREGUE)
            throw new BusinessException("Não é possível cancelar pedido ENTREGUE");
        p.setStatus(StatusPedido.CANCELADO);
        if (p.getMesa() != null) p.getMesa().setStatus(StatusMesa.LIVRE);
        return toDTO(p);
    }

    private Pedido getPedido(Long id) {
        return pedidoRepo.findById(id).orElseThrow(() -> new NotFoundException("Pedido não encontrado"));
    }

    private PedidoDTO toDTO(Pedido p) {
        var itens = p.getItens().stream().map(i ->
                new PedidoItemDTO(i.getId(), i.getProduto().getId(), i.getProduto().getNome(),
                        i.getQuantidade(), i.getPrecoUnitario(), i.getSubtotal())
        ).toList();
        return new PedidoDTO(p.getId(),
                p.getMesa() != null ? p.getMesa().getId() : null,
                p.getStatus(), p.getTotal(), itens);
    }
}
