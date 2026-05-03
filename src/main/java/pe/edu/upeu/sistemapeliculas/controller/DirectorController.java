package pe.edu.upeu.sistemapeliculas.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.sistemapeliculas.dto.DirectorRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.DirectorResponseDTO;
import pe.edu.upeu.sistemapeliculas.service.DirectorService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {
    // El controller depende de la interfaz del servicio, no de la implementacion concreta.
    private final DirectorService directorService;

    // Lista todos los directores registrados.
    @GetMapping
    public ResponseEntity<List<DirectorResponseDTO>> getAll() {
        List<DirectorResponseDTO> directores = directorService.getAll();
        return ResponseEntity.ok(directores);
    }

    // Busca un director por su UUID.
    @GetMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> getById(@PathVariable UUID id) {
        DirectorResponseDTO director = directorService.getById(id);
        return ResponseEntity.ok(director);
    }

    // Crea un director. @Valid activa las validaciones del DirectorRequestDTO.
    @PostMapping
    public ResponseEntity<DirectorResponseDTO> save(@Valid @RequestBody DirectorRequestDTO dto) {
        DirectorResponseDTO saved = directorService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Actualiza un director existente usando el id de la URL y los datos del body.
    @PutMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody DirectorRequestDTO dto) {
        DirectorResponseDTO updated = directorService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    // Elimina un director. Si se elimina correctamente, responde 204 sin contenido.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        directorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
