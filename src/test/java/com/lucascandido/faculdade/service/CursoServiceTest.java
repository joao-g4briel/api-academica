package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Curso;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.repository.CursoRepository;
import com.lucascandido.faculdade.repository.ProfessorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CursoServiceTest {

    @Mock
    private CursoRepository cursoRepository;

    @Mock
    private ProfessorRepository professorRepository;

    @InjectMocks
    private CursoService cursoService;

    private Curso curso;
    private Professor professor;

    @BeforeEach
    void setUp() {
        professor = new Professor();
        professor.setId(1L);
        professor.setNome("João Silva");

        curso = new Curso();
        curso.setNome("Engenharia de Software");
        curso.setCargaHoraria(80);
        curso.setProfessores(List.of(professor));
    }

    @Test
    void deveSalvarCurso() {
        when(professorRepository.findAllById(List.of(1L))).thenReturn(List.of(professor));
        when(cursoRepository.save(curso)).thenReturn(curso);

        Curso salvo = cursoService.salvar(curso);

        assertThat(salvo.getNome()).isEqualTo("Engenharia de Software");
        verify(cursoRepository, times(1)).save(curso);
    }

    @Test
    void deveLancarExcecaoQuandoProfessorNaoEncontradoAoSalvar() {
        when(professorRepository.findAllById(List.of(1L))).thenReturn(List.of());

        assertThatThrownBy(() -> cursoService.salvar(curso))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Um ou mais professores não encontrados");
    }

    @Test
    void deveListarCursos() {
        when(cursoRepository.findAll()).thenReturn(List.of(curso));

        List<Curso> lista = cursoService.listar();

        assertThat(lista).hasSize(1);
        assertThat(lista.get(0).getCargaHoraria()).isEqualTo(80);
    }

    @Test
    void deveAtualizarCargaHoraria() {
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(cursoRepository.save(any())).thenReturn(curso);

        Curso atualizado = cursoService.atualizarCargaHoraria(1L, 120);

        assertThat(atualizado.getCargaHoraria()).isEqualTo(120);
    }

    @Test
    void deveDeletarCurso() {
        when(cursoRepository.existsById(1L)).thenReturn(true);

        cursoService.deletar(1L);

        verify(cursoRepository, times(1)).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarCursoInexistente() {
        when(cursoRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> cursoService.deletar(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Curso não encontrado");
    }
}