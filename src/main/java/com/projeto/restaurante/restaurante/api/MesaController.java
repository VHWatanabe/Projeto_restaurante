package com.projeto.restaurante.restaurante.api;

import com.projeto.restaurante.restaurante.api.dto.MesaCreateDTO;
import com.projeto.restaurante.restaurante.api.dto.MesaDTO;
import com.projeto.restaurante.restaurante.application.MesaService;
import com.projeto.restaurante.restaurante.domain.enums.StatusMesa;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/mesas") @RequiredArgsConstructor
public class MesaController {
    private final MesaService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public MesaDTO criar(@RequestBody @Valid MesaCreateDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<MesaDTO> listar() { return service.listar(); }

    @PatchMapping("/{id}/status")
    public MesaDTO alterarStatus(@PathVariable Long id, @RequestParam StatusMesa status) {
        return service.alterarStatus(id, status);
    }
}
