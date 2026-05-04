# Citas Medicas - Microservicio

Microservicio Spring Boot para gestionar pacientes, doctores y citas medicas. Conecta a Oracle, expone respuestas con HATEOAS y se ejecuta containerizado.

## Stack

- Java 21 + Spring Boot 3.4.4
- Spring Data JPA + Oracle JDBC (`ojdbc11`)
- Spring HATEOAS
- JUnit 5 + Mockito
- Maven, Docker, Docker Compose

## Ejecutar con Docker (recomendado)

```bash
docker compose up -d
```

Levanta Oracle + el microservicio. Disponible en `http://localhost:8081`.

## Ejecutar local sin Docker

```bash
# Levantar Oracle aparte (mismo compose, solo el servicio oracle)
docker compose up -d oracle

# Ejecutar Spring Boot
mvn spring-boot:run
```

## Pruebas

```bash
mvn test
```

- `DoctorServiceTest`: 4 pruebas de servicio con Mockito
- `DoctorControllerHateoasTest`: 2 pruebas verificando enlaces HATEOAS

## Endpoints

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| GET | /pacientes | Listar pacientes (con `_links`) |
| GET | /pacientes/{id} | Obtener paciente |
| POST | /pacientes | Crear paciente |
| PUT | /pacientes/{id} | Actualizar |
| DELETE | /pacientes/{id} | Eliminar |
| GET | /doctores | Listar doctores |
| GET | /doctores/{id} | Obtener doctor |
| POST | /doctores | Crear doctor |
| PUT | /doctores/{id} | Actualizar |
| DELETE | /doctores/{id} | Eliminar |
| GET | /citas | Listar citas |
| GET | /citas/{id} | Obtener cita |
| GET | /citas/paciente/{id} | Filtrar por paciente |
| GET | /citas/estado/{estado} | Filtrar por estado |
| POST | /citas | Crear cita |
| PUT | /citas/{id} | Actualizar |
| DELETE | /citas/{id} | Eliminar |

## Arquitectura

```
src/main/java/com/duoc/citasmedicas/
  controller/   -> Controladores REST + enlaces HATEOAS
  service/      -> Logica de negocio + mapeo entity->DTO
  repository/   -> Interfaces JpaRepository (@Repository)
  model/        -> Entidades JPA
  dto/          -> RequestDto (entrada) y ResponseDto (salida con links)
  exception/    -> Manejo global de errores
  config/       -> Carga inicial de datos
```
