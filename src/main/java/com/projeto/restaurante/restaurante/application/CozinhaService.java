package com.projeto.restaurante.restaurante.application;

import com.projeto.restaurante.restaurante.api.dto.CozinhaTicketDTO;
import com.projeto.restaurante.restaurante.common.NotFoundException;
import com.projeto.restaurante.restaurante.domain.CozinhaTicket;
import com.projeto.restaurante.restaurante.domain.enums.EtapaCozinha;
import com.projeto.restaurante.restaurante.infrastructure.repository.CozinhaTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service @RequiredArgsConstructor
public class CozinhaService {
    private final CozinhaTicketRepository ticketRepo;

    @Transactional(readOnly = true)
    public List<CozinhaTicketDTO> listar(EtapaCozinha etapa) {
        List<CozinhaTicket> list = (etapa == null) ? ticketRepo.findAll() : ticketRepo.findByEtapa(etapa);
        return list.stream().map(this::toDTO).toList();
    }

    @Transactional
    public CozinhaTicketDTO avancar(Long id) {
        CozinhaTicket t = ticketRepo.findById(id).orElseThrow(() -> new NotFoundException("Ticket não encontrado"));
        t.setEtapa(EtapaCozinha.FINALIZADO);
        return toDTO(t);
    }

    private CozinhaTicketDTO toDTO(CozinhaTicket t) {
        return new CozinhaTicketDTO(t.getId(), t.getPedido().getId(), t.getEtapa(), t.getCriadoEm());
    }
}
