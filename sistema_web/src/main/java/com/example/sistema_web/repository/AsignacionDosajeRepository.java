// src/main/java/com/example/sistema_web/repository/AsignacionDosajeRepository.java
package com.example.sistema_web.repository;

import com.example.sistema_web.model.AsignacionDosaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface AsignacionDosajeRepository extends JpaRepository<AsignacionDosaje, Long> {
    List<AsignacionDosaje> findByDocumentoId(Long documentoId);

    // ✅ AÑADIDO: Contar asignaciones por estado
    long countByEstado(String estado);

    // ✅ AÑADIDO: Contar asignaciones por empleadoId
    long countByEmpleadoId(Long empleadoId);

    long countByCualitativoContaining(String valor);
}