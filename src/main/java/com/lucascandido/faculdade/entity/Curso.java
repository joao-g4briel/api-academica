package com.lucascandido.faculdade.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(name = "carga_horaria", nullable = false)
    private Integer cargaHoraria;

    @ManyToMany
    @JoinTable(
            name = "curso_professor", // tabela intermediária
            joinColumns = @JoinColumn(name = "curso_id"),
            inverseJoinColumns = @JoinColumn(name = "professor_id")
    )
    private List<Professor> professores = new ArrayList<>();

    public Curso() {}

    public Long getId() {return id;}

    public void setId(Long id) {this.id = id;}

    public String getNome() {return nome;}

    public void setNome(String nome) {this.nome = nome;}

    public Integer getCargaHoraria() {return cargaHoraria;}

    public void setCargaHoraria(Integer cargaHoraria) {this.cargaHoraria = cargaHoraria;}

    public List<Professor> getProfessores() { return professores; }

    public void setProfessores(List<Professor> professores) { this.professores = professores; }
}
