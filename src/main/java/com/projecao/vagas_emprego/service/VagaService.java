package com.projecao.vagas_emprego.service;

import com.projecao.vagas_emprego.DTO.VagaDTO;
import com.projecao.vagas_emprego.entity.Vaga;
import com.projecao.vagas_emprego.repository.VagaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class VagaService {
    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    private VagaDTO toDTO(Vaga vaga) {
        return new VagaDTO(vaga.getCargo(), vaga.getEmpresa(), vaga.getCidade(), vaga.getModalidade(), vaga.getSalario());
    }

    public List<VagaDTO> findAll() {
        return vagaRepository.findAll().stream().map(this::toDTO).toList();
    }

    public VagaDTO findById(Long id) {
        if (vagaRepository.findById(id).isPresent()) {
            return this.toDTO(vagaRepository.findById(id).orElseThrow(()->new NoSuchElementException("Vaga não encontrada: "+id)));
        };
        return null;
    }

    public List<VagaDTO> findByCidade(String cidade) {
        return vagaRepository.findByCidade(cidade).stream().map(this::toDTO).toList();
    }
}
