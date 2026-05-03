package pe.edu.upeu.sistemapeliculas.service;


import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;

import java.util.List;
import java.util.UUID;

// Contrato con las operaciones de negocio para peliculas.
public interface PeliculaService {
    PeliculaResponseDTO save(PeliculaRequestDTO dto);
    PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto);
    List<PeliculaConGenerosResponseDTO> getAll();
    PeliculaConGenerosResponseDTO getById(UUID id);
    void deleteById(UUID id);
    // Operacion especial: crea una pelicula y asigna sus generos en una sola transaccion.
    PeliculaConGenerosResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto);
}
