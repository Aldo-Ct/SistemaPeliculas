package pe.edu.upeu.sistemapeliculas.service;


import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;

import java.util.List;
import java.util.UUID;

public interface PeliculaService {
    PeliculaResponseDTO save(PeliculaRequestDTO dto);
    PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto);
    List<PeliculaConGenerosResponseDTO> getAll();
    PeliculaConGenerosResponseDTO getById(UUID id);
    void deleteById(UUID id);
    PeliculaConGenerosResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto); // ⭐ Endpoint estrella
}