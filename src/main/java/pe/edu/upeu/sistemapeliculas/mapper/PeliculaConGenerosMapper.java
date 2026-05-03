package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

@Mapper(componentModel = "spring")
public interface PeliculaConGenerosMapper {

    @Mapping(target = "directorNombre", source = "director.nombre")
    @Mapping(target = "generoNombres", expression = "java(pelicula.getPeliculaGeneros().stream().map(pg -> pg.getGenero().getNombre()).toList())")
    PeliculaConGenerosResponseDTO toResponseDTO(Pelicula pelicula);
}
