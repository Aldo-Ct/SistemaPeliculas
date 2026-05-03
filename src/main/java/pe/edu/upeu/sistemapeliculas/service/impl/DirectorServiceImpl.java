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

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    @Override
    public DirectorResponseDTO save(DirectorRequestDTO dto) {
        if (directorRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un director con el nombre: " + dto.getNombre());
        }
        Director director = directorMapper.toEntity(dto);
        Director saved = directorRepository.save(director);
        return directorMapper.toResponseDTO(saved);
    }

    @Override
    public DirectorResponseDTO update(UUID id, DirectorRequestDTO dto) {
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
        return directorRepository.findAll()
                .stream()
                .map(directorMapper::toResponseDTO)
                .toList();
    }

    @Override
    public DirectorResponseDTO getById(UUID id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + id));
        return directorMapper.toResponseDTO(director);
    }

    @Override
    public void deleteById(UUID id) {
        if (!directorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Director no encontrado con id: " + id);
        }
        directorRepository.deleteById(id);
    }
}
