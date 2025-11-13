package com.example.reyna.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "Paciente")
public class Paciente {

    @Id
    private Long PC_DNI;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "PAC_Nombre")
    private String PAC_Nombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    @Column(name = "PAC_Apellido_Paterno")
    private String PAC_Apellido_Paterno;

    @Column(name = "PAC_Apellido_Materno")
    private String PAC_Apellido_Materno;

    @Column(name = "PAC_Direccion")
    private String PAC_Direccion;

    @Pattern(regexp = "^[0-9]{9}$", message = "El teléfono debe tener 9 dígitos")
    @Column(name = "PAC_telefono")
    private String PAC_telefono;

    @NotBlank(message = "El DNI es obligatorio")
    @Pattern(regexp = "^[0-9]{8}$", message = "El DNI debe tener 8 dígitos")
    @Column(name = "PAC_DNI")
    private String PAC_DNI;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "paciente")
    @JsonIgnore
    private Historia_Clinica historiaClinica;
}