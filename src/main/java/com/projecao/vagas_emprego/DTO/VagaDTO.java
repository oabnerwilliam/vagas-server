package com.projecao.vagas_emprego.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VagaDTO {
    public VagaDTO(String cargo, String empresa, String cidade, String modalidade, Float salario) {
        this.cargo = cargo;
        this.empresa = empresa;
        this.cidade = cidade;
        this.modalidade = modalidade;
        this.salario = salario;
    }

    private String cargo;

    private String empresa;

    private String cidade;

    private String modalidade;

    private Float salario;
}
