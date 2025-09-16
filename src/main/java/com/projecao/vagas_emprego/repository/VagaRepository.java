package com.projecao.vagas_emprego.repository;

import com.projecao.vagas_emprego.entity.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
}
