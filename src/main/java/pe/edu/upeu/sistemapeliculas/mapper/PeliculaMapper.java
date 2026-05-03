package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

// Mapper de Pelicula simple, sin incluir generos en la respuesta.
@Mapper(componentModel = "spring")
public interface PeliculaMapper {
    // Convierte una pelicula guardada en DTO de respuesta.
    PeliculaResponseDTO toResponseDTO(Pelicula pelicula);

    // El director se ignora porque se busca por directorId en el service.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);
}
