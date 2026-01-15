package com.example.sistema_web.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "documentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Documento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreDocumento;
    private Integer nro_registro;
    private LocalDate fechaIngreso;
    private String nroOficio;
    private String nombreOficio;
    private String procedencia;
    private String nombres;
    private String apellidos;
    private String delitoInfraccion;
    private Integer edad;
    private String dni;
    private String situacion;
    private String asunto;
    private LocalDate fechaIncidente;
    private LocalTime horaIncidente;
    private LocalDate fechaActa;
    private LocalTime horaTomaMuestra;
    private String tipoMuestra;
    private String personaQueConduce;
    private String cualitativo;

    @Lob
    @Column(name = "anexos", columnDefinition = "TEXT")
    private String anexos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;
}