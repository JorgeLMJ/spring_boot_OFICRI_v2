package com.example.sistema_web.service;

import com.example.sistema_web.dto.DocumentoDTO;
import java.util.List;

public interface DocumentoService {
    DocumentoDTO crear(DocumentoDTO dto);
    DocumentoDTO obtenerPorId(Long id);
    List<DocumentoDTO> listar();
    DocumentoDTO actualizar(Long id, DocumentoDTO dto);
    void eliminar(Long id);

}
