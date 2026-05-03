# SistemaPeliculas

Backend REST para gestionar un catalogo de peliculas de una empresa de streaming. El sistema permite administrar directores, generos cinematograficos y peliculas, incluyendo la creacion de una pelicula con uno o mas generos en una sola operacion.

## Caso de uso

El sistema permite:

- Registrar, editar, consultar y eliminar directores.
- Registrar, editar, consultar y eliminar generos cinematograficos.
- Registrar, editar, consultar y eliminar peliculas asociadas a un director.
- Registrar una pelicula junto con sus generos en una sola peticion.
- Consultar peliculas mostrando el nombre del director y la lista de generos asignados.

## Stack tecnologico

- Java 25
- Spring Boot 3.x
- Gradle Kotlin DSL
- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Lombok
- Validation
- MapStruct
- Docker Compose

## Infraestructura

El proyecto incluye un archivo `docker-compose.yml` que levanta una base de datos PostgreSQL.

Configuracion principal:

- Host: `localhost`
- Puerto: `5432`
- Base de datos: `peliculas_db`
- Usuario: `postgres`
- Password: `123456`

Propiedades JPA configuradas:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/peliculas_db
spring.datasource.username=postgres
spring.datasource.password=123456
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Modelo de datos

### Director

Campos:

- `id`: UUID, clave primaria generada automaticamente.
- `nombre`: obligatorio, unico, maximo 100 caracteres.
- `nacionalidad`: maximo 100 caracteres.
- `anyoNacimiento`: anio de nacimiento.

Relacion:

- Un director puede tener muchas peliculas.

### Genero

Campos:

- `id`: UUID, clave primaria generada automaticamente.
- `nombre`: obligatorio, unico, maximo 50 caracteres.
- `descripcion`: maximo 300 caracteres.

Relacion:

- Un genero puede estar asociado a muchas peliculas mediante `PeliculaGenero`.

### Pelicula

Campos:

- `id`: UUID, clave primaria generada automaticamente.
- `titulo`: obligatorio, unico, maximo 200 caracteres.
- `sinopsis`: maximo 1000 caracteres.
- `anyoEstreno`: obligatorio.
- `duracionMinutos`: obligatorio, minimo 1.
- `clasificacion`: maximo 10 caracteres.
- `director`: relacion obligatoria hacia `Director`.

Relaciones:

- Muchas peliculas pertenecen a un director.
- Una pelicula puede tener muchos registros `PeliculaGenero`.

### PeliculaGenero

Tabla intermedia manual para la relacion entre peliculas y generos.

Campos:

- `id`: UUID, clave primaria generada automaticamente.
- `pelicula`: relacion obligatoria hacia `Pelicula`.
- `genero`: relacion obligatoria hacia `Genero`.

## Patrones implementados

El proyecto cumple los patrones tecnicos solicitados:

- Inyeccion de dependencias con `@RequiredArgsConstructor` y atributos `private final`.
- Servicios anotados con `@Transactional`.
- UUID como clave primaria en todas las entidades.
- Uso de `orElseThrow()` para recursos no encontrados.
- Controllers con `ResponseEntity`.
- Codigos HTTP correctos:
  - `200 OK` para consultas y actualizaciones.
  - `201 Created` para creaciones.
  - `204 No Content` para eliminaciones.
- `@Valid` en endpoints que reciben `@RequestBody`.
- DTOs separados para entrada y salida.
- Validaciones con Bean Validation en los RequestDTO.
- Mappers con MapStruct.
- Relaciones JPA con `FetchType.LAZY`.
- Manejo global de errores con `@RestControllerAdvice`.

## Capas del proyecto

El proyecto usa arquitectura por capas. La idea principal es que cada paquete tenga una responsabilidad clara y que el controller no haga todo directamente.

Flujo de una peticion:

```text
Cliente REST -> Controller -> Service -> Repository -> PostgreSQL
```

### `controller`

Aqui estan los endpoints REST. Reciben la peticion HTTP, validan el body con `@Valid`, llaman al service y retornan una respuesta con `ResponseEntity`.

Ejemplo en `PeliculaController`:

```java
@PostMapping("/con-generos")
public ResponseEntity<PeliculaConGenerosResponseDTO> saveConGeneros(
        @Valid @RequestBody PeliculaConGenerosRequestDTO dto
) {
    PeliculaConGenerosResponseDTO saved = peliculaService.saveConGeneros(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
```

Que hace ese codigo:

- Expone el endpoint `POST /peliculas/con-generos`.
- Recibe un JSON y lo convierte en `PeliculaConGenerosRequestDTO`.
- Valida los campos con `@Valid`.
- Llama a `peliculaService.saveConGeneros(dto)`.
- Devuelve `201 Created` con el DTO de respuesta.

### `dto`

Aqui estan los objetos que entran y salen de la API. Sirven para no exponer directamente las entidades JPA.

Ejemplo de entrada:

```java
public class PeliculaConGenerosRequestDTO {
    @NotBlank
    private String titulo;

    @NotNull
    private UUID directorId;

    @NotEmpty
    private List<UUID> generoIds;
}
```

Que hace ese codigo:

- Define los datos que el cliente debe enviar.
- `@NotBlank`, `@NotNull` y `@NotEmpty` validan campos obligatorios.
- `directorId` indica que la pelicula se asociara a un director existente.
- `generoIds` permite asignar uno o mas generos existentes.

Ejemplo de salida:

```java
public class PeliculaConGenerosResponseDTO {
    private UUID id;
    private String titulo;
    private String directorNombre;
    private List<String> generoNombres;
}
```

Que hace ese codigo:

- Controla que datos se devuelven al cliente.
- En vez de devolver todo el objeto `Director`, devuelve solo `directorNombre`.
- En vez de devolver objetos `Genero`, devuelve solo una lista de nombres.

### `entity`

Aqui estan las clases que representan las tablas de la base de datos. Tienen anotaciones JPA como `@Entity`, `@Id`, `@ManyToOne`, `@OneToMany` y `@JoinColumn`.

Ejemplo en `Pelicula`:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "director_id", nullable = false)
private Director director;
```

Que hace ese codigo:

- Indica que muchas peliculas pueden pertenecer a un director.
- Crea la FK `director_id` en la tabla de peliculas.
- `nullable = false` hace que una pelicula siempre tenga director.
- `FetchType.LAZY` evita cargar el director hasta que realmente se necesite.

Ejemplo en `PeliculaGenero`:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "pelicula_id", nullable = false)
private Pelicula pelicula;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "genero_id", nullable = false)
private Genero genero;
```

Que hace ese codigo:

- Representa la tabla intermedia manual.
- Une una pelicula con un genero.
- Permite que una pelicula tenga varios generos.

### `repository`

Aqui esta el acceso a base de datos. Los repositories extienden `JpaRepository`, por eso Spring ya proporciona metodos como `findAll`, `findById`, `save` y `deleteById`.

Ejemplo:

```java
public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {
    boolean existsByTitulo(String titulo);
}
```

Que hace ese codigo:

- Permite hacer CRUD sobre `Pelicula`.
- Usa `UUID` como tipo de ID.
- `existsByTitulo` sirve para validar que no se registre una pelicula duplicada.

### `service`

Aqui se definen las operaciones que el sistema ofrece. Es la interfaz o contrato.

Ejemplo:

```java
public interface PeliculaService {
    PeliculaResponseDTO save(PeliculaRequestDTO dto);
    PeliculaConGenerosResponseDTO saveConGeneros(PeliculaConGenerosRequestDTO dto);
}
```

Que hace ese codigo:

- Declara que operaciones debe tener el servicio de peliculas.
- Separa el contrato de la implementacion.
- Evita que el controller dependa directamente de una clase concreta.

### `service/impl`

Aqui esta la logica de negocio real. Se validan duplicados, se buscan entidades relacionadas y se guarda la informacion.

Ejemplo de logica en `saveConGeneros`:

```java
Director director = directorRepository.findById(dto.getDirectorId())
        .orElseThrow(() -> new ResourceNotFoundException("Director no encontrado"));

List<PeliculaGenero> relaciones = dto.getGeneroIds().stream().map(generoId -> {
    Genero genero = generoRepository.findById(generoId)
            .orElseThrow(() -> new ResourceNotFoundException("Genero no encontrado"));

    PeliculaGenero pg = new PeliculaGenero();
    pg.setPelicula(pelicula);
    pg.setGenero(genero);
    return pg;
}).toList();
```

Que hace ese codigo:

- Busca el director por ID.
- Si no existe, lanza una excepcion 404.
- Recorre los IDs de generos.
- Busca cada genero en la base de datos.
- Crea una relacion `PeliculaGenero` por cada genero.
- Deja lista la pelicula para guardarse con sus generos.

### `mapper`

Aqui se convierten entidades a DTOs y DTOs a entidades usando MapStruct.

Ejemplo:

```java
@Mapper(componentModel = "spring")
public interface PeliculaMapper {
    PeliculaResponseDTO toResponseDTO(Pelicula pelicula);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);
}
```

Que hace ese codigo:

- Convierte una entidad `Pelicula` en `PeliculaResponseDTO`.
- Convierte un `PeliculaRequestDTO` en entidad `Pelicula`.
- Ignora `id` porque lo genera la base de datos.
- Ignora `director` porque se busca aparte usando `directorId`.

### `exception`

Aqui se centraliza el manejo de errores. En vez de que cada controller arme errores manualmente, `GlobalExceptionHandler` captura las excepciones y responde con el codigo HTTP correcto.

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

Que hace ese codigo:

- Captura errores de recurso no encontrado.
- Devuelve `404 Not Found`.
- Retorna una respuesta estructurada con `ErrorResponseDTO`.

Respuesta breve para control oral:

> El controller recibe la peticion y llama al service. El service contiene la logica de negocio. El repository consulta o guarda en PostgreSQL. Las entity representan las tablas. Los DTO definen los datos de entrada y salida. Los mapper convierten entre entity y DTO. La capa exception maneja errores y devuelve codigos HTTP correctos.

## Endpoints

### Directores

Base: `/directores`

| Metodo | Endpoint | Descripcion | Codigo |
| --- | --- | --- | --- |
| GET | `/directores` | Lista todos los directores | 200 |
| GET | `/directores/{id}` | Obtiene un director por id | 200 |
| POST | `/directores` | Crea un director | 201 |
| PUT | `/directores/{id}` | Actualiza un director | 200 |
| DELETE | `/directores/{id}` | Elimina un director | 204 |

Ejemplo de creacion:

```json
{
  "nombre": "Christopher Nolan",
  "nacionalidad": "Britanico",
  "anyoNacimiento": 1970
}
```

### Generos

Base: `/generos`

| Metodo | Endpoint | Descripcion | Codigo |
| --- | --- | --- | --- |
| GET | `/generos` | Lista todos los generos | 200 |
| GET | `/generos/{id}` | Obtiene un genero por id | 200 |
| POST | `/generos` | Crea un genero | 201 |
| PUT | `/generos/{id}` | Actualiza un genero | 200 |
| DELETE | `/generos/{id}` | Elimina un genero | 204 |

Ejemplo de creacion:

```json
{
  "nombre": "Ciencia Ficcion",
  "descripcion": "Peliculas con elementos futuristas o cientificos"
}
```

### Peliculas

Base: `/peliculas`

| Metodo | Endpoint | Descripcion | Codigo |
| --- | --- | --- | --- |
| GET | `/peliculas` | Lista peliculas con director y generos | 200 |
| GET | `/peliculas/{id}` | Obtiene una pelicula con director y generos | 200 |
| POST | `/peliculas` | Crea una pelicula asociada a un director | 201 |
| PUT | `/peliculas/{id}` | Actualiza una pelicula | 200 |
| DELETE | `/peliculas/{id}` | Elimina una pelicula | 204 |

Ejemplo de creacion simple:

```json
{
  "titulo": "Inception",
  "sinopsis": "Un ladron que roba secretos corporativos mediante los suenos",
  "anyoEstreno": 2010,
  "duracionMinutos": 148,
  "clasificacion": "PG-13",
  "directorId": "00000000-0000-0000-0000-000000000000"
}
```

## Endpoint estrella

### POST `/peliculas/con-generos`

Registra una pelicula con su director existente y le asigna uno o mas generos existentes en una sola operacion. La logica de creacion de `PeliculaGenero` vive dentro de `PeliculaService`; `PeliculaGenero` no tiene controller propio.

Request:

```json
{
  "titulo": "Batman",
  "sinopsis": "Pelicula de accion y drama",
  "anyoEstreno": 2022,
  "duracionMinutos": 180,
  "clasificacion": "PG-13",
  "directorId": "00000000-0000-0000-0000-000000000000",
  "generoIds": [
    "11111111-1111-1111-1111-111111111111"
  ]
}
```

Response:

```json
{
  "id": "22222222-2222-2222-2222-222222222222",
  "titulo": "Batman",
  "sinopsis": "Pelicula de accion y drama",
  "anyoEstreno": 2022,
  "duracionMinutos": 180,
  "clasificacion": "PG-13",
  "directorNombre": "Matt Reeves",
  "generoNombres": [
    "Accion"
  ]
}
```

## Manejo de errores

El sistema retorna respuestas estructuradas mediante `ErrorResponseDTO`.

Ejemplo cuando un recurso no existe:

```json
{
  "timestamp": "2026-05-02T19:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Pelicula no encontrada con id: ...",
  "path": "/peliculas/...",
  "validationErrors": null
}
```

Ejemplo cuando hay errores de validacion:

```json
{
  "timestamp": "2026-05-02T19:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Datos de entrada invalidos",
  "path": "/peliculas",
  "validationErrors": {
    "titulo": "El titulo es obligatorio",
    "duracionMinutos": "La duracion debe ser al menos 1 minuto"
  }
}
```

## Ejecucion

Levantar PostgreSQL:

```powershell
docker compose up -d
```

Compilar el proyecto:

```powershell
.\gradlew.bat clean compileJava
```

Ejecutar tests:

```powershell
.\gradlew.bat test
```

Ejecutar la aplicacion:

```powershell
.\gradlew.bat bootRun
```

La API queda disponible en:

```text
http://localhost:8080
```

## Verificacion realizada

Se verifico que:

- Docker expone PostgreSQL en `localhost:5432`.
- El puerto `5432` responde correctamente.
- El proyecto compila con `.\gradlew.bat clean compileJava`.
- Los tests pasan con PostgreSQL levantado mediante Docker.

## Relacion con la rubrica

| Parte | Criterio | Estado |
| --- | --- | --- |
| A | Setup, dependencias, Docker Compose, conexion a BD | Cumplido |
| B | Entidades, relaciones, UUID, JPA, LAZY, cascade, orphanRemoval | Cumplido |
| C | Repositorios, DTOs, validaciones, MapStruct, sin Optional en services | Cumplido |
| D | Services, Controllers, `@Transactional`, `@RequiredArgsConstructor`, `orElseThrow`, codigos HTTP, `@Valid` | Cumplido |
| E | Endpoint `/peliculas/con-generos` con director, generos y respuesta completa | Cumplido |

## Control oral

Preguntas tipicas y respuestas preparadas segun el codigo del proyecto.

### Por que se usa `@RequiredArgsConstructor` en lugar de `@Autowired`

Se usa `@RequiredArgsConstructor` porque permite inyectar dependencias mediante constructor usando atributos `private final`. Esto hace que las dependencias obligatorias queden claras, evita inyeccion por campo y facilita las pruebas. Lombok genera automaticamente el constructor para los atributos `final`.

Ejemplo:

```java
@RequiredArgsConstructor
public class PeliculaController {
    private final PeliculaService peliculaService;
}
```

### Que hace `orElseThrow()` y por que se usa en el service

`orElseThrow()` se usa cuando un repositorio devuelve un `Optional`. Si el recurso existe, devuelve la entidad; si no existe, lanza una excepcion. En este proyecto se usa para manejar correctamente casos como director, genero o pelicula no encontrados.

Ejemplo:

```java
Pelicula pelicula = peliculaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Pelicula no encontrada con id: " + id));
```

Esto evita retornar `Optional` desde los servicios y permite responder con `404 Not Found`.

### Cual es la diferencia entre RequestDTO y ResponseDTO

El `RequestDTO` representa los datos que llegan desde el cliente. Por eso contiene validaciones como `@NotBlank`, `@NotNull`, `@Size` o `@Min`.

El `ResponseDTO` representa los datos que la API devuelve al cliente. No necesariamente tiene los mismos campos que la entidad. Por ejemplo, `PeliculaConGenerosResponseDTO` devuelve `directorNombre` y `generoNombres` en lugar de devolver objetos completos de `Director` y `Genero`.

### Que hace `@Transactional` en el ServiceImpl

`@Transactional` hace que los metodos del servicio se ejecuten dentro de una transaccion de base de datos. Si ocurre un error durante la operacion, los cambios se revierten.

Esto es importante especialmente en `saveConGeneros`, porque se crea una pelicula y tambien sus relaciones con generos. Si falla algun genero o director, no debe guardarse una pelicula incompleta.

### Por que `PeliculaGenero` no tiene su propio controller

`PeliculaGenero` es una tabla intermedia manual para representar la relacion entre peliculas y generos. No es un recurso principal del negocio como `Director`, `Genero` o `Pelicula`.

Por eso su logica vive dentro de `PeliculaService`, especialmente en el endpoint `/peliculas/con-generos`, donde se crean las relaciones internas entre la pelicula y sus generos.

### Como funciona internamente el endpoint `/peliculas/con-generos`

El endpoint recibe los datos de la pelicula, un `directorId` y una lista de `generoIds`.

Flujo interno:

- Valida que el titulo de la pelicula no este duplicado.
- Busca el director por `directorId`.
- Crea la entidad `Pelicula`.
- Recorre la lista `generoIds`.
- Por cada genero encontrado, crea una entidad `PeliculaGenero`.
- Asocia todas las relaciones a la pelicula.
- Guarda la pelicula; por `cascade=ALL`, tambien se guardan las relaciones.
- Retorna un DTO con los datos de la pelicula, el nombre del director y los nombres de los generos.

### Por que se usa `FetchType.LAZY` en las relaciones

`FetchType.LAZY` evita cargar automaticamente entidades relacionadas cuando no se necesitan. Esto mejora el rendimiento porque, por ejemplo, al consultar una pelicula no siempre es necesario cargar todo el director o todos los generos inmediatamente.

En este proyecto las relaciones se cargan solo cuando el servicio o mapper necesita construir una respuesta que incluya director y generos.
