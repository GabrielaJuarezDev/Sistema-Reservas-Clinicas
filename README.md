# Sistema de Reservas para Clínicas, Hospitales y Centros Médicos

Plataforma de reservas para clínicas con gestión de turnos, pacientes y profesionales de la salud.

## Tecnologías

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 (configurable a MySQL)

## Ejecutar

```bash
mvn spring-boot:run
```

API en `http://localhost:8081`

- **GET/POST** `/api/pacientes` – Pacientes
- **GET/POST** `/api/profesionales` – Profesionales
- **GET/POST** `/api/turnos` – Turnos / reservas

## Autor

Gabriela Tecuapacho Juárez – [GitHub](https://github.com/GabrielaJuarezDev)
