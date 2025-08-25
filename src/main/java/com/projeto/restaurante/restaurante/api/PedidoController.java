package com.projeto.restaurante.restaurante.api;

import com.projeto.restaurante.restaurante.api.dto.*;
import com.projeto.restaurante.restaurante.application.PedidoService;
import com.projeto.restaurante.restaurante.domain.enums.StatusPedido;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/pedidos") @RequiredArgsConstructor
public class PedidoController {
    private final PedidoService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PedidoDTO criar(@RequestBody @Valid PedidoCreateDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<PedidoDTO> listar(@RequestParam(required=false) StatusPedido status,
                                  @RequestParam(required=false) Long mesaId) {
        return service.listar(status, mesaId);
    }

    @GetMapping("/{id}")
    public PedidoDTO buscar(@PathVariable Long id) { return service.buscar(id); }

    @PostMapping("/{id}/itens")
    public PedidoDTO addItem(@PathVariable Long id, @RequestBody @Valid PedidoItemAddDTO dto) {
        return service.adicionarItem(id, dto);
    }

    @PatchMapping("/{id}/itens/{itemId}")
    public PedidoDTO atualizarQtd(@PathVariable Long id, @PathVariable Long itemId,
                                  @RequestBody @Valid PedidoItemUpdateDTO dto) {
        return service.atualizarQuantidade(id, itemId, dto);
    }

    @DeleteMapping("/{id}/itens/{itemId}")
    public PedidoDTO removerItem(@PathVariable Long id, @PathVariable Long itemId) {
        return service.removerItem(id, itemId);
    }

    @PostMapping("/{id}/confirmar")
    public PedidoDTO confirmar(@PathVariable Long id) { return service.confirmar(id); }

    @PostMapping("/{id}/em-preparo")
    public PedidoDTO emPreparo(@PathVariable Long id) { return service.marcarEmPreparo(id); }

    @PostMapping("/{id}/pronto")
    public PedidoDTO pronto(@PathVariable Long id) { return service.marcarPronto(id); }

    @PostMapping("/{id}/entregar")
    public PedidoDTO entregar(@PathVariable Long id) { return service.entregar(id); }

    @PostMapping("/{id}/cancelar")
    public PedidoDTO cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
