package org.example.funcionariosapiv2.dtos.responses;

import java.math.BigDecimal;

public record FuncionarioResponseDTO() {
    static String nome;
    static String cargo;
    static BigDecimal salario;
    static String email;
}
