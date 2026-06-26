package com.hospital.service;

import com.hospital.model.Paciente;
import com.hospital.repository.PacienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("null")
public class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarPacienteComSucesso() {
        Paciente paciente = new Paciente("João", "123", LocalDate.of(1990, 1, 1), "123");
        Paciente pacienteSalvo = new Paciente(1L, "João", "123", LocalDate.of(1990, 1, 1), "123", null, null);

        when(pacienteRepository.save(any(Paciente.class))).thenReturn(pacienteSalvo);

        Paciente resultado = pacienteService.cadastrar(paciente);

        assertNotNull(resultado.getId());
        assertEquals("João", resultado.getNome());
        verify(pacienteRepository, times(1)).save(paciente);
    }

    @Test
    void deveBuscarPacientePorIdComSucesso() {
        Paciente paciente = new Paciente(1L, "João", "123", LocalDate.of(1990, 1, 1), "123", null, null);

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        Paciente resultado = pacienteService.buscarPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("João", resultado.getNome());
        verify(pacienteRepository, times(1)).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoBuscarPacienteNaoExistente() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> pacienteService.buscarPorId(99L));
        assertEquals("Paciente não encontrado com o ID: 99", exception.getMessage());
        verify(pacienteRepository, times(1)).findById(99L);
    }

    @Test
    void deveExcluirPacienteComSucesso() {
        Paciente paciente = new Paciente(1L, "João", "123", LocalDate.of(1990, 1, 1), "123", null, null);

        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));
        doNothing().when(pacienteRepository).delete(paciente);

        pacienteService.remover(1L);

        verify(pacienteRepository, times(1)).findById(1L);
        verify(pacienteRepository, times(1)).delete(paciente);
    }
}
