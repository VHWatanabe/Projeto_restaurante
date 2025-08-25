package com.projeto.restaurante.restaurante.application;

import com.projeto.restaurante.restaurante.api.dto.MesaCreateDTO;
import com.projeto.restaurante.restaurante.api.dto.MesaDTO;
import com.projeto.restaurante.restaurante.common.BusinessException;
import com.projeto.restaurante.restaurante.common.NotFoundException;
import com.projeto.restaurante.restaurante.domain.Mesa;
import com.projeto.restaurante.restaurante.domain.enums.StatusMesa;
import com.projeto.restaurante.restaurante.infrastructure.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class MesaService {
    private final MesaRepository mesaRepo;

    @Transactional
    public MesaDTO criar(MesaCreateDTO dto) {
        if (mesaRepo.existsByNumero(dto.numero()))
            throw new BusinessException("Já existe mesa com esse número");
        Mesa m = Mesa.builder().numero(dto.numero()).status(StatusMesa.LIVRE).build();
        mesaRepo.save(m);
        return toDTO(m);
    }

    @Transactional(readOnly = true)
    public List<MesaDTO> listar() {
        return mesaRepo.findAll().stream().map(this::toDTO).toList();
    }

    @Transactional
    public MesaDTO alterarStatus(Long id, StatusMesa status) {
        Mesa m = mesaRepo.findById(id).orElseThrow(() -> new NotFoundException("Mesa não encontrada"));
        m.setStatus(status);
        return toDTO(m);
    }

    private MesaDTO toDTO(Mesa m) {
        return new MesaDTO(m.getId(), m.getNumero(), m.getStatus());
    }
}
