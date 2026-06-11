package com.lucascandido.faculdade.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lucascandido.faculdade.entity.Curso;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.service.CursoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CursoController.class)
class CursoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CursoService cursoService;

    private Curso curso;

    @BeforeEach
    void setUp() {
        Professor professor = new Professor();
        professor.setId(1L);
        professor.setNome("João Silva");

        curso = new Curso();
        curso.setNome("Engenharia de Software");
        curso.setCargaHoraria(80);
        curso.setProfessores(List.of(professor));
    }

    @Test
    void deveListarCursos() throws Exception {
        when(cursoService.listar()).thenReturn(List.of(curso));

        mockMvc.perform(get("/cursos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Engenharia de Software"))
                .andExpect(jsonPath("$[0].cargaHoraria").value(80));
    }

    @Test
    void deveSalvarCurso() throws Exception {
        when(cursoService.salvar(any())).thenReturn(curso);

        mockMvc.perform(post("/cursos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(curso)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Engenharia de Software"));
    }

    @Test
    void deveAtualizarCurso() throws Exception {
        when(cursoService.atualizar(eq(1L), any())).thenReturn(curso);

        mockMvc.perform(put("/cursos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(curso)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cargaHoraria").value(80));
    }

    @Test
    void deveAtualizarCargaHoraria() throws Exception {
        when(cursoService.atualizarCargaHoraria(eq(1L), any())).thenReturn(curso);

        mockMvc.perform(patch("/cursos/1/carga-horaria")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("120"))
                .andExpect(status().isOk());
    }

    @Test
    void deveDeletarCurso() throws Exception {
        doNothing().when(cursoService).deletar(1L);

        mockMvc.perform(delete("/cursos/1"))
                .andExpect(status().isNoContent());
    }
}