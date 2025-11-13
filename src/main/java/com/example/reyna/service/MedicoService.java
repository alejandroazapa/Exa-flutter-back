package com.example.reyna.service;

import com.example.reyna.domain.Medico;

import java.util.List;
import java.util.Optional;

public interface MedicoService {

    Medico create(Medico medico);

    Medico update(Medico medico);

    void delete(Long id);

    Optional<Medico> read(Long id);

    List<Medico> readAll();
}