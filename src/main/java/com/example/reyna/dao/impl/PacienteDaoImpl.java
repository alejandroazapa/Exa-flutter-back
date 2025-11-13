package com.example.reyna.dao.impl;

import com.example.reyna.dao.PacienteDao;
import com.example.reyna.domain.Paciente;
import com.example.reyna.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PacienteDaoImpl implements PacienteDao {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Paciente create(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public Paciente update(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public void delete(Long id) {
        pacienteRepository.deleteById(id);
    }

    @Override
    public Optional<Paciente> read(Long id) {
        return pacienteRepository.findById(id);
    }

    @Override
    public List<Paciente> readAll() {
        return pacienteRepository.findAll();
    }
}