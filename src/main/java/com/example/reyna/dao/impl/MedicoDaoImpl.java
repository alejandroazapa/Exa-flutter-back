package com.example.reyna.dao.impl;

import com.example.reyna.dao.MedicoDao;
import com.example.reyna.domain.Medico;
import com.example.reyna.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MedicoDaoImpl implements MedicoDao {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public Medico create(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public Medico update(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public void delete(Long id) {
        medicoRepository.deleteById(id);
    }

    @Override
    public Optional<Medico> read(Long id) {
        return medicoRepository.findById(id);
    }

    @Override
    public List<Medico> readAll() {
        return medicoRepository.findAll();
    }
}