package com.example.reyna.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "Medico")
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long MED_Cmp;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "MED_nombre")
    private String MED_nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Column(name = "MED_Apellidos")
    private String MED_Apellidos;

    @Column(name = "ya")
    private String ya;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "medico")
    @JsonIgnore
    private Set<Historia_Clinica> historia_clinicas = new HashSet<>();
}