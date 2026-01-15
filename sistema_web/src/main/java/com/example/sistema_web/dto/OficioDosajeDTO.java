// src/main/java/com/example/sistema_web/dto/OficioDosajeDTO.java
package com.example.sistema_web.dto;

import lombok.Data;

@Data
public class OficioDosajeDTO {
    private Long id;
    private String nombreOficio;
    private String dirigido;
    private String referencia;
    private String nroInforme;
    private String tipoMuestra;
    private String nombreCompleto;
    private String auxiliar;
    private Long documentoId;
}