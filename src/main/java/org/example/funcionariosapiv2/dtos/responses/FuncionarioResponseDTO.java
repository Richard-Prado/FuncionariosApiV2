package org.example.funcionariosapiv2.dtos.responses;

import java.math.BigDecimal;

public record FuncionarioResponseDTO(
        String nome,
        String cargo,
        BigDecimal salario,
        String email
) {}
