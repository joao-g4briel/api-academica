package com.lucascandido.faculdade.controller;

import com.lucascandido.faculdade.entity.ProfessorDeletado;
import com.lucascandido.faculdade.repository.ProfessorDeletadoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/professores/deletados")
public class ProfessorDeletadoController {

    private final ProfessorDeletadoRepository repository;

    public ProfessorDeletadoController(ProfessorDeletadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<ProfessorDeletado>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }
}
