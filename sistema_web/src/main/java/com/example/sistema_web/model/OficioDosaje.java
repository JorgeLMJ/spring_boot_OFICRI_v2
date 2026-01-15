// src/main/java/com/example/sistema_web/model/OficioDosaje.java
package com.example.sistema_web.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "oficio_dosaje")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OficioDosaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreOficio;

    @Column(nullable = false)
    private String dirigido;

    @Column(nullable = false)
    private String referencia;

    @Column(nullable = false)
    private String nroInforme;

    @Column(nullable = false)
    private String tipoMuestra;

    @Column(nullable = false)
    private String nombreCompleto;

    @Column(nullable = false)
    private String auxiliar;

    // Relación con Documento
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false)
    private Documento documento;
}