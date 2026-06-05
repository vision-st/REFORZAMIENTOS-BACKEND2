# Guía práctica incremental · Reforzamiento de Spring Security

## Objetivo

Aplicar Spring Security sobre una API Spring Boot ya funcional, avanzando desde una seguridad muy básica hasta escenarios más cercanos a integraciones reales.

La idea pedagógica es simple:

> la aplicación ya resuelve el negocio; ahora toca protegerla entendiendo qué hace cada pieza de seguridad.

---

## Punto de partida

Proyecto base:
- `biblioteca-base-api`

Características iniciales:
- arquitectura en capas
- H2 en memoria
- endpoints funcionales
- validaciones
- reglas de negocio
- sin seguridad aplicada

---

## Etapa 0 · Explorar la aplicación sin seguridad

### Objetivo
Comprender qué hace la API antes de aplicar cualquier restricción.

### Qué revisar
- `controller`
- `service`
- `repository`
- `entity`
- `dto`
- `exception`

### Qué probar
- `GET /api/books`
- `GET /api/loans`
- `POST /api/loans`
- `POST /api/loans/{loanId}/return`

### Preguntas guía
- ¿Qué recursos existen?
- ¿Qué operaciones parecen más sensibles?
- ¿Qué endpoints convendría proteger primero?

---

## Etapa 1 · Agregar Spring Security y observar el comportamiento por defecto

### Objetivo
Entender el efecto inmediato de añadir la dependencia.

### Actividad
Agregar la dependencia:
- `spring-boot-starter-security`

### Qué observar
- las rutas dejan de estar accesibles libremente
- Spring Security protege todo por defecto
- aparece un usuario generado automáticamente

### Conceptos a reforzar
- secure by default
- autenticación por defecto
- cadena de filtros de seguridad

### Idea docente
No partir explicando teoría infinita. Primero provocar el efecto y luego explicarlo.

---

## Etapa 2 · Definir una configuración mínima con `SecurityFilterChain`

### Objetivo
Pasar del comportamiento automático a una configuración explícita.

### Actividad
Crear una clase `SecurityConfig` con un `SecurityFilterChain` mínimo.

### Meta sugerida
- permitir `GET /api/books`
- proteger el resto

### Conceptos a reforzar
- `HttpSecurity`
- `authorizeHttpRequests`
- `requestMatchers`
- `authenticated`
- `permitAll`

---

## Etapa 3 · Entender autenticación vs autorización

### Objetivo
Separar dos ideas que siempre se mezclan.

### Explicar
- autenticación: quién eres
- autorización: qué puedes hacer

### Aplicación al caso
- consultar libros puede ser público
- crear libros puede requerir rol administrador
- registrar préstamos puede requerir usuario autenticado

---

## Etapa 4 · Implementar autenticación básica en memoria

### Objetivo
Introducir usuarios simples sin depender aún de JWT o LDAP.

### Actividad
Crear usuarios en memoria, por ejemplo:
- `lector1`
- `admin1`

### Conceptos a reforzar
- `UserDetails`
- `UserDetailsService`
- `PasswordEncoder`
- roles (`USER`, `ADMIN`)

### Meta sugerida
- `GET /api/books` → público
- `POST /api/loans` → autenticado
- `POST /api/books` → admin
- `DELETE /api/books/{id}` → admin

---

## Etapa 5 · Endurecer reglas por endpoint

### Objetivo
Mostrar que no toda seguridad se resuelve con “todo autenticado”.

### Actividad
Diseñar reglas más finas por recurso.

### Ejemplo
- lectura pública
- operaciones de negocio para usuarios autenticados
- administración para rol `ADMIN`

### Conceptos a reforzar
- granularidad de acceso
- principio de menor privilegio
- legibilidad de configuración

---

## Etapa 6 · Abrir la conversación hacia otros mecanismos

### Objetivo
Conectar la seguridad básica con escenarios más reales.

### Explicar
Una vez entendido el fondo, Spring Security puede integrarse con otros mecanismos:
- usuarios en memoria
- JWT
- LDAP

### Mensaje clave
La protección de rutas sigue siendo responsabilidad de Spring Security, aunque cambie la fuente o estrategia de autenticación.

---

## Ramas sugeridas del repo

### `feature/security-basic`
Implementación de Spring Security con autenticación básica en memoria.

### `feature/security-jwt`
Implementación con login y Bearer token JWT.

### `feature/security-ldap`
Implementación con autenticación delegada a LDAP.

---

## Resultado de aprendizaje esperado

Al finalizar el reforzamiento, el estudiantado debería poder explicar:
- qué cambia al agregar Spring Security
- por qué una API funcional puede dejar de responder libremente
- cómo se diseñan rutas públicas y protegidas
- cómo se diferencian autenticación y autorización
- cómo Spring Security puede trabajar con distintos mecanismos

---

## Recomendación metodológica

No intentes enseñar JWT o LDAP antes de que el grupo comprenda bien:
- el bloqueo por defecto
- la configuración mínima
- los usuarios básicos
- los roles

Primero el fundamento. Después el mecanismo. Esa secuencia ahorra confusión y evita el clásico curso donde todos copian código y nadie entiende el filtro.