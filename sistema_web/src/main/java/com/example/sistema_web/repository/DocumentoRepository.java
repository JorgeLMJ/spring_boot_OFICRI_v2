// src/main/java/com/example/sistema_web/repository/DocumentoRepository.java
package com.example.sistema_web.repository;

import com.example.sistema_web.model.Documento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    // ✅ AÑADIDO: Contar documentos por fecha de ingreso
    long countByFechaIngreso(LocalDate fechaIngreso);
}