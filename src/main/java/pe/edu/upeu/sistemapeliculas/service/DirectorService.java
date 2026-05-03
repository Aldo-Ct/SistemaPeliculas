package pe.edu.upeu.sistemapeliculas.service;
import pe.edu.upeu.sistemapeliculas.dto.DirectorRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.DirectorResponseDTO;
import java.util.List;
import java.util.UUID;

// Contrato con las operaciones de negocio para directores.
public interface DirectorService {
    DirectorResponseDTO save(DirectorRequestDTO dto);
    DirectorResponseDTO update(UUID id, DirectorRequestDTO dto);
    List<DirectorResponseDTO> getAll();
    DirectorResponseDTO getById(UUID id);
    void deleteById(UUID id);
}
