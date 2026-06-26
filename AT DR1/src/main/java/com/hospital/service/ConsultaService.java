package com.hospital.service;

import com.hospital.dto.ConsultaRequestDTO;
import com.hospital.model.Consulta;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;
import com.hospital.repository.ConsultaRepository;
import com.hospital.repository.MedicoRepository;
import com.hospital.repository.PacienteRepository;
import org.springframework.stereotype.Service;

@Service
@SuppressWarnings("null")
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaService(ConsultaRepository consultaRepository, 
                           PacienteRepository pacienteRepository, 
                           MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    public Consulta cadastrar(ConsultaRequestDTO dto) {
        Paciente paciente = pacienteRepository.findById(dto.getPacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado."));
        
        Medico medico = medicoRepository.findById(dto.getMedicoId())
                .orElseThrow(() -> new RuntimeException("Médico não encontrado."));

        Consulta consulta = new Consulta(dto.getDataConsulta(), dto.getObservacoes(), paciente, medico);

        return consultaRepository.save(consulta);
    }
}
