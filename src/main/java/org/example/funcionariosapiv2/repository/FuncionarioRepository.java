package org.example.funcionariosapiv2.repository;

import org.example.funcionariosapiv2.models.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> { }
