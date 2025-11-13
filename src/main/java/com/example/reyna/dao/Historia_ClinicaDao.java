package com.example.reyna.dao;
import com.example.reyna.domain.Historia_Clinica;

import java.util.List;
import java.util.Optional;

public interface Historia_ClinicaDao{
    Historia_Clinica create(Historia_Clinica historia_clinica);
    Historia_Clinica update(Historia_Clinica historia_clinica);
    void delete(Long id);
    Optional<Historia_Clinica> read(Long id);
    List<Historia_Clinica> readAll();
}