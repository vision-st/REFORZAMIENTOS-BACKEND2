# biblioteca-base-api

Backend base para un **reforzamiento de Spring Security**.

## Idea pedagógica

Este proyecto está pensado para partir desde una aplicación **funcional y sin seguridad**. La premisa para la clase es:

> “Nos entregaron esta API backend ya construida. Ahora debemos aplicar Spring Security paso a paso, entendiendo qué problema resuelve cada concepto.”

## Negocio

Mini sistema de biblioteca con:
- gestión de libros
- registro de préstamos
- devolución de préstamos

## Arquitectura

Se usa una arquitectura en capas clásica:
- `controller`
- `service`
- `repository`
- `entity`
- `dto`
- `exception`
- `config`

## Base de datos y documentación

- H2 en memoria
- consola disponible en `/h2-console`
- Swagger UI disponible en `/swagger-ui.html`

## Endpoints principales

### Libros
- `GET /api/books`
- `GET /api/books/{id}`
- `POST /api/books`
- `PUT /api/books/{id}`
- `DELETE /api/books/{id}`

### Préstamos
- `GET /api/loans`
- `GET /api/loans/active`
- `POST /api/loans`
- `POST /api/loans/{loanId}/return`

## Regla de negocio importante

Un libro no puede prestarse si ya está prestado.

## Datos iniciales

El proyecto carga libros de ejemplo al iniciar.

## Ejecución

```bash
./mvnw spring-boot:run
```

Luego se puede revisar:
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console`

## Propósito del reforzamiento

Esta base permite enseñar luego, de forma incremental:
- qué hace Spring Security por defecto
- por qué de pronto aparecen rutas bloqueadas
- cómo definir rutas públicas y protegidas
- cómo configurar usuarios en memoria
- cómo usar login HTTP Basic o formulario
- cómo introducir conceptos de autenticación y autorización
