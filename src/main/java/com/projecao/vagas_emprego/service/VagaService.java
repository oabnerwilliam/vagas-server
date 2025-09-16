package com.projecao.vagas_emprego.service;

import com.projecao.vagas_emprego.DTO.VagaDTO;
import com.projecao.vagas_emprego.entity.Vaga;
import com.projecao.vagas_emprego.repository.VagaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VagaService {
    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    private VagaDTO toDTO(Vaga vaga) {
        return new VagaDTO(vaga.getCargo(), vaga.getEmpresa(), vaga.getCidade(), vaga.getModalidade(), vaga.getSalario());
    }
}
