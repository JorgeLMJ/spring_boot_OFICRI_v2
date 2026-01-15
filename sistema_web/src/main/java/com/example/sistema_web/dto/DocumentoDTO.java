package com.example.sistema_web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class DocumentoDTO {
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
    private AnexosDTO anexos;
}