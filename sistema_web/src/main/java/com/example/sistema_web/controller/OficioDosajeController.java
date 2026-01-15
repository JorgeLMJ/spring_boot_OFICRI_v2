// src/main/java/com/example/sistema_web/controller/OficioDosajeController.java
package com.example.sistema_web.controller;

import com.example.sistema_web.dto.OficioDosajeDTO;
import com.example.sistema_web.service.OficioDosajeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/oficio-dosaje")
@RequiredArgsConstructor
public class OficioDosajeController {

    private final OficioDosajeService service;

    @PostMapping
    public ResponseEntity<OficioDosajeDTO> crear(@RequestBody OficioDosajeDTO dto) {
        return ResponseEntity.ok(service.crear(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OficioDosajeDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<OficioDosajeDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    public ResponseEntity<OficioDosajeDTO> actualizar(@PathVariable Long id, @RequestBody OficioDosajeDTO dto) {
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}