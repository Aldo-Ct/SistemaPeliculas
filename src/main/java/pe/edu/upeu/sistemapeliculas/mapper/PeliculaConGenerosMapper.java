package pe.edu.upeu.sistemapeliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

// Mapper usado para respuestas que incluyen director y generos.
@Mapper(componentModel = "spring")
public interface PeliculaConGenerosMapper {

    // directorNombre sale de pelicula.director.nombre.
    // generoNombres se arma recorriendo las relaciones PeliculaGenero.
    @Mapping(target = "directorNombre", source = "director.nombre")
    @Mapping(target = "generoNombres", expression = "java(pelicula.getPeliculaGeneros().stream().map(pg -> pg.getGenero().getNombre()).toList())")
    PeliculaConGenerosResponseDTO toResponseDTO(Pelicula pelicula);
}
