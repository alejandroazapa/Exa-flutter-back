package com.example.reyna.service.impl;

import com.example.reyna.dao.PacienteDao;
import com.example.reyna.domain.Paciente;
import com.example.reyna.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteDao pacienteDao;

    @Override
    public Paciente create(Paciente paciente) {
        return pacienteDao.create(paciente);
    }

    @Override
    public Paciente update(Paciente paciente) {
        return pacienteDao.update(paciente);
    }

    @Override
    public void delete(Long id) {
        pacienteDao.delete(id);
    }

    @Override
    public Optional<Paciente> read(Long id) {
        return pacienteDao.read(id);
    }

    @Override
    public List<Paciente> readAll() {
        return pacienteDao.readAll();
    }
}