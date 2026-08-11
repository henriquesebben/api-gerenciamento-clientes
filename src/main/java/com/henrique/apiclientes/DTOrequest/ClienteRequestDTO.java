package com.henrique.apiclientes.DTOrequest;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class ClienteRequestDTO {

    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private String telefone;
    private String sexo;
    private String cpf;
}
