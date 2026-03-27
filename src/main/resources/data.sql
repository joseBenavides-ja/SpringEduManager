-- Primero corregimos algunos datos que ya podian existir en la base.
-- Esto nos sirve para dejar los rut con un formato mas realista
-- y para normalizar los nombres de evaluaciones antiguas.
UPDATE estudiantes
SET rut = '18234567-4'
WHERE correo = 'ana.lopez@example.com';

UPDATE estudiantes
SET rut = '19123456-8'
WHERE correo = 'bruno.martinez@example.com';

UPDATE estudiantes
SET rut = '20345678-5'
WHERE correo = 'camila.rojas@example.com';

UPDATE estudiantes
SET rut = '17456789-6'
WHERE correo = 'diego.perez@example.com';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Prueba Java 1'
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Java Basico';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Entrega Frontend'
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Desarrollo Web';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Proyecto Spring'
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Spring Boot';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Tarea SQL'
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Bases de Datos';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Proyecto Spring'
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Spring Boot';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Entrega Frontend'
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Desarrollo Web';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Prueba Java 1'
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Java Basico';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Tarea SQL'
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Bases de Datos';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Proyecto Spring'
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Spring Boot';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Prueba Java 1'
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Java Basico';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Tarea SQL'
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Bases de Datos';

UPDATE evaluaciones ev
JOIN estudiantes e ON e.id = ev.estudiante_id
JOIN cursos c ON c.id = ev.curso_id
SET ev.titulo = 'Entrega Frontend'
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Desarrollo Web';

-- Aqui insertamos los cursos base del sistema.
INSERT INTO cursos (id, nombre, descripcion)
SELECT 1001, 'Java Basico', 'Curso introductorio de programacion orientada a objetos en Java'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM cursos WHERE nombre = 'Java Basico'
);

INSERT INTO cursos (id, nombre, descripcion)
SELECT 1002, 'Spring Boot', 'Curso para crear aplicaciones web con Spring Boot'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM cursos WHERE nombre = 'Spring Boot'
);

INSERT INTO cursos (id, nombre, descripcion)
SELECT 1003, 'Bases de Datos', 'Curso de modelado relacional y consultas SQL'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM cursos WHERE nombre = 'Bases de Datos'
);

INSERT INTO cursos (id, nombre, descripcion)
SELECT 1004, 'Desarrollo Web', 'Curso de HTML, CSS y conceptos basicos de interfaces web'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM cursos WHERE nombre = 'Desarrollo Web'
);

-- Aqui agregamos estudiantes de ejemplo con rut.
INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Ana', 'Lopez', 'ana.lopez@example.com', '11111111-1'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'ana.lopez@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Bruno', 'Martinez', 'bruno.martinez@example.com', '22222222-2'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'bruno.martinez@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Camila', 'Rojas', 'camila.rojas@example.com', '33333333-3'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'camila.rojas@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Diego', 'Perez', 'diego.perez@example.com', '44444444-4'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'diego.perez@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Valentina', 'Soto', 'valentina.soto@example.com', '19543210-6'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'valentina.soto@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Matias', 'Contreras', 'matias.contreras@example.com', '18456789-4'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'matias.contreras@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Fernanda', 'Araya', 'fernanda.araya@example.com', '20123456-7'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'fernanda.araya@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Sebastian', 'Munoz', 'sebastian.munoz@example.com', '17654321-2'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'sebastian.munoz@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Catalina', 'Herrera', 'catalina.herrera@example.com', '21234567-8'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'catalina.herrera@example.com'
);

INSERT INTO estudiantes (nombre, apellido, correo, rut)
SELECT 'Benjamin', 'Navarro', 'benjamin.navarro@example.com', '16876543-5'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM estudiantes WHERE correo = 'benjamin.navarro@example.com'
);

-- En esta parte relacionamos cada estudiante con los cursos donde esta inscrito.
INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'ana.lopez@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'ana.lopez@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'bruno.martinez@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'bruno.martinez@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'camila.rojas@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'camila.rojas@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'diego.perez@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'diego.perez@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

INSERT INTO estudiantes_cursos (estudiante_id, curso_id)
SELECT e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM estudiantes_cursos ec
      WHERE ec.estudiante_id = e.id AND ec.curso_id = c.id
  );

-- Finalmente cargamos las evaluaciones.
-- Cada fila representa el resultado de un alumno en una evaluacion de un curso.
INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Prueba Java 1', '2026-03-10', 6.2, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'ana.lopez@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Prueba Java 1'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Proyecto Spring', '2026-03-18', 6.8, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'ana.lopez@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Proyecto Spring'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Control Java', '2026-03-12', 5.9, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'bruno.martinez@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Control Java'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Tarea SQL', '2026-03-20', 6.1, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'bruno.martinez@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Tarea SQL'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Laboratorio Spring', '2026-03-22', 6.5, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'camila.rojas@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Laboratorio Spring'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Maqueta Web', '2026-03-24', 6.0, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'camila.rojas@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Maqueta Web'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Consulta SQL', '2026-03-16', 5.7, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'diego.perez@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Consulta SQL'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Entrega Frontend', '2026-03-25', 6.4, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'diego.perez@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Entrega Frontend'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Prueba Java 1', '2026-03-26', 5.8, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Prueba Java 1'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Entrega Frontend', '2026-03-27', 6.3, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'valentina.soto@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Entrega Frontend'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Proyecto Spring', '2026-03-28', 6.7, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Proyecto Spring'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Tarea SQL', '2026-03-28', 5.9, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'matias.contreras@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Tarea SQL'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Proyecto Spring', '2026-03-29', 6.1, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Proyecto Spring'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Entrega Frontend', '2026-03-29', 6.0, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'fernanda.araya@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Entrega Frontend'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Prueba Java 1', '2026-03-30', 5.6, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Prueba Java 1'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Tarea SQL', '2026-03-30', 6.4, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'sebastian.munoz@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Tarea SQL'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Proyecto Spring', '2026-03-31', 6.6, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Spring Boot'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Proyecto Spring'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Prueba Java 1', '2026-03-31', 6.2, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'catalina.herrera@example.com'
  AND c.nombre = 'Java Basico'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Prueba Java 1'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Tarea SQL', '2026-04-01', 5.5, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Bases de Datos'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Tarea SQL'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );

INSERT INTO evaluaciones (titulo, fecha, nota, estudiante_id, curso_id)
SELECT 'Entrega Frontend', '2026-04-01', 6.1, e.id, c.id
FROM estudiantes e, cursos c
WHERE e.correo = 'benjamin.navarro@example.com'
  AND c.nombre = 'Desarrollo Web'
  AND NOT EXISTS (
      SELECT 1
      FROM evaluaciones ev
      WHERE ev.titulo = 'Entrega Frontend'
        AND ev.estudiante_id = e.id
        AND ev.curso_id = c.id
  );
