package com.hospital.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.model.Paciente;
import com.hospital.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@SuppressWarnings("null")
public class PacienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarPaciente() throws Exception {
        Paciente paciente = new Paciente("Carlos Andrade", "555.666.777-88", LocalDate.of(1985, 3, 10), "(11) 91234-5678");

        mockMvc.perform(post("/api/pacientes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(paciente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.nome", is("Carlos Andrade")))
                .andExpect(jsonPath("$.cpf", is("555.666.777-88")));

        assertEquals(1, pacienteRepository.count());
    }

    @Test
    void deveBuscarPacienteCadastrado() throws Exception {
        Paciente paciente = new Paciente("Carlos Andrade", "555.666.777-88", LocalDate.of(1985, 3, 10), "(11) 91234-5678");
        Paciente salvo = pacienteRepository.save(paciente);

        mockMvc.perform(get("/api/pacientes/{id}", salvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome", is("Carlos Andrade")));
    }

    @Test
    void deveListarTodosOsPacientes() throws Exception {
        Paciente p1 = new Paciente("P1", "111", LocalDate.now(), null);
        Paciente p2 = new Paciente("P2", "222", LocalDate.now(), null);
        pacienteRepository.save(p1);
        pacienteRepository.save(p2);

        mockMvc.perform(get("/api/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].nome", is("P1")))
                .andExpect(jsonPath("$[1].nome", is("P2")));
    }

    @Test
    void deveExcluirPaciente() throws Exception {
        Paciente paciente = new Paciente("P1", "111", LocalDate.now(), null);
        Paciente salvo = pacienteRepository.save(paciente);

        mockMvc.perform(delete("/api/pacientes/{id}", salvo.getId()))
                .andExpect(status().isNoContent());

        assertTrue(pacienteRepository.findById(salvo.getId()).isEmpty());
    }
}
