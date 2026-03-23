package org.example.funcionariosapiv2.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Table(name = "funcionarios")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Getter @Setter
public class Funcionario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;
    private String cargo;
    private BigDecimal salario;
    private String email;
}
