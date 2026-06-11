package com.lucascandido.faculdade.repository;

import com.lucascandido.faculdade.entity.Curso;
import com.lucascandido.faculdade.entity.Professor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
class CursoRepositoryTest {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    private Curso curso;

    @BeforeEach
    void setUp() {
        Professor professor = new Professor();
        professor.setNome("João Silva");
        professor.setEmail("joao@faculdade.com");
        professorRepository.save(professor);

        curso = new Curso();
        curso.setNome("Engenharia de Software");
        curso.setCargaHoraria(80);
        curso.setProfessores(List.of(professor));
        cursoRepository.save(curso);
    }

    @Test
    void deveSalvarEBuscarCurso() {
        assertThat(cursoRepository.findById(curso.getId())).isPresent();
    }

    @Test
    void deveListarCursos() {
        assertThat(cursoRepository.findAll()).hasSize(1);
    }

    @Test
    void deveDeletarCurso() {
        cursoRepository.deleteById(curso.getId());

        assertThat(cursoRepository.findById(curso.getId())).isEmpty();
    }
}