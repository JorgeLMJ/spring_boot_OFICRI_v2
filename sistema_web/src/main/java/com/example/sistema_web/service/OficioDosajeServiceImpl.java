// src/main/java/com/example/sistema_web/service/OficioDosajeServiceImpl.java
package com.example.sistema_web.service;

import com.example.sistema_web.dto.OficioDosajeDTO;
import com.example.sistema_web.model.Documento;
import com.example.sistema_web.model.OficioDosaje;
import com.example.sistema_web.repository.DocumentoRepository;
import com.example.sistema_web.repository.OficioDosajeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OficioDosajeServiceImpl implements OficioDosajeService {

    private final OficioDosajeRepository repository;
    private final DocumentoRepository documentoRepository;

    @Override
    public OficioDosajeDTO crear(OficioDosajeDTO dto) {
        Documento doc = documentoRepository.findById(dto.getDocumentoId())
                .orElseThrow(() -> new RuntimeException("Documento no encontrado con ID: " + dto.getDocumentoId()));

        OficioDosaje oficio = OficioDosaje.builder()
                .nombreOficio(dto.getNombreOficio())
                .dirigido(dto.getDirigido())
                .referencia(dto.getReferencia())
                .nroInforme(dto.getNroInforme())
                .tipoMuestra(dto.getTipoMuestra())
                .nombreCompleto(dto.getNombreCompleto())
                .auxiliar(dto.getAuxiliar())
                .documento(doc)
                .build();

        return mapToDTO(repository.save(oficio));
    }

    @Override
    public OficioDosajeDTO obtenerPorId(Long id) {
        return repository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("OficioDosaje no encontrado con ID: " + id));
    }

    @Override
    public List<OficioDosajeDTO> listar() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OficioDosajeDTO actualizar(Long id, OficioDosajeDTO dto) {
        OficioDosaje oficio = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("OficioDosaje no encontrado con ID: " + id));

        Documento doc = documentoRepository.findById(dto.getDocumentoId())
                .orElseThrow(() -> new RuntimeException("Documento no encontrado con ID: " + dto.getDocumentoId()));

        oficio.setNombreOficio(dto.getNombreOficio());
        oficio.setDirigido(dto.getDirigido());
        oficio.setReferencia(dto.getReferencia());
        oficio.setNroInforme(dto.getNroInforme());
        oficio.setTipoMuestra(dto.getTipoMuestra());
        oficio.setNombreCompleto(dto.getNombreCompleto());
        oficio.setAuxiliar(dto.getAuxiliar());
        oficio.setDocumento(doc);

        return mapToDTO(repository.save(oficio));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("OficioDosaje no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }

    private OficioDosajeDTO mapToDTO(OficioDosaje oficio) {
        OficioDosajeDTO dto = new OficioDosajeDTO();
        dto.setId(oficio.getId());
        dto.setNombreOficio(oficio.getNombreOficio());
        dto.setDirigido(oficio.getDirigido());
        dto.setReferencia(oficio.getReferencia());
        dto.setNroInforme(oficio.getNroInforme());
        dto.setTipoMuestra(oficio.getTipoMuestra());
        dto.setNombreCompleto(oficio.getNombreCompleto());
        dto.setAuxiliar(oficio.getAuxiliar());
        dto.setDocumentoId(oficio.getDocumento().getId());
        return dto;
    }
}