package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

@Mapper(componentModel = "spring")
public interface PeliculaMapper {
    PeliculaResponseDTO toResponseDTO(Pelicula pelicula);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);
}
