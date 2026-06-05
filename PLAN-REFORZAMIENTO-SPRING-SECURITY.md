# Plan de reforzamiento · Spring Security desde una API funcional

## Objetivo general

Tomar una aplicación backend ya funcional y usarla como base para introducir Spring Security de manera progresiva, explicando cada concepto desde el problema que resuelve.

## Punto de partida

Se entrega al estudiantado una API Spring Boot con:
- arquitectura en capas
- persistencia con H2
- endpoints funcionales
- reglas de negocio básicas
- cero seguridad aplicada inicialmente

La idea es evitar partir desde un proyecto vacío o desde teoría abstracta.

---

## Relato sugerido para iniciar la sesión

"Esta aplicación ya funciona. Tiene controladores, servicios, repositorios, base de datos y reglas de negocio. Pero ahora el equipo nos pide aplicar seguridad. No se trata solo de copiar dependencias: se trata de entender qué cambia en la aplicación y por qué cambia."

---

## Secuencia pedagógica recomendada

### Etapa 1 · Aplicación funcional sin seguridad

#### Objetivo
Que el grupo entienda bien la base antes de agregar Spring Security.

#### Mostrar
- capas de la aplicación
- endpoints disponibles
- prueba de operaciones normales
- datos en H2

#### Mensaje clave
La aplicación ya resuelve el problema de negocio. La seguridad viene después como una preocupación transversal.

---

### Etapa 2 · Agregar la dependencia de Spring Security

#### Objetivo
Provocar el efecto inicial de seguridad por defecto.

#### Qué hacer
Agregar `spring-boot-starter-security` y ejecutar.

#### Qué observar
- aparece login o autenticación por defecto
- rutas antes libres ahora quedan protegidas
- surge el usuario generado automáticamente

#### Conceptos a reforzar
- seguridad por defecto
- principio de secure by default
- filtro de seguridad

---

### Etapa 3 · Entender autenticación y autorización

#### Objetivo
Separar ambos conceptos con ejemplos simples.

#### Explicar
- autenticación = quién eres
- autorización = qué puedes hacer

#### Aplicación al caso
- libro público vs operación sensible
- crear, editar o eliminar como operaciones candidatas a protección

---

### Etapa 4 · Configurar `SecurityFilterChain`

#### Objetivo
Mostrar cómo Spring Security deja de ser “mágico” y pasa a ser configurable.

#### Qué hacer
- definir rutas públicas
- definir rutas autenticadas
- mantener una configuración mínima clara

#### Conceptos a reforzar
- request matchers
- reglas por endpoint
- orden e intención de la configuración

---

### Etapa 5 · Usuarios en memoria

#### Objetivo
Introducir una primera fuente de autenticación simple.

#### Qué hacer
- crear uno o dos usuarios en memoria
- asignar roles básicos

#### Conceptos a reforzar
- `UserDetails`
- `UserDetailsService`
- roles
- codificación de contraseñas

---

### Etapa 6 · Protección por roles

#### Objetivo
Diferenciar mejor entre autenticarse y tener permisos.

#### Ejemplo sugerido sobre la API
- `GET /api/books` público
- `POST /api/loans` autenticado
- `POST /api/books` solo admin
- `DELETE /api/books/{id}` solo admin

#### Conceptos a reforzar
- `hasRole`
- `authenticated`
- principio de menor privilegio

---

### Etapa 7 · Cerrar con reflexión arquitectónica

#### Objetivo
Conectar lo aprendido con escenarios reales.

#### Preguntas guía
- ¿Por qué la seguridad no debería quedar solo en el controlador?
- ¿Qué parte del sistema resuelve autenticación?
- ¿Qué parte resuelve autorización?
- ¿Cómo cambiaría esto si usáramos LDAP o JWT?

---

## Resultado esperado del reforzamiento

Al terminar, el estudiantado debería comprender:
- qué cambia al agregar Spring Security
- por qué las rutas dejan de ser accesibles
- cómo se define una política de acceso
- qué son usuarios, roles y contraseñas codificadas
- que la seguridad se integra sobre una aplicación ya existente

---

## Ventaja de este enfoque

Este reforzamiento evita el clásico problema de enseñar seguridad en un proyecto tan vacío que nadie entiende qué se está protegiendo.

Aquí sí hay algo real:
- negocio
- datos
- endpoints
- reglas
- capas

Y por eso la seguridad tiene contexto.
