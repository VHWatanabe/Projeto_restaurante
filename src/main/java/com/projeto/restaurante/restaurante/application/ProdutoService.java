package com.projeto.restaurante.restaurante.application;

import com.projeto.restaurante.restaurante.api.dto.*;
import com.projeto.restaurante.restaurante.common.NotFoundException;
import com.projeto.restaurante.restaurante.domain.Categoria;
import com.projeto.restaurante.restaurante.domain.Produto;
import com.projeto.restaurante.restaurante.infrastructure.repository.CategoriaRepository;
import com.projeto.restaurante.restaurante.infrastructure.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtoRepo;
    private final CategoriaRepository categoriaRepo;

    @Transactional
    public ProdutoDTO criar(ProdutoCreateDTO dto) {
        Categoria cat = categoriaRepo.findById(dto.categoriaId())
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada"));
        Produto p = Produto.builder()
                .nome(dto.nome())
                .descricao(dto.descricao())
                .preco(dto.preco())
                .categoria(cat)
                .disponivel(dto.disponivel() == null || dto.disponivel())
                .build();
        produtoRepo.save(p);
        return toDTO(p);
    }

    @Transactional(readOnly = true)
    public List<ProdutoDTO> listar(Boolean disponivel) {
        var list = (disponivel != null && disponivel) ? produtoRepo.findByDisponivelTrue() : produtoRepo.findAll();
        return list.stream().map(this::toDTO).toList();
    }

    @Transactional
    public ProdutoDTO atualizar(Long id, ProdutoCreateDTO dto) {
        Produto p = produtoRepo.findById(id).orElseThrow(() -> new NotFoundException("Produto não encontrado"));
        Categoria cat = categoriaRepo.findById(dto.categoriaId())
                .orElseThrow(() -> new NotFoundException("Categoria não encontrada"));
        p.setNome(dto.nome());
        p.setDescricao(dto.descricao());
        p.setPreco(dto.preco());
        p.setCategoria(cat);
        p.setDisponivel(dto.disponivel() == null || dto.disponivel());
        return toDTO(p);
    }

    @Transactional
    public void alterarDisponibilidade(Long id, boolean disponivel) {
        Produto p = produtoRepo.findById(id).orElseThrow(() -> new NotFoundException("Produto não encontrado"));
        p.setDisponivel(disponivel);
    }

    @Transactional
    public void deletar(Long id) {
        if (!produtoRepo.existsById(id)) throw new NotFoundException("Produto não encontrado");
        produtoRepo.deleteById(id);
    }

    private ProdutoDTO toDTO(Produto p) {
        return new ProdutoDTO(
                p.getId(), p.getNome(), p.getDescricao(), p.getPreco(),
                p.getCategoria().getId(), p.getCategoria().getNome(), p.isDisponivel()
        );
    }
}