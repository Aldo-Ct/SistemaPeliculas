package pe.edu.upeu.sistemapeliculas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;
import pe.edu.upeu.sistemapeliculas.service.PeliculaService;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {
    private final PeliculaService peliculaService;

    @GetMapping
    public ResponseEntity<List<PeliculaConGenerosResponseDTO>> getAll() {
        List<PeliculaConGenerosResponseDTO> peliculas = peliculaService.getAll();
        return ResponseEntity.ok(peliculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaConGenerosResponseDTO> getById(@PathVariable UUID id) {
        PeliculaConGenerosResponseDTO pelicula = peliculaService.getById(id);
        return ResponseEntity.ok(pelicula);
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> save(@Valid @RequestBody PeliculaRequestDTO dto) {
        PeliculaResponseDTO saved = peliculaService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody PeliculaRequestDTO dto) {
        PeliculaResponseDTO updated = peliculaService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        peliculaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/con-generos")
    public ResponseEntity<PeliculaConGenerosResponseDTO> saveConGeneros(@Valid @RequestBody PeliculaConGenerosRequestDTO dto) {
        PeliculaConGenerosResponseDTO saved = peliculaService.saveConGeneros(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
