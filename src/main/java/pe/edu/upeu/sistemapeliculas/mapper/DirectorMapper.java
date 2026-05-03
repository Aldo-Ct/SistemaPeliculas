package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.DirectorRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.DirectorResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Director;

// MapStruct genera automaticamente la clase que convierte Director <-> DTO.
@Mapper(componentModel = "spring")
public interface DirectorMapper {
    // Convierte la entidad que viene de la base de datos en respuesta para el cliente.
    DirectorResponseDTO toResponseDTO(Director director);

    // Convierte el request del cliente en entidad. El id y las peliculas no vienen del request.
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculas", ignore = true)
    Director toEntity(DirectorRequestDTO dto);
}
