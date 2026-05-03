package pe.edu.upeu.sistemapeliculas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.sistemapeliculas.dto.GeneroRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.GeneroResponseDTO;
import pe.edu.upeu.sistemapeliculas.service.GeneroService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/generos")
@RequiredArgsConstructor
public class GeneroController {
    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<GeneroResponseDTO>> getAll() {
        List<GeneroResponseDTO> generos = generoService.getAll();
        return ResponseEntity.ok(generos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> getById(@PathVariable UUID id) {
        GeneroResponseDTO genero = generoService.getById(id);
        return ResponseEntity.ok(genero);
    }

    @PostMapping
    public ResponseEntity<GeneroResponseDTO> save(@Valid @RequestBody GeneroRequestDTO dto) {
        GeneroResponseDTO saved = generoService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody GeneroRequestDTO dto) {
        GeneroResponseDTO updated = generoService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        generoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}