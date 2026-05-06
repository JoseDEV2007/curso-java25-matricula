package com.mitocode.controller;

import com.mitocode.model.Estudiante;
import com.mitocode.service.IEstudianteService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Arrays;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(controllers = EstudianteController.class)
public class EstudianteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IEstudianteService estudianteService;

    @Autowired
    private ObjectMapper objectMapper;

    Estudiante EST_1 = new Estudiante(1, "José", "Pérez", "12345678", 20);
    Estudiante EST_2 = new Estudiante(2, "María", "López", "87654321", 22);

    @Test
    public void listarTest() throws Exception {
        Mockito.when(estudianteService.listar()).thenReturn(Arrays.asList(EST_1, EST_2));

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/estudiantes")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void crearTest() throws Exception {
        Mockito.when(estudianteService.crear(Mockito.any(Estudiante.class))).thenReturn(EST_1);

        mockMvc.perform(MockMvcRequestBuilders
                        .post("/estudiantes")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(EST_1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombres").value("José"));
    }

    @Test
    public void listarOrdenadosTest() throws Exception {
        Mockito.when(estudianteService.listar()).thenReturn(Arrays.asList(EST_1, EST_2));

        mockMvc.perform(MockMvcRequestBuilders
                        .get("/estudiantes/ordenados")
                        .contentType("application/json"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombres").value("María")); // porque tiene mayor edad
    }
}
