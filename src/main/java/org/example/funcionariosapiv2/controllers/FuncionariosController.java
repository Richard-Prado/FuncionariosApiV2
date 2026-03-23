package org.example.funcionariosapiv2.controllers;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.funcionariosapiv2.dtos.responses.FuncionarioResponseDTO;
import org.example.funcionariosapiv2.dtos.resquests.FuncionarioRequestDTO;
import org.example.funcionariosapiv2.models.Funcionario;
import org.example.funcionariosapiv2.repository.FuncionarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@Tag(name = "Funcionários", description = "Endpoints para gerenciar funcionários")
public class FuncionariosController {

    private final FuncionarioRepository funcionarioRepository;

    public FuncionariosController(FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> getAllFuncionarios() {
        List<FuncionarioResponseDTO> funcionarios = funcionarioRepository.findAll()
                .stream()
                .map(FuncionarioResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok().body(funcionarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> getFuncionarioById(@PathVariable Long id) {
        return funcionarioRepository.findById(id)
                .map(FuncionarioResponseDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/criar")
    public ResponseEntity<FuncionarioResponseDTO> criarFuncionario(@Valid @RequestBody FuncionarioRequestDTO dto) {
        Funcionario funcionario = Funcionario.builder()
                .nome(dto.nome())
                .cargo(dto.cargo())
                .salario(dto.salario())
                .email(dto.email())
                .build();

        Funcionario salvo = funcionarioRepository.save(funcionario);

        FuncionarioResponseDTO responseDTO = FuncionarioResponseDTO.fromEntity(salvo);

        return ResponseEntity.status(201).body(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> atualizarFuncionario(
            @PathVariable Long id,
            @Valid @RequestBody FuncionarioRequestDTO dto) {

        return funcionarioRepository.findById(id)
                .map(existingFuncionario -> {

                    Funcionario atualizado = Funcionario.builder()
                            .id(existingFuncionario.getId())
                            .nome(dto.nome())
                            .cargo(dto.cargo())
                            .salario(dto.salario())
                            .email(dto.email())
                            .build();

                    Funcionario salvo = funcionarioRepository.save(atualizado);
                    return ResponseEntity.ok(FuncionarioResponseDTO.fromEntity(salvo));
                })
                .orElse(ResponseEntity.notFound().build()); // 404 se não existir
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFuncionario(@PathVariable Long id) {
        return funcionarioRepository.findById(id)
                .map(funcionario -> {
                    funcionarioRepository.delete(funcionario);
                    return ResponseEntity.noContent().<Void>build(); // 204 No Content
                })
                .orElse(ResponseEntity.notFound().build()); // 404 se não existir
    }
}
