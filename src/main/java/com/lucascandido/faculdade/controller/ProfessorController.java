package com.lucascandido.faculdade.controller;


import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.service.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> listar() {
        return service.listar();
    }

    @PostMapping
    public Professor salvar(@RequestBody Professor professor) {return service.salvar(professor);}

    @PutMapping("/{id}")
    public ResponseEntity<Professor> atualizar(@PathVariable Long id, @RequestBody Professor professor) {
        return ResponseEntity.ok(service.atualizar(id, professor));
    }

    @PatchMapping("/{id}/email")
    public ResponseEntity<Professor> atualizarEmail(@PathVariable Long id, @RequestBody String email) {
        return ResponseEntity.ok(service.atualizarEmail(id, email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}



