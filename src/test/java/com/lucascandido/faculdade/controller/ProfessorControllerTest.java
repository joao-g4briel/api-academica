package com.lucascandido.faculdade.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lucascandido.faculdade.entity.Professor;
import com.lucascandido.faculdade.service.ProfessorService;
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

@WebMvcTest(ProfessorController.class)
class ProfessorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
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
    void deveListarProfessores() throws Exception {
        when(professorService.listar()).thenReturn(List.of(professor));

        mockMvc.perform(get("/professores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("João Silva"))
                .andExpect(jsonPath("$[0].email").value("joao@faculdade.com"));
    }

    @Test
    void deveSalvarProfessor() throws Exception {
        when(professorService.salvar(any())).thenReturn(professor);

        mockMvc.perform(post("/professores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(professor)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("João Silva"));
    }

    @Test
    void deveAtualizarProfessor() throws Exception {
        when(professorService.atualizar(eq(1L), any())).thenReturn(professor);

        mockMvc.perform(put("/professores/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(professor)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("joao@faculdade.com"));
    }

    @Test
    void deveAtualizarEmail() throws Exception {
        when(professorService.atualizarEmail(eq(1L), any())).thenReturn(professor);

        mockMvc.perform(patch("/professores/1/email")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("\"novo@faculdade.com\""))
                .andExpect(status().isOk());
    }

    @Test
    void deveDeletarProfessor() throws Exception {
        doNothing().when(professorService).deletar(1L);

        mockMvc.perform(delete("/professores/1"))
                .andExpect(status().isNoContent());
    }
}