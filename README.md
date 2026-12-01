# BlogOnline

API REST desarrollada con Java y Spring Boot para la gestión de un blog. Permite administrar usuarios, roles, permisos, autores y publicaciones, incorporando autenticación y autorización mediante Spring Security y JSON Web Tokens (JWT).

Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web: desarrollo de endpoints REST.
- Spring Data JPA: persistencia y acceso a datos.
- Spring Security: autenticación y autorización.
- JWT (JSON Web Token): gestión de autenticación mediante tokens.
- MySQL: base de datos relacional.
- Hibernate: ORM para el mapeo de entidades.
- Jakarta Validation: validación de datos.
- Lombok: reducción de código repetitivo.
- Maven: gestión de dependencias y construcción del proyecto.
- Postman: pruebas de endpoints.

Funcionalidades

Gestión de usuarios
- Registro y administración de usuarios.
- Consulta, modificación y eliminación de usuarios.
- Asignación de roles y permisos.

Gestión de autores
- Creación y administración de autores.
- Consulta, modificación y eliminación de autores.
- Relación entre autores y publicaciones.

Gestión de publicaciones
- Creación de publicaciones.
- Consulta de publicaciones.
- Modificación y eliminación de publicaciones.
- Asociación de publicaciones con sus respectivos autores.

Seguridad y autenticación
- Autenticación mediante Spring Security.
- Inicio de sesión mediante credenciales.
- Generación y validación de tokens JWT.
- Control de acceso basado en roles y permisos.

Modelo de relaciones

El proyecto contempla una relación entre autores y publicaciones:

- Un autor puede tener múltiples publicaciones.
- Cada publicación pertenece a un autor.

Esta relación se implementa mediante las anotaciones `@OneToMany` y `@ManyToOne` de JPA.
