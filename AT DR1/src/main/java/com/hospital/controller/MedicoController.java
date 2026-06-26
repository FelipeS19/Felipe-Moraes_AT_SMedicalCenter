package com.hospital.controller;

import com.hospital.model.Medico;
import com.hospital.service.MedicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<Medico> cadastrar(@RequestBody Medico medico) {
        Medico novoMedico = medicoService.cadastrar(medico);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoMedico);
    }

    @GetMapping
    public ResponseEntity<List<Medico>> listar() {
        List<Medico> medicos = medicoService.listar();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/top")
    public ResponseEntity<List<Medico>> listarPorMaisConsultas() {
        List<Medico> medicos = medicoService.listarPorMaisConsultas();
        return ResponseEntity.ok(medicos);
    }
}
