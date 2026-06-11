package com.lucascandido.faculdade.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_professor_deletado")
public class ProfessorDeletado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "professor_id", nullable = false)
    private Long professorId;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String email;

    @Column(name = "deletado_em", nullable = false)
    private LocalDateTime deletadoEm;

    public ProfessorDeletado() {}

    public ProfessorDeletado(Professor professor) {
        this.professorId = professor.getId();
        this.nome = professor.getNome();
        this.email = professor.getEmail();
        this.deletadoEm = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getProfessorId() { return professorId; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public LocalDateTime getDeletadoEm() { return deletadoEm; }
}