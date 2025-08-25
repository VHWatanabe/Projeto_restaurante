package com.projeto.restaurante.restaurante.api;

import com.projeto.restaurante.restaurante.api.dto.CozinhaTicketDTO;
import com.projeto.restaurante.restaurante.application.CozinhaService;
import com.projeto.restaurante.restaurante.domain.enums.EtapaCozinha;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/cozinha") @RequiredArgsConstructor
public class CozinhaController {
    private final CozinhaService service;

    @GetMapping("/tickets")
    public List<CozinhaTicketDTO> listar(@RequestParam(required=false) EtapaCozinha etapa) {
        return service.listar(etapa);
    }

    @PostMapping("/tickets/{id}/avancar")
    public CozinhaTicketDTO avancar(@PathVariable Long id) {
        return service.avancar(id);
    }
}
