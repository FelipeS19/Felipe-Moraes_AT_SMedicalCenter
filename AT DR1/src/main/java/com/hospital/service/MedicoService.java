package com.hospital.service;

import com.hospital.model.Medico;
import com.hospital.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@SuppressWarnings("null")
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public Medico cadastrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public List<Medico> listarPorMaisConsultas() {
        return medicoRepository.findMedicosOrderByQuantidadeConsultasDesc();
    }
}
