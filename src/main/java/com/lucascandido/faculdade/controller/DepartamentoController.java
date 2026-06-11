package com.lucascandido.faculdade.controller;

import com.lucascandido.faculdade.entity.Departamento;
import com.lucascandido.faculdade.service.DepartamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departamentos")
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public ResponseEntity<List<Departamento>> listar() {
        return ResponseEntity.ok(departamentoService.listar());
    }

    @PostMapping
    public ResponseEntity<Departamento> salvar(@RequestBody Departamento departamento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departamentoService.salvar(departamento));
    }

    @PutMapping("/{id}/professores")
    public ResponseEntity<Departamento> atribuirProfessores(
            @PathVariable Long id,
            @RequestBody List<Long> professorIds
    ) {
        return ResponseEntity.ok(departamentoService.atribuirProfessores(id, professorIds));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        departamentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
