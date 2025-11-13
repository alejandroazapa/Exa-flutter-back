package com.example.reyna.service;

import com.example.reyna.domain.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteService {

    Paciente create(Paciente paciente);

    Paciente update(Paciente paciente);

    void delete(Long id);

    Optional<Paciente> read(Long id);

    List<Paciente> readAll();
}