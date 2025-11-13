package com.example.reyna.service;

import com.example.reyna.domain.Historia_Clinica;

import java.util.List;
import java.util.Optional;

public interface Historia_ClinicaService {

    Historia_Clinica create(Historia_Clinica historia_clinica);

    Historia_Clinica update(Historia_Clinica historia_clinica);

    void delete(Long id);

    Optional<Historia_Clinica> read(Long id);

    List<Historia_Clinica> readAll();
}