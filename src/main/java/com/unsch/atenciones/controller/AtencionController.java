
package com.unsch.atenciones.controller;

import com.unsch.atenciones.entity.Atencion;
import com.unsch.atenciones.repository.AtencionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    private final AtencionRepository repository;

    public AtencionController(AtencionRepository repository) {
        this.repository = repository;
    }

    // Listar todas las atenciones
    @GetMapping
    public List<Atencion> listar() {
        return repository.findAll();
    }

    // Buscar una atención por ID
    @GetMapping("/{id}")
    public ResponseEntity<Atencion> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar una atención
    @PostMapping
    public Atencion registrar(@RequestBody Atencion atencion) {
        return repository.save(atencion);
    }

    // Actualizar una atención
    @PutMapping("/{id}")
    public ResponseEntity<Atencion> actualizar(
            @PathVariable Long id,
            @RequestBody Atencion datos) {

        return repository.findById(id).map(atencion -> {
            atencion.setFecha(datos.getFecha());
            atencion.setMotivo(datos.getMotivo());
            atencion.setEstado(datos.getEstado());

            return ResponseEntity.ok(repository.save(atencion));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Eliminar una atención
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
