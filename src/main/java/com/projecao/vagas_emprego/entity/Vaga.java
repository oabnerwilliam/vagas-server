package com.projecao.vagas_emprego.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "tb_vagas")
public class Vaga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String cargo;

    @Column(nullable = false, length = 120)
    private String empresa;

    @Column(nullable = false, length = 80)
    private String cidade;

    @Column(length = 20)
    private String modalidade;

    @Column
    private Float salario;

    @Column(nullable = false, name = "dt_publicacao")
    private Date dtPublicacao;
}
