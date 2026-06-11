package com.lucascandido.faculdade.service;

import com.lucascandido.faculdade.entity.Departamento;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.repository.DepartamentoRepository;
import com.lucascandido.faculdade.repository.ProfessorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartamentoServiceTest {

    @Mock
    private DepartamentoRepository departamentoRepository;

    @Mock
    private ProfessorRepository professorRepository;

    @InjectMocks
    private DepartamentoService departamentoService;

    private Departamento departamento;
    private Professor professor;

    @BeforeEach
    void setUp() {
        professor = new Professor();
        professor.setId(1L);
        professor.setNome("João Silva");

        departamento = new Departamento();
        departamento.setId(1L);
        departamento.setNome("Ciências Exatas");
        departamento.setProfessores(new ArrayList<>());
    }

    @Test
    void deveSalvarDepartamento() {
        when(departamentoRepository.save(departamento)).thenReturn(departamento);

        Departamento salvo = departamentoService.salvar(departamento);

        assertThat(salvo.getNome()).isEqualTo("Ciências Exatas");
        verify(departamentoRepository, times(1)).save(departamento);
    }

    @Test
    void deveAtribuirProfessoresAoDepartamento() {
        when(departamentoRepository.findById(1L)).thenReturn(Optional.of(departamento));
        when(professorRepository.findAllById(List.of(1L))).thenReturn(List.of(professor));
        when(departamentoRepository.save(any())).thenReturn(departamento);

        Departamento atualizado = departamentoService.atribuirProfessores(1L, List.of(1L));

        assertThat(atualizado.getProfessores()).contains(professor);
    }

    @Test
    void deveLancarExcecaoQuandoDepartamentoNaoEncontrado() {
        when(departamentoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> departamentoService.atribuirProfessores(99L, List.of(1L)))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Departamento não encontrado");
    }

    @Test
    void deveLancarExcecaoQuandoProfessorNaoEncontradoNaAtribuicao() {
        when(departamentoRepository.findById(1L)).thenReturn(Optional.of(departamento));
        when(professorRepository.findAllById(List.of(99L))).thenReturn(List.of());

        assertThatThrownBy(() -> departamentoService.atribuirProfessores(1L, List.of(99L)))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Um ou mais professores não encontrados");
    }

    @Test
    void deveDeletarDepartamento() {
        when(departamentoRepository.existsById(1L)).thenReturn(true);

        departamentoService.deletar(1L);

        verify(departamentoRepository, times(1)).deleteById(1L);
    }
}