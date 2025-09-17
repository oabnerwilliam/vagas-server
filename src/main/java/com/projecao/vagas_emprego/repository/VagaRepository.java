package com.projecao.vagas_emprego.repository;

import com.projecao.vagas_emprego.entity.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VagaRepository extends JpaRepository<Vaga, Long> {

    @Query("SELECT v from Vaga v where v.cidade = :cidade")
    List<Vaga> findByCidade(@Param("cidade") String cidade);
}
