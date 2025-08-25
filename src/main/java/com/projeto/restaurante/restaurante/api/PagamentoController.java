package com.projeto.restaurante.restaurante.api;

import com.projeto.restaurante.restaurante.api.dto.PagamentoCreateDTO;
import com.projeto.restaurante.restaurante.api.dto.PagamentoDTO;
import com.projeto.restaurante.restaurante.application.PagamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class PagamentoController {
    private final PagamentoService service;

    @PostMapping("/pedidos/{pedidoId}/pagamentos")
    public PagamentoDTO iniciar(@PathVariable Long pedidoId, @RequestBody PagamentoCreateDTO dto) {
        return service.iniciar(pedidoId, dto);
    }

    @PostMapping("/pagamentos/{id}/aprovar")
    public PagamentoDTO aprovar(@PathVariable Long id) { return service.aprovar(id); }

    @PostMapping("/pagamentos/{id}/recusar")
    public PagamentoDTO recusar(@PathVariable Long id) { return service.recusar(id); }

    @PostMapping("/pagamentos/{id}/estornar")
    public PagamentoDTO estornar(@PathVariable Long id) { return service.estornar(id); }
}
