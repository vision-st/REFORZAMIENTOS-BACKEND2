# REFORZAMIENTOS-BACKEND2

Repositorio de apoyo para el reforzamiento de **Spring Security** en Backend 2.

## Propósito del repositorio

Este material está pensado para trabajar sobre una aplicación Spring Boot ya funcional y, a partir de ella, incorporar seguridad de forma progresiva.

La idea del reforzamiento es comprender:
- qué cambia al agregar Spring Security
- por qué las rutas dejan de estar abiertas por defecto
- cómo se configuran rutas públicas y protegidas
- cómo se aplican autenticación y autorización
- cómo Spring Security puede integrarse con distintos mecanismos

---

## Estructura del repositorio

### `biblioteca-base-api`
Backend base del reforzamiento.

Incluye:
- Spring Boot
- arquitectura en capas clásica
- H2 en memoria
- gestión de libros y préstamos
- Swagger UI
- reglas de negocio simples

### `biblioteca-web-basic-demo`
Cliente web simple para probar el backend en el escenario de seguridad básica.

### `biblioteca-web-jwt-demo`
Cliente web simple para probar el backend en el escenario de seguridad con JWT.

### `biblioteca-web-ldap-demo`
Cliente web simple para probar el backend en el escenario de seguridad con LDAP.

---

## Ramas del repositorio

### `main`
Contiene la base general del reforzamiento:
- proyecto backend funcional
- documentación
- demos web de apoyo

### `feature/security-basic`
Rama pensada para trabajar la implementación de Spring Security con autenticación básica.

### `feature/security-jwt`
Rama pensada para trabajar la implementación de autenticación con JWT.

### `feature/security-ldap`
Rama pensada para trabajar la implementación de autenticación con LDAP.

> Durante las sesiones se indicará en qué rama trabajar.

---

## Cómo descargar el material

```bash
git clone git@github.com:vision-st/REFORZAMIENTOS-BACKEND2.git
cd REFORZAMIENTOS-BACKEND2
```

---

## Cómo cambiar de rama

Ver ramas disponibles:

```bash
git branch -a
```

Cambiar a una rama específica:

```bash
git switch feature/security-basic
```

Ejemplos:

```bash
git switch feature/security-jwt
git switch feature/security-ldap
```

---

## Ejecución del backend base

Entrar al backend:

```bash
cd biblioteca-base-api
./mvnw spring-boot:run
```

Luego revisar:
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console`

---

## Recomendación de trabajo

Antes de comenzar con una rama específica, conviene:
1. revisar el backend base en `main`
2. entender la arquitectura del proyecto
3. probar algunos endpoints en Swagger
4. luego cambiar a la rama indicada para la actividad

---

## Objetivo pedagógico

Este repositorio no busca solo mostrar cómo escribir configuración de seguridad, sino comprender el fondo:
- qué se está protegiendo
- por qué se protege
- cómo cambia el comportamiento del backend
- qué diferencias existen entre basic auth, JWT y LDAP
