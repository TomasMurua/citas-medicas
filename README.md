# Citas Medicas - Microservicio

Microservicio para gestionar reservas de citas medicas.

## Tecnologias

- Java 21
- Spring Boot 3.4.4
- Maven

## Como ejecutar

```bash
mvn spring-boot:run
```

La aplicacion corre en `http://localhost:8081`

## Endpoints

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| GET | /pacientes | Listar todos los pacientes |
| GET | /pacientes/{id} | Obtener paciente por ID |
| GET | /doctores | Listar todos los doctores |
| GET | /doctores/{id} | Obtener doctor por ID |
| GET | /citas | Listar todas las citas |
| GET | /citas/{id} | Obtener cita por ID |
| GET | /citas/paciente/{id} | Filtrar citas por paciente |

## Estructura

```
src/main/java/com/duoc/citasmedicas/
  controller/    -> Controladores REST
  model/         -> Clases de modelo (Paciente, Doctor, Cita)
  service/       -> Logica de negocio y datos en memoria
```
