package com.projecao.vagas_emprego.controller;

import com.projecao.vagas_emprego.DTO.VagaDTO;
import com.projecao.vagas_emprego.service.VagaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/vagas")
public class VagaController {
    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @GetMapping()
    public List<VagaDTO> findAll() {
        return vagaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VagaDTO> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(vagaService.findById(id));
        } catch (NoSuchElementException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/pesquisa")
    public ResponseEntity<List<VagaDTO>> findByCidade(@RequestParam String cidade) {
        return ResponseEntity.ok(vagaService.findByCidade(cidade));
    }
}
