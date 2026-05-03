package pe.edu.upeu.sistemapeliculas.service;



import pe.edu.upeu.sistemapeliculas.dto.GeneroRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.GeneroResponseDTO;

import java.util.List;
import java.util.UUID;

// Contrato con las operaciones de negocio para generos.
public interface GeneroService {
    GeneroResponseDTO save(GeneroRequestDTO dto);
    GeneroResponseDTO update(UUID id, GeneroRequestDTO dto);
    List<GeneroResponseDTO> getAll();
    GeneroResponseDTO getById(UUID id);
    void deleteById(UUID id);
}
