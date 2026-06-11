package com.lucascandido.faculdade.repository;

import com.lucascandido.faculdade.entity.Professor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
class ProfessorRepositoryTest {

    @Autowired
    private ProfessorRepository professorRepository;

    private Professor professor;

    @BeforeEach
    void setUp() {
        professor = new Professor();
        professor.setNome("João Silva");
        professor.setEmail("joao@faculdade.com");
        professorRepository.save(professor);
    }

    @Test
    void deveSalvarEBuscarProfessor() {
        Optional<Professor> encontrado = professorRepository.findById(professor.getId());

        assertThat(encontrado).isPresent();
        assertThat(encontrado.get().getNome()).isEqualTo("João Silva");
    }

    @Test
    void deveListarTodosProfessores() {
        List<Professor> lista = professorRepository.findAll();

        assertThat(lista).hasSize(1);
    }

    @Test
    void deveDeletarProfessor() {
        professorRepository.deleteById(professor.getId());

        assertThat(professorRepository.findById(professor.getId())).isEmpty();
    }

    @Test
    void deveRetornarVazioParaIdInexistente() {
        Optional<Professor> resultado = professorRepository.findById(99L);

        assertThat(resultado).isEmpty();
    }
}
