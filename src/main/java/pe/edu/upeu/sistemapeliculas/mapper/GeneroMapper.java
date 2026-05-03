package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.GeneroRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.GeneroResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Genero;

// Mapper de Genero usando MapStruct.
@Mapper(componentModel = "spring")
public interface GeneroMapper {
    // Convierte entidad Genero a DTO de respuesta.
    GeneroResponseDTO toResponseDTO(Genero genero);

    // Convierte DTO de entrada a entidad Genero.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Genero toEntity(GeneroRequestDTO dto);
}
