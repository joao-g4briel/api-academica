package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Professor;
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
class ProfessorServiceTest {

    @Mock
    private ProfessorRepository professorRepository;

    @InjectMocks
    private ProfessorService professorService;

    private Professor professor;

    @BeforeEach
    void setUp() {
        professor = new Professor();
        professor.setId(1L);
        professor.setNome("João Silva");
        professor.setEmail("joao@faculdade.com");
    }

    @Test
    void deveSalvarProfessor() {
        when(professorRepository.save(professor)).thenReturn(professor);

        Professor salvo = professorService.salvar(professor);

        assertThat(salvo.getNome()).isEqualTo("João Silva");
        verify(professorRepository, times(1)).save(professor);
    }

    @Test
    void deveListarProfessores() {
        when(professorRepository.findAll()).thenReturn(List.of(professor));

        List<Professor> lista = professorService.listar();

        assertThat(lista).hasSize(1);
        assertThat(lista.get(0).getEmail()).isEqualTo("joao@faculdade.com");
    }

    @Test
    void deveAtualizarProfessor() {
        Professor dadosNovos = new Professor();
        dadosNovos.setNome("João Atualizado");
        dadosNovos.setEmail("novo@faculdade.com");

        when(professorRepository.findById(1L)).thenReturn(Optional.of(professor));
        when(professorRepository.save(any())).thenReturn(professor);

        Professor atualizado = professorService.atualizar(1L, dadosNovos);

        assertThat(atualizado.getNome()).isEqualTo("João Atualizado");
        assertThat(atualizado.getEmail()).isEqualTo("novo@faculdade.com");
    }

    @Test
    void deveLancarExcecaoAoAtualizarProfessorInexistente() {
        when(professorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> professorService.atualizar(99L, professor))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Professor não encontrado");
    }

    @Test
    void deveDeletarProfessor() {
        when(professorRepository.existsById(1L)).thenReturn(true);

        professorService.deletar(1L);

        verify(professorRepository, times(1)).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoAoDeletarProfessorInexistente() {
        when(professorRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> professorService.deletar(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Professor não encontrado");
    }
}