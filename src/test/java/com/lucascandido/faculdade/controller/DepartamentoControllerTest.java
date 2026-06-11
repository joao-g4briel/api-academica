package com.lucascandido.faculdade.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lucascandido.faculdade.entity.Departamento;
import com.lucascandido.faculdade.service.DepartamentoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DepartamentoController.class)
class DepartamentoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private DepartamentoService departamentoService;

    private Departamento departamento;

    @BeforeEach
    void setUp() {
        departamento = new Departamento();
        departamento.setId(1L);
        departamento.setNome("Ciências Exatas");
        departamento.setProfessores(new ArrayList<>());
    }

    @Test
    void deveListarDepartamentos() throws Exception {
        when(departamentoService.listar())
                .thenReturn(List.of(departamento));

        mockMvc.perform(get("/departamentos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome")
                        .value("Ciências Exatas"));
    }

    @Test
    void deveSalvarDepartamento() throws Exception {
        when(departamentoService.salvar(any()))
                .thenReturn(departamento);

        mockMvc.perform(post("/departamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(departamento)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome")
                        .value("Ciências Exatas"));
    }

    @Test
    void deveAtribuirProfessores() throws Exception {
        when(departamentoService.atribuirProfessores(eq(1L), any()))
                .thenReturn(departamento);

        mockMvc.perform(put("/departamentos/1/professores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[1,2]"))
                .andExpect(status().isOk());
    }

    @Test
    void deveDeletarDepartamento() throws Exception {
        doNothing().when(departamentoService)
                .deletar(1L);

        mockMvc.perform(delete("/departamentos/1"))
                .andExpect(status().isNoContent());
    }
}