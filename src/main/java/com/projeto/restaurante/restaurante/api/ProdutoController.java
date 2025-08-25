package com.projeto.restaurante.restaurante.api;

import com.projeto.restaurante.restaurante.api.dto.*;
import com.projeto.restaurante.restaurante.application.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api/produtos") @RequiredArgsConstructor
public class ProdutoController {
    private final ProdutoService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProdutoDTO criar(@RequestBody @Valid ProdutoCreateDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<ProdutoDTO> listar(@RequestParam(required = false) Boolean disponivel) {
        return service.listar(disponivel);
    }

    @PutMapping("/{id}")
    public ProdutoDTO atualizar(@PathVariable Long id, @RequestBody @Valid ProdutoCreateDTO dto) {
        return service.atualizar(id, dto);
    }

    @PatchMapping("/{id}/disponibilidade") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disponibilidade(@PathVariable Long id, @RequestParam boolean disponivel) {
        service.alterarDisponibilidade(id, disponivel);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}