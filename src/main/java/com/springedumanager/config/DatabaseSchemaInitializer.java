package com.springedumanager.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatabaseSchemaInitializer implements ApplicationRunner {

    // Esta clase hace pequeños ajustes en la base de datos al arrancar la aplicacion.
    // La idea es evitar tener que corregir manualmente cambios simples del modelo.
    private final JdbcTemplate jdbcTemplate;

    public DatabaseSchemaInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        // Ejecutamos las tareas una por una para dejar la base preparada.
        agregarColumnaRutSiHaceFalta();
        completarRutVacios();
        crearIndiceUnicoRutSiHaceFalta();
        quitarAutoIncrementDeCursosSiHaceFalta();
        crearRestriccionCursoIdSiHaceFalta();
    }

    private void agregarColumnaRutSiHaceFalta() {
        // Si la columna rut todavia no existe, la agregamos.
        if (!existeColumna("estudiantes", "rut")) {
            jdbcTemplate.execute("ALTER TABLE estudiantes ADD COLUMN rut VARCHAR(12) NULL");
        }
    }

    private void completarRutVacios() {
        // Si ya habia estudiantes guardados antes del cambio, les generamos un rut simple.
        jdbcTemplate.execute("""
                UPDATE estudiantes
                SET rut = CONCAT(LPAD(id, 8, '0'), '-', MOD(id, 10))
                WHERE rut IS NULL OR rut = ''
                """);
    }

    private void crearIndiceUnicoRutSiHaceFalta() {
        // Con esto evitamos que dos estudiantes tengan el mismo rut.
        if (!existeIndiceUnicoEnColumna("estudiantes", "rut")) {
            jdbcTemplate.execute("CREATE UNIQUE INDEX uk_estudiantes_rut ON estudiantes (rut)");
        }
    }

    private void quitarAutoIncrementDeCursosSiHaceFalta() {
        // El id del curso ahora se escribe manualmente, por eso quitamos el auto_increment.
        String extra = jdbcTemplate.queryForObject("""
                SELECT extra
                FROM information_schema.columns
                WHERE table_schema = DATABASE()
                  AND table_name = 'cursos'
                  AND column_name = 'id'
                """, String.class);

        if (extra != null && extra.contains("auto_increment")) {
            // Antes de cambiar la columna, soltamos las llaves foraneas que dependen de ella.
            List<ForeignKeyInfo> llavesForaneas = obtenerLlavesForaneasDeCursos();

            for (ForeignKeyInfo llaveForanea : llavesForaneas) {
                jdbcTemplate.execute("ALTER TABLE " + llaveForanea.tabla()
                        + " DROP FOREIGN KEY " + llaveForanea.restriccion());
            }

            jdbcTemplate.execute("ALTER TABLE cursos MODIFY COLUMN id BIGINT NOT NULL");

            // Luego volvemos a crear esas relaciones para que la base siga consistente.
            for (ForeignKeyInfo llaveForanea : llavesForaneas) {
                jdbcTemplate.execute("ALTER TABLE " + llaveForanea.tabla()
                        + " ADD CONSTRAINT " + llaveForanea.restriccion()
                        + " FOREIGN KEY (" + llaveForanea.columna() + ") REFERENCES cursos(id)");
            }
        }
    }

    private void crearRestriccionCursoIdSiHaceFalta() {
        // Esta restriccion hace que el id del curso no pueda salir del rango de 1 a 9999.
        if (!existeRestriccion("cursos", "chk_cursos_id_4_digitos")) {
            jdbcTemplate.execute("""
                    ALTER TABLE cursos
                    ADD CONSTRAINT chk_cursos_id_4_digitos
                    CHECK (id BETWEEN 1 AND 9999)
                    """);
        }
    }

    private boolean existeColumna(String tabla, String columna) {
        // Este metodo sirve para consultar si una columna ya existe en una tabla.
        Integer total = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.columns
                WHERE table_schema = DATABASE()
                  AND table_name = ?
                  AND column_name = ?
                """, Integer.class, tabla, columna);

        return total != null && total > 0;
    }

    private boolean existeIndiceUnicoEnColumna(String tabla, String columna) {
        // Aqui revisamos si una columna ya tiene una restriccion de unicidad.
        Integer total = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.statistics
                WHERE table_schema = DATABASE()
                  AND table_name = ?
                  AND column_name = ?
                  AND non_unique = 0
                """, Integer.class, tabla, columna);

        return total != null && total > 0;
    }

    private boolean existeRestriccion(String tabla, String restriccion) {
        // Con esto evitamos crear dos veces la misma restriccion.
        Integer total = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.table_constraints
                WHERE table_schema = DATABASE()
                  AND table_name = ?
                  AND constraint_name = ?
                """, Integer.class, tabla, restriccion);

        return total != null && total > 0;
    }

    private List<ForeignKeyInfo> obtenerLlavesForaneasDeCursos() {
        // Este metodo busca todas las tablas que apuntan al id de cursos.
        return jdbcTemplate.query("""
                SELECT kcu.table_name, kcu.constraint_name, kcu.column_name
                FROM information_schema.key_column_usage kcu
                JOIN information_schema.table_constraints tc
                  ON tc.constraint_name = kcu.constraint_name
                 AND tc.table_name = kcu.table_name
                 AND tc.table_schema = kcu.table_schema
                WHERE kcu.table_schema = DATABASE()
                  AND kcu.referenced_table_name = 'cursos'
                  AND kcu.referenced_column_name = 'id'
                  AND tc.constraint_type = 'FOREIGN KEY'
                """, (rs, rowNum) -> new ForeignKeyInfo(
                rs.getString("table_name"),
                rs.getString("constraint_name"),
                rs.getString("column_name")
        ));
    }

    private record ForeignKeyInfo(String tabla, String restriccion, String columna) {
        // Este record guarda la informacion minima necesaria para reconstruir una llave foranea.
    }
}
