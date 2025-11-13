package com.example.reyna.controller;

import com.example.reyna.domain.Medico;
import com.example.reyna.exception.ResourceNotFoundException;
import com.example.reyna.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000/")
@RequestMapping("api/medico")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> readAll() {
        List<Medico> medicos = medicoService.readAll();
        if (medicos.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(medicos, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Medico> create(@Valid @RequestBody Medico medico) {
        Medico medicoCreated = medicoService.create(medico);
        return new ResponseEntity<>(medicoCreated, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> getById(@PathVariable("id") Long id) {
        Medico medico = medicoService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        return new ResponseEntity<>(medico, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        medicoService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        medicoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medico> update(@PathVariable("id") Long id, @Valid @RequestBody Medico medico) {
        medicoService.read(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con id: " + id));
        medico.setMED_Cmp(id);
        return new ResponseEntity<>(medicoService.update(medico), HttpStatus.OK);
    }
}