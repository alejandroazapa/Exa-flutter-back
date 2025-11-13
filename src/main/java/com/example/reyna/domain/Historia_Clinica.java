package com.example.reyna.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Table(name = "Historia_Clinica")
public class Historia_Clinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long HIST_Id;
    
    @NotBlank(message = "La fecha de atención es obligatoria")
    @Column(name = "HIST_Fecha_Atencion")
    private String HIST_Fecha_Atencion;

    @NotBlank(message = "El diagnóstico es obligatorio")
    @Column(name = "HIST_Diagnostico")
    private String HIST_Diagnostico;

    @Column(name = "HIST_Analisis")
    private String HIST_Analisis;

    @Column(name = "HIST_Tratamiento")
    private String HIST_Tratamiento;

    @NotNull(message = "El paciente es obligatorio")
    @OneToOne
    @JoinColumn(name = "PAC_DNI", unique = true)
    private Paciente paciente;

    @NotNull(message = "El médico es obligatorio")
    @ManyToOne
    @JoinColumn(name = "MED_Cmp")
    private Medico medico;
}