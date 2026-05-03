package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.GeneroRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.GeneroResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Genero;

@Mapper(componentModel = "spring")
public interface GeneroMapper {
    GeneroResponseDTO toResponseDTO(Genero genero);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Genero toEntity(GeneroRequestDTO dto);
}
