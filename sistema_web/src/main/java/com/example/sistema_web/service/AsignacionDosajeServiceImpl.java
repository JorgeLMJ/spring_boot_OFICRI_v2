// src/main/java/com/example/sistema_web/service/AsignacionDosajeServiceImpl.java
package com.example.sistema_web.service;

import com.example.sistema_web.dto.AsignacionDosajeDTO;
import com.example.sistema_web.model.AsignacionDosaje;
import com.example.sistema_web.model.Documento;
import com.example.sistema_web.model.Empleado;
import com.example.sistema_web.repository.AsignacionDosajeRepository;
import com.example.sistema_web.repository.DocumentoRepository;
import com.example.sistema_web.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AsignacionDosajeServiceImpl implements AsignacionDosajeService {
    private final AsignacionDosajeRepository repository;
    private final DocumentoRepository documentoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final NotificationService notificationService;

    @Override
    public AsignacionDosajeDTO crear(AsignacionDosajeDTO dto) {
        Documento doc = documentoRepository.findById(dto.getDocumentoId())
                .orElseThrow(() -> new RuntimeException("Documento no encontrado con ID: " + dto.getDocumentoId()));

        Empleado destinatario = empleadoRepository.findById(dto.getEmpleadoId())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + dto.getEmpleadoId()));

        // ✅ Emisor: el usuario que completa la tarea (enviado desde Angular)
        Empleado emisor = empleadoRepository.findById(dto.getEmisorId())
                .orElseThrow(() -> new RuntimeException("Emisor no encontrado con ID: " + dto.getEmisorId()));

        // ✅ ESTADO POR DEFECTO: "EN_PROCESO"
        String estado = "EN_PROCESO";
        if ("COMPLETADO".equalsIgnoreCase(dto.getEstado())) {
            estado = "COMPLETADO";
        }

        AsignacionDosaje asignacion = AsignacionDosaje.builder()
                .area(dto.getArea())
                .cualitativo(dto.getCualitativo())
                .estado(estado)
                .documento(doc)
                .empleado(destinatario)
                .build();

        AsignacionDosaje saved = repository.save(asignacion);

        // ✅ NOTIFICACIÓN SOLO SI EL ESTADO ES "EN_PROCESO"
        if ("EN_PROCESO".equals(estado)) {
            Empleado quimico = empleadoRepository.findByCargo("Quimico Farmaceutico");
            if (quimico != null) {
                String mensaje = emisor.getNombre() + " " + emisor.getApellido() +
                        " ha asignado la tarea de dosaje ID " + saved.getId() + ".";
                notificationService.crearNotificacion(mensaje, "Dosaje", saved.getId(), quimico, emisor);
            }
        }

        return mapToDTO(saved);
    }

    @Override
    public AsignacionDosajeDTO obtenerPorId(Long id) {
        return repository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada con ID: " + id));
    }

    @Override
    public List<AsignacionDosajeDTO> listar() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AsignacionDosajeDTO actualizar(Long id, AsignacionDosajeDTO dto) {
        AsignacionDosaje asignacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada con ID: " + id));

        asignacion.setArea(dto.getArea());
        asignacion.setCualitativo(dto.getCualitativo());

        // ✅ ESTADO POR DEFECTO: "EN_PROCESO"
        String estado = "EN_PROCESO";
        if ("COMPLETADO".equalsIgnoreCase(dto.getEstado())) {
            estado = "COMPLETADO";
        }
        asignacion.setEstado(estado);

        if (dto.getDocumentoId() != null) {
            Documento doc = documentoRepository.findById(dto.getDocumentoId())
                    .orElseThrow(() -> new RuntimeException("Documento no encontrado con ID: " + dto.getDocumentoId()));
            asignacion.setDocumento(doc);
        }

        if (dto.getEmpleadoId() != null) {
            Empleado destinatario = empleadoRepository.findById(dto.getEmpleadoId())
                    .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + dto.getEmpleadoId()));
            asignacion.setEmpleado(destinatario);
        }

        AsignacionDosaje updated = repository.save(asignacion);

        // ✅ NOTIFICACIÓN SOLO SI EL ESTADO ES "EN_PROCESO"
        if ("EN_PROCESO".equals(estado)) {
            Empleado emisor = null;
            if (dto.getEmisorId() != null) {
                emisor = empleadoRepository.findById(dto.getEmisorId()).orElse(null);
            }
            if (emisor == null) {
                emisor = asignacion.getEmpleado();
            }

            Empleado quimico = empleadoRepository.findByCargo("Quimico Farmaceutico");
            if (quimico != null && emisor != null) {
                String mensaje = emisor.getNombre() + " " + emisor.getApellido() +
                        " ha asignado la tarea de dosaje ID " + updated.getId() + ".";
                notificationService.crearNotificacion(mensaje, "Dosaje", updated.getId(), quimico, emisor);
            }
        }

        return mapToDTO(updated);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private AsignacionDosajeDTO mapToDTO(AsignacionDosaje asignacion) {
        AsignacionDosajeDTO dto = new AsignacionDosajeDTO();
        dto.setId(asignacion.getId());
        dto.setArea(asignacion.getArea());
        dto.setCualitativo(asignacion.getCualitativo());
        dto.setEstado(asignacion.getEstado());
        if (asignacion.getDocumento() != null) {
            dto.setDocumentoId(asignacion.getDocumento().getId());
        }
        if (asignacion.getEmpleado() != null) {
            dto.setEmpleadoId(asignacion.getEmpleado().getId());
        }
        return dto;
    }
}