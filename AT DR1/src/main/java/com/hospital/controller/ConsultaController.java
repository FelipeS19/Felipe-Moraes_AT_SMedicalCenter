package com.hospital.controller;

import com.hospital.dto.ConsultaRequestDTO;
import com.hospital.model.Consulta;
import com.hospital.service.ConsultaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public ResponseEntity<Consulta> cadastrar(@RequestBody ConsultaRequestDTO dto) {
        Consulta consulta = consultaService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(consulta);
    }
}
