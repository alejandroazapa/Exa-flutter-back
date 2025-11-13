package com.example.reyna.service.impl;

import com.example.reyna.dao.Historia_ClinicaDao;
import com.example.reyna.domain.Historia_Clinica;
import com.example.reyna.service.Historia_ClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Historia_ClinicaServiceImpl implements Historia_ClinicaService {

    @Autowired
    private Historia_ClinicaDao historia_clinicaDao;

    @Override
    public Historia_Clinica create(Historia_Clinica historia_clinica) {
        return historia_clinicaDao.create(historia_clinica);
    }

    @Override
    public Historia_Clinica update(Historia_Clinica historia_clinica) {
        return historia_clinicaDao.update(historia_clinica);
    }

    @Override
    public void delete(Long id) {
        historia_clinicaDao.delete(id);
    }

    @Override
    public Optional<Historia_Clinica> read(Long id) {
        return historia_clinicaDao.read(id);
    }

    @Override
    public List<Historia_Clinica> readAll() {
        return historia_clinicaDao.readAll();
    }
}