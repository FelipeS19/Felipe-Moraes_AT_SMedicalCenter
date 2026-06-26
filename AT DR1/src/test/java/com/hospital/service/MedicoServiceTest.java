package com.hospital.service;

import com.hospital.model.Medico;
import com.hospital.repository.MedicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("null")
public class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void deveCadastrarMedicoComSucesso() {
        Medico medico = new Medico("Dr. House", "12345", "Diagnóstico");
        Medico medicoSalvo = new Medico(1L, "Dr. House", "12345", "Diagnóstico", null);

        when(medicoRepository.save(any(Medico.class))).thenReturn(medicoSalvo);

        Medico resultado = medicoService.cadastrar(medico);

        assertNotNull(resultado.getId());
        assertEquals("Dr. House", resultado.getNome());
        verify(medicoRepository, times(1)).save(medico);
    }
}
