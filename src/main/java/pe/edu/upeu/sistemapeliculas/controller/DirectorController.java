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
    private final DirectorService directorService;

    @GetMapping
    public ResponseEntity<List<DirectorResponseDTO>> getAll() {
        List<DirectorResponseDTO> directores = directorService.getAll();
        return ResponseEntity.ok(directores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> getById(@PathVariable UUID id) {
        DirectorResponseDTO director = directorService.getById(id);
        return ResponseEntity.ok(director);
    }

    @PostMapping
    public ResponseEntity<DirectorResponseDTO> save(@Valid @RequestBody DirectorRequestDTO dto) {
        DirectorResponseDTO saved = directorService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody DirectorRequestDTO dto) {
        DirectorResponseDTO updated = directorService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        directorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}