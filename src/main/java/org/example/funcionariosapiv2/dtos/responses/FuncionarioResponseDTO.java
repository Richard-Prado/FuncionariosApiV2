package org.example.funcionariosapiv2.dtos.responses;

import org.example.funcionariosapiv2.models.Funcionario;

import java.math.BigDecimal;

public record FuncionarioResponseDTO(
        String nome,
        String cargo,
        BigDecimal salario,
        String email
) {
    public static FuncionarioResponseDTO fromEntity(Funcionario funcionario) {
        return new FuncionarioResponseDTO(
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getSalario(),
                funcionario.getEmail()
        );
    }
}
