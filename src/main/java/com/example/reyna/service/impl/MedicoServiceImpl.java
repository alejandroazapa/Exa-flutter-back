package com.example.reyna.service.impl;

import com.example.reyna.dao.MedicoDao;
import com.example.reyna.domain.Medico;
import com.example.reyna.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoDao medicoDao;

    @Override
    public Medico create(Medico medico) {
        return medicoDao.create(medico);
    }

    @Override
    public Medico update(Medico medico) {
        return medicoDao.update(medico);
    }

    @Override
    public void delete(Long id) {
        medicoDao.delete(id);
    }

    @Override
    public Optional<Medico> read(Long id) {
        return medicoDao.read(id);
    }

    @Override
    public List<Medico> readAll() {
        return medicoDao.readAll();
    }
}