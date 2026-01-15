// src/main/java/com/example/sistema_web/service/DocumentoServiceImpl.java
package com.example.sistema_web.service;

import com.example.sistema_web.dto.AnexosDTO;
import com.example.sistema_web.dto.DocumentoDTO;
import com.example.sistema_web.model.Documento;
import com.example.sistema_web.repository.DocumentoRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentoServiceImpl implements DocumentoService {
    private final DocumentoRepository repository;
    private final ObjectMapper objectMapper;

    @Override
    public DocumentoDTO crear(DocumentoDTO dto) {
        Documento doc = mapToEntity(dto);
        Documento saved = repository.save(doc);
        // ❌ NUNCA generar notificación aquí
        return mapToDTO(saved);
    }

    @Override
    public DocumentoDTO obtenerPorId(Long id) {
        return repository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Documento no encontrado con ID: " + id
                ));
    }

    @Override
    public List<DocumentoDTO> listar() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DocumentoDTO actualizar(Long id, DocumentoDTO dto) {
        Documento doc = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND,
                        "Documento no encontrado con ID: " + id
                ));

        doc.setNombreDocumento(dto.getNombreDocumento());
        doc.setNro_registro(dto.getNro_registro());
        doc.setFechaIngreso(dto.getFechaIngreso());
        doc.setNroOficio(dto.getNroOficio());
        doc.setNombreOficio(dto.getNombreOficio());
        doc.setProcedencia(dto.getProcedencia());
        doc.setNombres(dto.getNombres());
        doc.setApellidos(dto.getApellidos());
        doc.setDelitoInfraccion(dto.getDelitoInfraccion());
        doc.setEdad(dto.getEdad());
        doc.setDni(dto.getDni());
        doc.setSituacion(dto.getSituacion());
        doc.setAsunto(dto.getAsunto());
        doc.setFechaIncidente(dto.getFechaIncidente());
        doc.setHoraIncidente(dto.getHoraIncidente());
        doc.setFechaActa(dto.getFechaActa());
        doc.setHoraTomaMuestra(dto.getHoraTomaMuestra());
        doc.setTipoMuestra(dto.getTipoMuestra());
        doc.setPersonaQueConduce(dto.getPersonaQueConduce());
        doc.setCualitativo(dto.getCualitativo());
        doc.setAnexos(convertAnexosToJson(dto.getAnexos()));

        return mapToDTO(repository.save(doc));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND,
                    "Documento no encontrado con ID: " + id
            );
        }
        repository.deleteById(id);
    }

    private DocumentoDTO mapToDTO(Documento doc) {
        DocumentoDTO dto = new DocumentoDTO();
        dto.setId(doc.getId());
        dto.setNombreDocumento(doc.getNombreDocumento());
        dto.setNro_registro(doc.getNro_registro());
        dto.setFechaIngreso(doc.getFechaIngreso());
        dto.setNroOficio(doc.getNroOficio());
        dto.setNombreOficio(doc.getNombreOficio());
        dto.setProcedencia(doc.getProcedencia());
        dto.setNombres(doc.getNombres());
        dto.setApellidos(doc.getApellidos());
        dto.setDelitoInfraccion(doc.getDelitoInfraccion());
        dto.setEdad(doc.getEdad());
        dto.setDni(doc.getDni());
        dto.setSituacion(doc.getSituacion());
        dto.setAsunto(doc.getAsunto());
        dto.setFechaIncidente(doc.getFechaIncidente());
        dto.setHoraIncidente(doc.getHoraIncidente());
        dto.setFechaActa(doc.getFechaActa());
        dto.setHoraTomaMuestra(doc.getHoraTomaMuestra());
        dto.setTipoMuestra(doc.getTipoMuestra());
        dto.setPersonaQueConduce(doc.getPersonaQueConduce());
        dto.setCualitativo(doc.getCualitativo());
        dto.setAnexos(convertJsonToAnexos(doc.getAnexos()));
        return dto;
    }

    private Documento mapToEntity(DocumentoDTO dto) {
        return Documento.builder()
                .id(dto.getId())
                .nombreDocumento(dto.getNombreDocumento())
                .nro_registro(dto.getNro_registro())
                .fechaIngreso(dto.getFechaIngreso())
                .nroOficio(dto.getNroOficio())
                .nombreOficio(dto.getNombreOficio())
                .procedencia(dto.getProcedencia())
                .nombres(dto.getNombres())
                .apellidos(dto.getApellidos())
                .delitoInfraccion(dto.getDelitoInfraccion())
                .edad(dto.getEdad())
                .dni(dto.getDni())
                .situacion(dto.getSituacion())
                .asunto(dto.getAsunto())
                .fechaIncidente(dto.getFechaIncidente())
                .horaIncidente(dto.getHoraIncidente())
                .fechaActa(dto.getFechaActa())
                .horaTomaMuestra(dto.getHoraTomaMuestra())
                .tipoMuestra(dto.getTipoMuestra())
                .personaQueConduce(dto.getPersonaQueConduce())
                .cualitativo(dto.getCualitativo())
                .anexos(convertAnexosToJson(dto.getAnexos()))
                .build();
    }

    private String convertAnexosToJson(AnexosDTO anexosDTO) {
        if (anexosDTO == null) return null;
        try {
            return objectMapper.writeValueAsString(anexosDTO);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al convertir anexos a JSON", e);
        }
    }

    private AnexosDTO convertJsonToAnexos(String json) {
        if (json == null || json.isEmpty()) return null;
        try {
            return objectMapper.readValue(json, AnexosDTO.class);
        } catch (IOException e) {
            throw new RuntimeException("Error al convertir JSON a anexos", e);
        }
    }
}