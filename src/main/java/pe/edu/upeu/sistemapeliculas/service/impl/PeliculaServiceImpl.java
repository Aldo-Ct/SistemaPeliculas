package pe.edu.upeu.sistemapeliculas.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaRequestDTO;
import pe.edu.upeu.sistemapeliculas.dto.PeliculaResponseDTO;
import pe.edu.upeu.sistemapeliculas.entity.Director;
import pe.edu.upeu.sistemapeliculas.entity.Genero;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;
import pe.edu.upeu.sistemapeliculas.entity.PeliculaGenero;
import pe.edu.upeu.sistemapeliculas.exception.DuplicateResourceException;
import pe.edu.upeu.sistemapeliculas.exception.ResourceNotFoundException;
import pe.edu.upeu.sistemapeliculas.mapper.PeliculaConGenerosMapper;
import pe.edu.upeu.sistemapeliculas.mapper.PeliculaMapper;
import pe.edu.upeu.sistemapeliculas.repository.DirectorRepository;
import pe.edu.upeu.sistemapeliculas.repository.GeneroRepository;
import pe.edu.upeu.sistemapeliculas.repository.PeliculaRepository;
import pe.edu.upeu.sistemapeliculas.service.PeliculaService;


import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class PeliculaServiceImpl implements PeliculaService {

    // Repositorios necesarios para guardar peliculas y validar relaciones.
    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;

    // Mappers para convertir entidades a respuestas DTO.
    private final PeliculaMapper peliculaMapper;
    private final PeliculaConGenerosMapper peliculaConGenerosMapper;

    @Override
    public PeliculaResponseDTO save(PeliculaRequestDTO dto) {
        // Regla de negocio: el titulo de la pelicula debe ser unico.
        if (peliculaRepository.existsByTitulo(dto.getTitulo())) {
            throw new DuplicateResourceException("Ya existe una película con el título: " + dto.getTitulo());
        }
        // Antes de guardar, se valida que el director enviado exista.
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + dto.getDirectorId()));
        Pelicula pelicula = peliculaMapper.toEntity(dto);
        pelicula.setDirector(director);
        Pelicula saved = peliculaRepository.save(pelicula);
        return peliculaMapper.toResponseDTO(saved);
    }

    @Override
    public PeliculaResponseDTO update(UUID id, PeliculaRequestDTO dto) {
        // Busca la pelicula que se quiere modificar.
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película no encontrada con id: " + id));
        // Si cambia el titulo, se valida que el nuevo titulo no exista.
        if (!pelicula.getTitulo().equals(dto.getTitulo()) && peliculaRepository.existsByTitulo(dto.getTitulo())) {
            throw new DuplicateResourceException("Ya existe una película con el título: " + dto.getTitulo());
        }
        // Valida que el director nuevo o actual exista.
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + dto.getDirectorId()));
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setSinopsis(dto.getSinopsis());
        pelicula.setAnyoEstreno(dto.getAnyoEstreno());
        pelicula.setDuracionMinutos(dto.getDuracionMinutos());
        pelicula.setClasificacion(dto.getClasificacion());
        pelicula.setDirector(director);
        Pelicula updated = peliculaRepository.save(pelicula);
        return peliculaMapper.toResponseDTO(updated);
    }

    @Override
    public List<PeliculaConGenerosResponseDTO> getAll() {
        // Lista peliculas y devuelve una respuesta enriquecida con director y generos.
        return peliculaRepository.findAll()
                .stream()
                .map(peliculaConGenerosMapper::toResponseDTO)
                .toList();
    }

    @Override
    public PeliculaConGenerosResponseDTO getById(UUID id) {
        // Busca una pelicula y responde con director y generos.
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película no encontrada con id: " + id));
        return peliculaConGenerosMapper.toResponseDTO(pelicula);
    }

    @Override
    public void deleteById(UUID id) {
        // Evita eliminar una pelicula inexistente.
        if (!peliculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Película no encontrada con id: " + id);
        }
        peliculaRepository.deleteById(id);
    }

    @Override
    public PeliculaConGenerosResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto) {
        // Primero se valida que no exista otra pelicula con el mismo titulo.
        if (peliculaRepository.existsByTitulo(dto.getTitulo())) {
            throw new DuplicateResourceException("Ya existe una película con el título: " + dto.getTitulo());
        }

        // Se busca el director existente que llego en el request.
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado con id: " + dto.getDirectorId()));

        // Se crea manualmente la entidad Pelicula con los datos del DTO.
        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setSinopsis(dto.getSinopsis());
        pelicula.setAnyoEstreno(dto.getAnyoEstreno());
        pelicula.setDuracionMinutos(dto.getDuracionMinutos());
        pelicula.setClasificacion(dto.getClasificacion());
        pelicula.setDirector(director);

        // Por cada generoId se busca el genero y se crea la relacion PeliculaGenero.
        List<PeliculaGenero> relaciones = dto.getGeneroIds().stream().map(generoId -> {
            Genero genero = generoRepository.findById(generoId)
                    .orElseThrow(() -> new ResourceNotFoundException("Género no encontrado con id: " + generoId));
            PeliculaGenero pg = new PeliculaGenero();
            pg.setPelicula(pelicula);
            pg.setGenero(genero);
            return pg;
        }).toList();

        pelicula.setPeliculaGeneros(relaciones);

        // Al guardar Pelicula, cascade=ALL guarda tambien sus relaciones PeliculaGenero.
        Pelicula saved = peliculaRepository.save(pelicula);

        // Se construye el DTO de respuesta con datos simples, no entidades completas.
        PeliculaConGenerosResponseDTO response = new PeliculaConGenerosResponseDTO();
        response.setId(saved.getId());
        response.setTitulo(saved.getTitulo());
        response.setSinopsis(saved.getSinopsis());
        response.setAnyoEstreno(saved.getAnyoEstreno());
        response.setDuracionMinutos(saved.getDuracionMinutos());
        response.setClasificacion(saved.getClasificacion());
        response.setDirectorNombre(director.getNombre());
        response.setGeneroNombres(
            saved.getPeliculaGeneros().stream()
                .map(pg -> pg.getGenero().getNombre())
                .toList()
        );

        return response;
    }
}
