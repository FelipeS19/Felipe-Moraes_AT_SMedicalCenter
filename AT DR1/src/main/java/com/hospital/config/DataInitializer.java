package com.hospital.config;

import com.hospital.model.Medico;
import com.hospital.model.Paciente;
import com.hospital.repository.MedicoRepository;
import com.hospital.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        return args -> {
            if (medicoRepository.count() == 0) {
                Medico cardiologista = new Medico("Dr. Julio Horta", "12345-SP", "Cardiologia");
                Medico ortopedista = new Medico("Dr. Nathan Prestes", "54321-SP", "Ortopedia");

                medicoRepository.save(cardiologista);
                medicoRepository.save(ortopedista);
            }

            if (pacienteRepository.count() == 0) {
                Paciente joao = new Paciente("João Silva", "111.222.333-44", LocalDate.of(1980, 5, 20), "(11) 98888-7777");
                Paciente maria = new Paciente("Maria Oliveira", "444.333.222-11", LocalDate.of(1992, 10, 15), "(11) 97777-6666");

                pacienteRepository.save(joao);
                pacienteRepository.save(maria);
            }
        };
    }
}

