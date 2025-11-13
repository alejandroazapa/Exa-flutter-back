package com.example.reyna.controller;

import com.example.reyna.domain.Historia_Clinica;
import com.example.reyna.exception.ResourceNotFoundException;
import com.example.reyna.service.Historia_ClinicaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000/")
@RequestMapping("api/historia_clinica")
public class Historia_ClinicaController {

    @Autowired
    private Historia_ClinicaService historia_clinicaService;

    @GetMapping
    public ResponseEntity<List<Historia_Clinica>> readAll() {
        List<Historia_Clinica> historia_clinicas = historia_clinicaService.readAll();
        if (historia_clinicas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(historia_clinicas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Historia_Clinica> create(@Valid @RequestBody Historia_Clinica historia_clinica) {
        Historia_Clinica historia_clinicaCreated = historia_clinicaService.create(historia_clinica);
        return new ResponseEntity<>(historia_clinicaCreated, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Historia_Clinica> getById(@PathVariable("id") Long id) {
        Historia_Clinica historia_clinica = historia_clinicaService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada con id: " + id));
        return new ResponseEntity<>(historia_clinica, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        historia_clinicaService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada con id: " + id));
        historia_clinicaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Historia_Clinica> update(@PathVariable("id") Long id, @Valid @RequestBody Historia_Clinica historia_clinica) {
        historia_clinicaService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada con id: " + id));
        historia_clinica.setHIST_Id(id);
        return new ResponseEntity<>(historia_clinicaService.update(historia_clinica), HttpStatus.OK);
    }
}