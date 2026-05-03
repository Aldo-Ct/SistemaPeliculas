package pe.edu.upeu.sistemapeliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.sistemapeliculas.dto.GeneroRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.GeneroResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Genero;
import pe.edu.upeu.sistemapeliculas.exception.DuplicateResourceException;
import pe.edu.upeu.sistemapeliculas.exception.ResourceNotFoundException;
import pe.edu.upeu.sistemapeliculas.mapper.GeneroMapper;
import pe.edu.upeu.sistemapeliculas.repository.GeneroRepository;
import pe.edu.upeu.sistemapeliculas.service.GeneroService;


import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class GeneroServiceImpl implements GeneroService {

    // Repositorio para acceder a la tabla de generos.
    private final GeneroRepository generoRepository;
    // Mapper para convertir entre Genero y sus DTOs.
    private final GeneroMapper generoMapper;

    @Override
    public GeneroResponseDTO save(GeneroRequestDTO dto) {
        // Evita registrar dos generos con el mismo nombre.
        if (generoRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un género con el nombre: " + dto.getNombre());
        }
        Genero genero = generoMapper.toEntity(dto);
        Genero saved = generoRepository.save(genero);
        return generoMapper.toResponseDTO(saved);
    }

    @Override
    public GeneroResponseDTO update(UUID id, GeneroRequestDTO dto) {
        // Busca el genero antes de actualizarlo.
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado con id: " + id));
        if (!genero.getNombre().equals(dto.getNombre()) && generoRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un género con el nombre: " + dto.getNombre());
        }
        genero.setNombre(dto.getNombre());
        genero.setDescripcion(dto.getDescripcion());
        Genero updated = generoRepository.save(genero);
        return generoMapper.toResponseDTO(updated);
    }

    @Override
    public List<GeneroResponseDTO> getAll() {
        // Lista todos los generos y los convierte a DTO.
        return generoRepository.findAll()
                .stream()
                .map(generoMapper::toResponseDTO)
                .toList();
    }

    @Override
    public GeneroResponseDTO getById(UUID id) {
        // Devuelve 404 si el genero no existe.
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado con id: " + id));
        return generoMapper.toResponseDTO(genero);
    }

    @Override
    public void deleteById(UUID id) {
        // Controla que no se intente eliminar un genero inexistente.
        if (!generoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Género no encontrado con id: " + id);
        }
        generoRepository.deleteById(id);
    }
}
