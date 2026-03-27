# SpringEduManager

Proyecto academico desarrollado con Java 21, Spring Boot, Thymeleaf, Spring Data JPA, Spring Security y MySQL.

## Descripcion

SpringEduManager es una aplicacion web tipo MVC pensada para administrar:

- estudiantes
- cursos
- evaluaciones

El proyecto permite registrar informacion, relacionar estudiantes con cursos y mostrar evaluaciones de forma agrupada para que sea mas facil entender los resultados.

## Tecnologias usadas

- Java 21
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA
- Spring Security
- MySQL
- Maven

## Funcionalidades principales

- Login basico con Spring Security
- CRUD de estudiantes
- CRUD de cursos
- CRUD de evaluaciones
- Busqueda por rut de estudiante
- Busqueda por id de curso
- Busqueda por id de evaluacion
- Vista de detalle para estudiantes, cursos y evaluaciones
- Datos demo cargados automaticamente al iniciar

## Base de datos

Configuracion usada en `application.properties`:

- Base de datos: `springedumanager`
- Usuario: `springuser`
- Password: `123456`

## Como ejecutar el proyecto

1. Tener MySQL levantado en `localhost:3306`
2. Tener creada la base de datos `springedumanager`
3. Abrir una terminal en la carpeta del proyecto
4. Ejecutar:

```powershell
mvn spring-boot:run
```

Luego abrir:

```text
http://localhost:8080/login
```

Usuario de prueba:

- usuario: `admin`
- password: `admin123`

## Como ejecutar los tests

```powershell
mvn test
```

## Estructura general

- `controller`: recibe las peticiones web
- `service`: contiene la logica principal
- `repository`: consulta la base de datos
- `entity`: representa las tablas
- `templates`: contiene las vistas Thymeleaf
- `data.sql`: carga datos de ejemplo

## Nota

En este proyecto se cumple con lo solicitado en la consigna principal: desarrollar una aplicacion web academica con Spring Boot, MVC, Thymeleaf, JPA y MySQL para gestionar estudiantes, cursos y evaluaciones de forma integrada.
