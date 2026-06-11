package com.lucascandido.faculdade.controller;

import com.lucascandido.faculdade.entity.Curso;
import com.lucascandido.faculdade.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Curso> listar() {
        return service.listar();
    }

    @PostMapping
    public Curso salvar(@RequestBody Curso curso) {
        return service.salvar(curso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizar(@PathVariable Long id, @RequestBody Curso curso) {
        return ResponseEntity.ok(service.atualizar(id, curso));
    }

    @PatchMapping("/{id}/carga-horaria")
    public ResponseEntity<Curso> atualizarCargaHoraria(@PathVariable Long id, @RequestBody Integer cargaHoraria) {
        return ResponseEntity.ok(service.atualizarCargaHoraria(id, cargaHoraria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
