package org.example.funcionariosapiv2.dtos.resquests;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record FuncionarioRequestDTO(
        @NotBlank (message = "Nome é obrigatorio")
        String nome,

        @NotBlank
        String cargo,

        @Positive(message = "o salario deve ser maior que zero")
        @Digits(integer = 8, fraction = 2)
        BigDecimal salario,

        @NotBlank(message = "por favor informar um endereço de email")
        String email
) {

    public FuncionarioRequestDTO{
        if (salario != null && salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O salario deve ser maior que zero");
        }
    }
}