package com.example.reyna.repository;

import com.example.reyna.domain.Historia_Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Historia_ClinicaRepository extends JpaRepository<Historia_Clinica, Long> {
}