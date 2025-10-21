package com.exemplo.projetoapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/turmas") // Mantém a URL base que você já usava
public class ProjetoController {

    // 1. Injeta o Repositório para poder falar com o banco
    @Autowired
    private TurmaRepository turmaRepository;

    // --- ENDPOINT 1: Cadastro de nova turma (CREATE) ---
    // URL: POST http://localhost:8080/turmas
    @PostMapping
    public ResponseEntity<Turma> cadastrarTurma(@RequestBody Turma turma) {
        // @RequestBody pega o JSON enviado e transforma em objeto Turma
        Turma turmaSalva = turmaRepository.save(turma);
        return new ResponseEntity<>(turmaSalva, HttpStatus.CREATED);
    }

    // --- ENDPOINT 2: Busca de todas as turmas (READ) ---
    // URL: GET http://localhost:8080/turmas
    @GetMapping
    public ResponseEntity<List<Turma>> buscarTodasTurmas() {
        List<Turma> turmas = turmaRepository.findAll();
        return ResponseEntity.ok(turmas);
    }

    // --- ENDPOINT 3: Busca de uma turma por ID (READ) ---
    // URL: GET http://localhost:8080/turmas/1
    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarTurmaPorId(@PathVariable Long id) {
        Optional<Turma> turmaOptional = turmaRepository.findById(id);

        if (turmaOptional.isPresent()) {
            return ResponseEntity.ok(turmaOptional.get());
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 Not Found
        }
    }

    // --- ENDPOINT 4: Atualização de uma Turma (UPDATE) ---
    // URL: PUT http://localhost:8080/turmas/1
    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizarTurma(@PathVariable Long id, @RequestBody Turma turmaAtualizada) {
        if (!turmaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        
        turmaAtualizada.setId(id); // Garante que estamos atualizando o ID correto
        Turma turmaSalva = turmaRepository.save(turmaAtualizada);
        
        return ResponseEntity.ok(turmaSalva);
    }

    // --- ENDPOINT 5: Exclusão de uma turma (DELETE) ---
    // URL: DELETE http://localhost:8080/turmas/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirTurma(@PathVariable Long id) {
        if (!turmaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        turmaRepository.deleteById(id);
        
        return ResponseEntity.noContent().build(); // Retorna 204 No Content
    }
}