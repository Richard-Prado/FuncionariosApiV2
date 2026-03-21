package org.example.funcionariosapiv2.models;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "funcionarios")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Funcionario {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;
    private String cargo;
    private String salario;
    private String email;
}
