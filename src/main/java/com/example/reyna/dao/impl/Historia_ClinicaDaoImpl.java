package com.example.reyna.dao.impl;

import com.example.reyna.dao.Historia_ClinicaDao;
import com.example.reyna.domain.Historia_Clinica;
import com.example.reyna.repository.Historia_ClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Historia_ClinicaDaoImpl implements Historia_ClinicaDao {

    @Autowired
    private Historia_ClinicaRepository historia_clinicaRepository;

    @Override
    public Historia_Clinica create(Historia_Clinica historia_clinica) {
        return historia_clinicaRepository.save(historia_clinica);
    }

    @Override
    public Historia_Clinica update(Historia_Clinica historia_clinica) {
        return historia_clinicaRepository.save(historia_clinica);
    }

    @Override
    public void delete(Long id) {
        historia_clinicaRepository.deleteById(id);
    }

    @Override
    public Optional<Historia_Clinica> read(Long id) {
        return historia_clinicaRepository.findById(id);
    }

    @Override
    public List<Historia_Clinica> readAll() {
        return historia_clinicaRepository.findAll();
    }
}