# Guia de estudio: capas del proyecto SistemaPeliculas

Esta guia resume que hace cada paquete del proyecto y que puedes responder si te preguntan en el control oral.

## Flujo general

Cuando el cliente hace una peticion REST, el flujo normal es:

```text
Cliente REST -> Controller -> Service -> Repository -> PostgreSQL
```

Y para los datos:

```text
RequestDTO -> Controller -> Service -> Entity -> Repository -> Base de datos
Base de datos -> Entity -> Mapper -> ResponseDTO -> Controller -> Cliente REST
```

## controller

El paquete `controller` contiene las clases que exponen los endpoints REST.

Ejemplos:

- `DirectorController`
- `GeneroController`
- `PeliculaController`

Que se hace aqui:

- Se define la ruta base con `@RequestMapping`.
- Se crean endpoints con `@GetMapping`, `@PostMapping`, `@PutMapping` y `@DeleteMapping`.
- Se reciben datos JSON usando `@RequestBody`.
- Se validan los datos con `@Valid`.
- Se llama al service correspondiente.
- Se devuelve una respuesta con `ResponseEntity`.
- Se controlan codigos HTTP como `200`, `201` y `204`.

Ejemplo:

```java
@PostMapping
public ResponseEntity<PeliculaResponseDTO> save(@Valid @RequestBody PeliculaRequestDTO dto) {
    PeliculaResponseDTO saved = peliculaService.save(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
```

Como explicarlo:

> El controller recibe la peticion HTTP, valida el DTO de entrada, llama al service y devuelve una respuesta HTTP correcta. No contiene la logica fuerte del negocio.

## dto

El paquete `dto` contiene los objetos que se usan para entrada y salida de datos.

Tipos principales:

- `RequestDTO`: datos que llegan desde el cliente.
- `ResponseDTO`: datos que la API devuelve al cliente.

Ejemplos:

- `DirectorRequestDTO`
- `DirectorResponseDTO`
- `GeneroRequestDTO`
- `GeneroResponseDTO`
- `PeliculaRequestDTO`
- `PeliculaResponseDTO`
- `PeliculaConGenerosRequestDTO`
- `PeliculaConGenerosResponseDTO`
- `ErrorResponseDTO`

Que se hace aqui:

- Se definen los campos que el cliente puede enviar.
- Se agregan validaciones como `@NotBlank`, `@NotNull`, `@Size`, `@Min` y `@NotEmpty`.
- Se controla que datos se devuelven.
- Se evita exponer directamente las entidades JPA.

Ejemplo:

```java
@NotBlank(message = "El titulo es obligatorio")
@Size(max = 200, message = "El titulo debe tener maximo 200 caracteres")
private String titulo;
```

Como explicarlo:

> Uso DTOs para separar los datos de entrada y salida de las entidades. Los RequestDTO validan lo que llega del cliente y los ResponseDTO definen lo que se devuelve.

## entity

El paquete `entity` contiene las clases que representan las tablas de la base de datos.

Entidades del proyecto:

- `Director`
- `Genero`
- `Pelicula`
- `PeliculaGenero`

Que se hace aqui:

- Se define cada tabla con `@Entity`.
- Se define la clave primaria con `@Id`.
- Se genera el UUID con `@GeneratedValue(strategy = GenerationType.UUID)`.
- Se configuran columnas con `@Column`.
- Se definen relaciones con `@ManyToOne` y `@OneToMany`.
- Se nombran claves foraneas con `@JoinColumn`.
- Se usa `FetchType.LAZY` para cargar relaciones solo cuando se necesiten.

Ejemplo:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "director_id", nullable = false)
private Director director;
```

Que significa:

- Muchas peliculas pueden tener un director.
- En la tabla pelicula se crea la columna `director_id`.
- La pelicula no puede existir sin director.
- El director se carga solo cuando se necesita.

Como explicarlo:

> Las entidades representan el modelo persistente. JPA usa estas clases para crear y manejar las tablas en PostgreSQL.

## exception

El paquete `exception` contiene el manejo de errores del sistema.

Clases:

- `ResourceNotFoundException`
- `DuplicateResourceException`
- `GlobalExceptionHandler`

Que se hace aqui:

- Se crean excepciones personalizadas para errores comunes.
- Se captura cuando un recurso no existe.
- Se captura cuando se intenta crear un registro duplicado.
- Se capturan errores de validacion.
- Se responde con codigos HTTP correctos.
- Se devuelve un `ErrorResponseDTO` estructurado.

Ejemplo:

```java
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponseDTO> handleResourceNotFound(
        ResourceNotFoundException ex,
        HttpServletRequest request
) {
    return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request, null);
}
```

Que significa:

- Si un service lanza `ResourceNotFoundException`, esta clase la captura.
- Devuelve `404 Not Found`.
- Devuelve un JSON ordenado con mensaje, ruta, estado y fecha.

Por que se agrego:

> Lo agregue para manejar correctamente los errores. Sin esta capa, muchos errores de negocio podrian responder como `500 Internal Server Error`. Con `exception`, un recurso no encontrado responde `404`, un duplicado responde `400`, y las validaciones tambien responden `400`.

Como explicarlo:

> La capa exception centraliza los errores. Asi no necesito manejar errores en cada controller y puedo devolver respuestas HTTP correctas y estructuradas.

## mapper

El paquete `mapper` contiene interfaces de MapStruct.

Mappers:

- `DirectorMapper`
- `GeneroMapper`
- `PeliculaMapper`
- `PeliculaConGenerosMapper`

Que se hace aqui:

- Se convierte de entidad a DTO.
- Se convierte de DTO a entidad.
- Se evita escribir conversiones manuales repetidas.
- Se mapean campos especiales, por ejemplo `director.nombre` hacia `directorNombre`.

Ejemplo:

```java
@Mapping(target = "directorNombre", source = "director.nombre")
@Mapping(target = "generoNombres", expression = "java(pelicula.getPeliculaGeneros().stream().map(pg -> pg.getGenero().getNombre()).toList())")
PeliculaConGenerosResponseDTO toResponseDTO(Pelicula pelicula);
```

Que significa:

- El nombre del director se obtiene desde la relacion `director`.
- Los nombres de generos se obtienen recorriendo la lista `peliculaGeneros`.
- La API devuelve datos simples, no entidades completas.

Como explicarlo:

> MapStruct genera automaticamente el codigo de conversion entre Entity y DTO. Esto hace que el service quede mas limpio.

## repository

El paquete `repository` contiene las interfaces que acceden a la base de datos.

Repositorios:

- `DirectorRepository`
- `GeneroRepository`
- `PeliculaRepository`
- `PeliculaGeneroRepository`

Que se hace aqui:

- Se extiende `JpaRepository`.
- Se obtiene CRUD automatico.
- Se usan metodos como `findAll`, `findById`, `save`, `deleteById` y `existsById`.
- Se crean consultas por nombre de metodo, como `existsByNombre` y `existsByTitulo`.

Ejemplo:

```java
public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {
    boolean existsByTitulo(String titulo);
}
```

Que significa:

- El repositorio trabaja con la entidad `Pelicula`.
- El ID es de tipo `UUID`.
- `existsByTitulo` permite validar peliculas duplicadas.

Como explicarlo:

> Repository es la capa de acceso a datos. Spring Data JPA implementa automaticamente las consultas basicas y tambien puede generar consultas por el nombre del metodo.

## service

El paquete `service` contiene las interfaces que definen las operaciones de negocio.

Ejemplos:

- `DirectorService`
- `GeneroService`
- `PeliculaService`

Que se hace aqui:

- Se define que operaciones existen.
- Se separa el contrato de la implementacion.
- El controller depende de la interfaz, no de la clase concreta.

Ejemplo:

```java
public interface PeliculaService {
    PeliculaResponseDTO save(PeliculaRequestDTO dto);
    PeliculaConGenerosResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto);
}
```

Como explicarlo:

> El service define las acciones del negocio. El controller llama al service y no trabaja directamente con repositorios.

## service/impl

Dentro de `service/impl` estan las clases que implementan la logica real.

Ejemplos:

- `DirectorServiceImpl`
- `GeneroServiceImpl`
- `PeliculaServiceImpl`

Que se hace aqui:

- Se validan duplicados.
- Se buscan recursos por ID.
- Se lanza `ResourceNotFoundException` si algo no existe.
- Se guarda, actualiza, lista o elimina informacion.
- Se usa `@Transactional` para manejar operaciones de base de datos como una transaccion.
- Se implementa el endpoint especial `saveConGeneros`.

Ejemplo:

```java
Director director = directorRepository.findById(dto.getDirectorId())
        .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));
```

Que significa:

- Se busca el director por ID.
- Si existe, se usa.
- Si no existe, se lanza una excepcion que termina como `404 Not Found`.

Endpoint especial:

```text
POST /peliculas/con-generos
```

Flujo interno:

- Valida que el titulo no este duplicado.
- Busca el director por `directorId`.
- Crea la pelicula.
- Recorre la lista `generoIds`.
- Busca cada genero.
- Crea relaciones `PeliculaGenero`.
- Asocia las relaciones a la pelicula.
- Guarda la pelicula.
- Retorna una respuesta con el nombre del director y la lista de generos.

Como explicarlo:

> La implementacion del service contiene la logica de negocio. En `PeliculaServiceImpl`, por ejemplo, se valida el titulo, se busca el director, se buscan los generos y se crea la pelicula con sus relaciones en una sola transaccion.

## Respuesta corta para estudiar

> El controller recibe la peticion REST y llama al service. El DTO controla los datos de entrada y salida. La entity representa la tabla en la base de datos. El repository accede a PostgreSQL con JPA. El service define las operaciones y el service impl contiene la logica de negocio. El mapper convierte entre entity y DTO. La capa exception centraliza los errores y devuelve codigos HTTP correctos.

