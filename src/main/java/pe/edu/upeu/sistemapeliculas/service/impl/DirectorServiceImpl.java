package pe.edu.upeu.sistemapeliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.sistemapeliculas.dto.DirectorRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.DirectorResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Director;
import pe.edu.upeu.sistemapeliculas.exception.DuplicateResourceException;
import pe.edu.upeu.sistemapeliculas.exception.ResourceNotFoundException;
import pe.edu.upeu.sistemapeliculas.mapper.DirectorMapper;
import pe.edu.upeu.sistemapeliculas.repository.DirectorRepository;
import pe.edu.upeu.sistemapeliculas.service.DirectorService;


import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class DirectorServiceImpl implements DirectorService {

    // Repositorio para consultar y guardar directores.
    private final DirectorRepository directorRepository;
    // Mapper para convertir Entity <-> DTO.
    private final DirectorMapper directorMapper;

    @Override
    public DirectorResponseDTO save(DirectorRequestDTO dto) {
        // Valida la regla de negocio: no permitir nombres duplicados.
        if (directorRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un director con el nombre: " + dto.getNombre());
        }
        Director director = directorMapper.toEntity(dto);
        Director saved = directorRepository.save(director);
        return directorMapper.toResponseDTO(saved);
    }

    @Override
    public DirectorResponseDTO update(UUID id, DirectorRequestDTO dto) {
        // Busca el director; si no existe, lanza 404.
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + id));
        if (!director.getNombre().equals(dto.getNombre()) && directorRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un director con el nombre: " + dto.getNombre());
        }
        director.setNombre(dto.getNombre());
        director.setNacionalidad(dto.getNacionalidad());
        director.setAnyoNacimiento(dto.getAnyoNacimiento());
        Director updated = directorRepository.save(director);
        return directorMapper.toResponseDTO(updated);
    }

    @Override
    public List<DirectorResponseDTO> getAll() {
        // Convierte cada entidad Director en DirectorResponseDTO.
        return directorRepository.findAll()
                .stream()
                .map(directorMapper::toResponseDTO)
                .toList();
    }

    @Override
    public DirectorResponseDTO getById(UUID id) {
        // findById devuelve Optional; orElseThrow controla el caso no encontrado.
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + id));
        return directorMapper.toResponseDTO(director);
    }

    @Override
    public void deleteById(UUID id) {
        // Antes de eliminar se valida que el recurso exista.
        if (!directorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Director no encontrado con id: " + id);
        }
        directorRepository.deleteById(id);
    }
}
