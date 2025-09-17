package com.projecao.vagas_emprego.DTO;

import lombok.Getter;
import lombok.Setter;

public record VagaDTO (
    String cargo,

    String empresa,

    String cidade,

    String modalidade,

    Float salario
) {}
