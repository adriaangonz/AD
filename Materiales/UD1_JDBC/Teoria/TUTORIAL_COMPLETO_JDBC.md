# Guía Maestra y Tutorial de Estudio: Unidad 1 — JDBC (2º DAM)

> Esta guía está diseñada a partir de los apuntes, ejercicios y recursos reales de tu curso en **Educantabria** (guardados en `/home/adrian/AD/`).  
> **Objetivo:** que entiendas *qué* hay que saber hacer, *cómo* pensar el código aunque no te lo sepas de memoria, y *cómo* trabajar con **SQLite, MySQL y PostgreSQL** sin hacerte un lío.

---

## 1. Mapa de tus archivos en `~/AD` (Por dónde empezar)

Tienes todo organizado en tres carpetas:

- **`~/AD/Teoria/`** — Los 5 PDFs de teoría:
  1. `Unidad1_Tres_Gestores.pdf` → **LÉELO EL PRIMERO.** Explica por qué SQLite, MySQL y PostgreSQL son casi iguales en Java y qué 4 cosas cambian.
  2. `UNIDAD1_ResultSet.pdf` → Cómo leer consultas (`ResultSet`), modificar filas sin SQL (`CONCUR_UPDATABLE`), transacciones (`commit`/`rollback`) y metadatos.
  3. `UNIDAD1_Scripts.pdf` → Control de errores (`SQLException`), scripts, lotes (`Batch`), `record` de Java, procedimientos almacenados y `CallableStatement`.
  4. `UNIDAD1_SQL_lite.pdf` y `UNIDAD1_SQL_lite_2.pdf` → Detalles prácticos con SQLite.
- **`~/AD/Recursos/`** — Scripts `.sql`, `bbdd_teoria.pdf`, proyectos de ejemplo (`conexion-sqlite-probada`, `guion_BD`, `ejercicio_veterinaria` y su solución `PracticaVeterinaria_solucion.pdf` para consultar cuando te atasques).
- **`~/AD/Ejercicios/`** — Tus hojas de práctica (ordenadas abajo de más fácil a más completa).

---

## 2. El secreto para NO liarte con los 3 gestores de BD

Tu miedo normal es: *"tengo SQLite, MySQL y PostgreSQL, ¿tengo que aprenderme 3 formas distintas de programar?"*.  
**NO.** La arquitectura de **JDBC** existe precisamente para que **tu código Java sea el mismo**.

```
Tu programa Java (Main / DAO)
        │
        ▼  (Siempre igual: Connection, PreparedStatement, ResultSet, SQLException)
    API JDBC (java.sql.*)
        │
        ├──▶ Driver sqlite-jdbc     ──▶ Fichero .db (embebido, sin servidor)
        ├──▶ Driver mysql-connector ──▶ Servidor MySQL/MariaDB (puerto 3306)
        └──▶ Driver postgresql      ──▶ Servidor PostgreSQL (puerto 5432)
```

### Lo que es 100% IGUAL en los tres (el 90% del examen)
- `DriverManager.getConnection(...)`
- `try (Connection con = ...; PreparedStatement ps = ...)`
- `ps.setString(1, ...)`, `ps.setInt(1, ...)`, `ps.setNull(1, Types.INTEGER)`
- `ps.executeQuery()` para `SELECT` y `ps.executeUpdate()` para `INSERT`/`UPDATE`/`DELETE`
- `while (rs.next()) { rs.getInt("col"); rs.getString("col"); }`
- Transacciones: `con.setAutoCommit(false)`, `con.commit()`, `con.rollback()`
- Los índices en `?` y en `ResultSet` **siempre empiezan en 1** (¡no en 0!).

### Las ÚNICAS 5 diferencias que debes tener en una chuleta mental

| Qué cambia | SQLite | MySQL / MariaDB | PostgreSQL |
| :--- | :--- | :--- | :--- |
| **Dónde vive la BD** | Un fichero `archivo.db` en tu carpeta | Proceso servidor (`:3306`) | Proceso servidor (`:5432`) |
| **Dependencia `pom.xml`** | `org.xerial:sqlite-jdbc` | `com.mysql:mysql-connector-j` | `org.postgresql:postgresql` |
| **URL JDBC** | `jdbc:sqlite:ruta/bd.db` | `jdbc:mysql://localhost:3306/bd` | `jdbc:postgresql://localhost:5432/bd` |
| **Usuario / Contraseña** | No usa (se omiten o se ignoran) | Sí (`root`, o el usuario del script) | Sí (`postgres`, o el usuario creado) |
| **Claves ajenas (FK)** | **Desactivadas por defecto**: hay que ejecutar `PRAGMA foreign_keys = ON` en cada conexión | Activas siempre (motor `InnoDB`) | Activas siempre |
| **Autonumérico en SQL** | `INTEGER PRIMARY KEY` | `INT AUTO_INCREMENT PRIMARY KEY` | `SERIAL PRIMARY KEY` |
| **Fecha de hoy en SQL** | `date('now')` | `CURDATE()` | `CURRENT_DATE` |
| **Procedimientos almacenados** | **NO tiene** (la lógica va en Java) | Sí (`CREATE PROCEDURE`) | Sí (`CREATE FUNCTION` y `PROCEDURE`) |
| **Detectar error duplicado/FK** | `getSQLState()` o mensaje | `getSQLState()` empieza por `"23"` (o `getErrorCode() == 1062`) | `getSQLState()` (`23505` duplicado, `23503` FK, `23514` check). `getErrorCode()` es siempre `0` |

> **Regla mental:** Si sabes programar JDBC en UNO, sabes en los TRES. Solo cambias la dependencia del `pom.xml`, los datos de conexión (`db.properties`) y adaptas el script `.sql` si creas tablas.

---

## 3. Qué tienes que saber hacer SÍ O SÍ (El esqueleto del código)

Si te sientas delante de un ejercicio en blanco y no sabes por dónde empezar, recuerda que **todo programa JDBC tiene exactamente las mismas 4 piezas**:

1. **Modelo** (opcional pero recomendado): una clase o `record` por cada tabla (ej. `Pelicula`, `Mascota`, `Personaje`).
2. **Conexión** (`ConexionBD.java` + `db.properties`): un método estático `getConexion()` que lee `db.properties` y devuelve un `Connection`.
3. **DAO** (`PeliculaDAO.java`, `ClinicaDAO.java`...): la clase donde están todos los métodos que hablan con la BD (`listar()`, `insertar(...)`, `eliminar(...)`).
4. **Main**: el `Scanner` y el menú (`switch`) que pide datos al usuario y llama al DAO.

### Patrón A: Abrir conexión sin ensuciar el código
Guarda los datos en `src/main/resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/bd_ad_01
db.user=root
db.password=1234
```
Y en `ConexionBD.java` cargas ese fichero con `Properties` y llamas a `DriverManager.getConnection(url, user, pass)`.
*(Truco: si usas SQLite, dentro de `getConexion()` ejecutas `PRAGMA foreign_keys = ON` una sola vez al abrirla y ya nunca se te olvida).*

### Patrón B: Hacer una consulta (`SELECT`)
Siempre igual:
1. Escribe el SQL con `?` donde vayan datos del usuario.
2. Abre `Connection` y `PreparedStatement` en un `try (...)`.
3. Rellena los `?` con `ps.set...`.
4. Ejecuta `ResultSet rs = ps.executeQuery()`.
5. Recorre con `while (rs.next())` (si esperas varias filas) o `if (rs.next())` (si esperas 0 o 1 fila, ej. buscar por ID).

```java
String sql = "SELECT id, title, release_year FROM movies WHERE release_year > ?";
try (Connection con = ConexionBD.getConexion();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ps.setInt(1, anioMinimo);
    try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            int id = rs.getInt("id");
            String titulo = rs.getString("title");
            int anio = rs.getInt("release_year");
            // Si una columna int puede ser NULL en la BD:
            // int mins = rs.getInt("minutes_in_movie");
            // if (rs.wasNull()) { ... }
        }
    }
}
```

### Patrón C: Insertar, modificar o borrar (`INSERT` / `UPDATE` / `DELETE`)
No devuelve filas, devuelve **cuántas filas han cambiado** (`int`):
```java
String sql = "DELETE FROM acts WHERE character_id = ? AND movie_id = ?";
try (Connection con = ConexionBD.getConexion();
     PreparedStatement ps = con.prepareStatement(sql)) {
    ps.setInt(1, idPersonaje);
    ps.setInt(2, idPelicula);
    int filas = ps.executeUpdate();
    if (filas == 0) {
        System.out.println("No existía esa actuación.");
    }
}
```
- **¿Y si necesito el ID autoincremental que acaba de generar la BD?**  
  Al crear el `PreparedStatement` pasas `Statement.RETURN_GENERATED_KEYS` y luego llamas a `ps.getGeneratedKeys()` (que devuelve un `ResultSet` con el nuevo ID en la columna `1`).

### Patrón D: Controlar errores sin que el programa explote
Cuando violas una `PRIMARY KEY`, `UNIQUE`, `FOREIGN KEY` o `CHECK`, la BD lanza `SQLException`.  
En lugar de mirar el texto del mensaje (que cambia por idioma y gestor), mira `e.getSQLState()`:
- En el estándar SQL, cualquier error que empiece por **`"23"`** es una **violación de integridad**:
  - `23505` (PostgreSQL) / `23000` (MySQL): clave duplicada (`PRIMARY KEY` o `UNIQUE`).
  - `23503` (PostgreSQL): clave ajena (`FOREIGN KEY`) inexistente.
  - `23514` (PostgreSQL) / `45000` (error personalizado con `SIGNAL` en MySQL): `CHECK` o validación incumplida.

### Patrón E: Transacciones (Varias operaciones: todas o ninguna)
Siempre que una operación toque **2 o más sentencias** que deben ir juntas (ej. prestar libro = `INSERT prestamos` + `UPDATE libros` + `UPDATE socios`):
```java
con.setAutoCommit(false); // 1. Empieza transacción
try {
    // 2. Ejecutas tus PreparedStatement usando LA MISMA 'con'
    con.commit();         // 3. Si todo fue bien, confirmas
} catch (SQLException e) {
    con.rollback();       // 4. Si algo falló, deshaces TODO
    throw e;
} finally {
    con.setAutoCommit(true); // 5. Restauras el modo normal
}
```
> **Ojo con PostgreSQL:** Si una sentencia falla dentro de una transacción, PostgreSQL aborta toda la transacción hasta que hagas `rollback()`. Por eso hacer `rollback()` en el `catch` es obligatorio siempre.

### Patrón F: `ResultSet` actualizable y Metadatos (Teoría de `UNIDAD1_ResultSet.pdf`)
- **ResultSet actualizable:** Si creas el statement con `(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE)` y haces un `SELECT` de **una sola tabla incluyendo su `PRIMARY KEY`**, puedes:
  - Borrar la fila actual: `rs.deleteRow()`
  - Modificar la fila actual: `rs.updateString("col", "valor"); rs.updateRow();`
  - Insertar una fila: `rs.moveToInsertRow(); rs.update...; rs.insertRow(); rs.moveToCurrentRow();`
- **Metadatos:**
  - `DatabaseMetaData dbmd = con.getMetaData();` → saber nombre del SGBD, tablas (`getTables`), columnas (`getColumns`).
  - `ResultSetMetaData rmd = rs.getMetaData();` → saber cuántas columnas devolvió una consulta (`getColumnCount()`) y cómo se llaman (`getColumnName(i)`).

---

## 4. Procedimientos y Funciones almacenadas (¡Fuera dudas!)

Aquí es donde suele haber más confusión. Vamos a separarlo en 2 mundos: **qué pasa en la BD** y **qué pasa en Java**.

### ¿Qué diferencia hay entre Procedimiento y Función?
- **Procedimiento (`CREATE PROCEDURE`):** Es como un método `void` (aunque puede devolver valores a través de parámetros `OUT` o `INOUT`). Puede hacer `INSERT`, `UPDATE`, `DELETE`, transacciones... Se ejecuta con `CALL`.
- **Función (`CREATE FUNCTION`):** Devuelve **un único valor** con `RETURN` (ej. un número, una edad, un total). Se puede usar dentro de un `SELECT` (ej. `SELECT nombre, edad_mascota(fecha_nacimiento) FROM mascotas`).

### ¿Dónde se crean?
**Se crean en la Base de Datos** (ejecutando el script `.sql` en MySQL Workbench, pgAdmin, `mysql` o `psql`), **NO en Java**.  
*(En Java normalmente NO creas el procedimiento: solo lo llamas. Cuando tu profesora dice "crear la función en Java" o "implementarla en Java", suele referirse a: o bien el caso de **SQLite**, que NO tiene procedimientos almacenados y entonces esa lógica la escribes como un método Java normal en tu DAO; o bien a crear el **método Java** que llama al procedimiento de la BD).*

### ¿Cómo se llaman desde Java? (`CallableStatement`)

#### Caso 1: Procedimiento solo con parámetros `IN` (entrada)
```java
try (CallableStatement cs = con.prepareCall("{call pedir_cita(?, ?, ?, ?)}")) {
    cs.setInt(1, idMascota);
    cs.setInt(2, idVet);
    cs.setTimestamp(3, fechaHora);
    cs.setString(4, "CONSULTA");
    cs.execute();
}
```
Si el procedimiento en MySQL lanza un `SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = '...'`, aquí en Java saltará una `SQLException` cuyo `e.getSQLState()` será `"45000"` y `e.getMessage()` tendrá ese texto.

#### Caso 2: Procedimiento con parámetros `OUT` (salida) o `INOUT`
Regla de 3 pasos: **1) Registrar `OUT` antes** → **2) `execute()`** → **3) Leer `getXxx()` después**.
```java
// Ejemplo: ficha_mascota(IN p_mascota, OUT p_nombre_dueno, OUT p_num_citas)
try (CallableStatement cs = con.prepareCall("{call ficha_mascota(?, ?, ?)}")) {
    cs.setInt(1, idMascota);                         // IN
    cs.registerOutParameter(2, Types.VARCHAR);       // OUT (se registra tipo SQL)
    cs.registerOutParameter(3, Types.INTEGER);       // OUT
    cs.execute();
    String dueno = cs.getString(2);                  // Leer OUT
    int totalCitas = cs.getInt(3);                   // Leer OUT
}
```
*(Si un parámetro es `INOUT`, haces `cs.set...` Y ADEMÁS `cs.registerOutParameter(...)` en la misma posición antes de `execute()`).*

#### Caso 3: Llamar a una Función almacenada desde Java
Tienes **dos formas**:
1. **Con `CallableStatement`** (el retorno es el primer `?`, posición `1`):
   ```java
   try (CallableStatement cs = con.prepareCall("{? = call citas_pendientes(?)}")) {
       cs.registerOutParameter(1, Types.INTEGER);
       cs.setInt(2, idMascota);
       cs.execute();
       int pendientes = cs.getInt(1);
   }
   ```
2. **Con `PreparedStatement` dentro de un `SELECT`** (muy común en PostgreSQL y también válido en MySQL):
   ```java
   try (PreparedStatement ps = con.prepareStatement("SELECT citas_pendientes(?)")) {
       ps.setInt(1, idMascota);
       try (ResultSet rs = ps.executeQuery()) {
           if (rs.next()) {
               int pendientes = rs.getInt(1);
           }
       }
   }
   ```

---

## 5. Cómo escribir el código si te quedas en blanco (Método de 5 pasos)

Cuando leas un enunciado en un ejercicio o en el examen, **no empieces a escribir código Java a lo loco**. Haz siempre este orden:

1. **Paso 1 — Prepara y prueba la BD primero:**  
   Ejecuta el `.sql` en tu herramienta (DB Browser / MySQL / pgAdmin / `psql`). Mira qué tablas hay, sus columnas exactas, sus `PRIMARY KEY`, `UNIQUE`, `FOREIGN KEY` y `CHECK`.
2. **Paso 2 — Escribe y prueba el SQL fuera de Java:**  
   ¿Te piden *"los cursos sin alumnos"*? Primero escribe el `SELECT` en el cliente SQL hasta que devuelva exactamente lo que quieres. Si el SQL está bien, pasarlo a Java es mecánico.
3. **Paso 3 — Monta la conexión y verifica con una consulta real:**  
   Crea `db.properties` + `ConexionBD`. Haz un `SELECT COUNT(*)` en `Main` para asegurarte de que conectas a la BD correcta.
4. **Paso 4 — Crea el método en el DAO siguiendo la plantilla:**  
   - ¿Devuelve datos? → `executeQuery()` + `while (rs.next())`.
   - ¿Cambia datos? → `executeUpdate()`.
   - ¿Toca varias tablas a la vez? → `setAutoCommit(false)` + `commit()` / `rollback()`.
   - ¿Llama a un procedimiento? → `prepareCall("{call ...}")`.
5. **Paso 5 — Conéctalo al menú en `Main` y prueba los casos de error:**  
   Prueba meter texto donde pide número, IDs que no existen, registros duplicados... y captura `SQLException` para mostrar un mensaje limpio al usuario sin cerrar el programa.

---

## 6. Plan de estudio y orden recomendado de tus ejercicios

Para aprender de verdad (y llegar sobrado al examen), sigue este orden progresivo:

1. **Nivel 1 — Calentamiento CRUD (MySQL):**  
   [`enunciado_00.pdf`](file:///home/adrian/AD/Ejercicios/enunciado_00/enunciado_00.pdf) (Gestión de películas).  
   *Qué entrenas:* `db.properties`, `Conexion`, `Pelicula`, `PeliculaDAO` (Listar, Agregar, Actualizar, Eliminar) y menú con `Scanner`.
2. **Nivel 2 — SQLite y diferencias de gestor:**  
   [`SQLite_biblioteca.pdf`](file:///home/adrian/AD/Ejercicios/SQLite/SQLite_biblioteca.pdf) + proyecto [`conexion-sqlite-probada`](file:///home/adrian/AD/Recursos/conexion-sqlite-probada/conexion-sqlite-probada).  
   *Qué entrenas:* `PRAGMA foreign_keys = ON`, por qué `Statement` es inseguro frente a `PreparedStatement`, y transacciones en SQLite.
3. **Nivel 3 — Consultas SQL más ricas (`JOIN`, `GROUP BY`, `LEFT JOIN`):**  
   [`AD_Hoja_1-04.pdf`](file:///home/adrian/AD/Ejercicios/BD_cursos/AD_Hoja_1-04.pdf) (Base de datos `cursos`) y [`AD_Hoja_1-02_consultas_alum.pdf`](file:///home/adrian/AD/Ejercicios/ejercicio02/ejercicio02/AD_Hoja_1-02_consultas_alum.pdf) (`preguntastest`).  
   *Qué entrenas:* `SELECT` complejos, `MD5(?)`, `getGeneratedKeys()`, transacciones en un test real.
4. **Nivel 4 — Procedimientos, Funciones, `OUT`/`INOUT` y Lotes (MySQL):**  
   [`AD_Hoja_1-03_veterinaria.pdf`](file:///home/adrian/AD/Recursos/ejercicio_veterinaria/ejercicio_veterinaria/AD_Hoja_1-03_veterinaria.pdf).  
   *Qué entrenas:* Escribir procedimientos/funciones en SQL y llamarlos con `CallableStatement` desde Java. *(Tienes `PracticaVeterinaria_solucion.pdf` en `Recursos/` SOLO para comprobar si vas bien tras intentarlo).*
5. **Nivel 5 — PostgreSQL y control estricto de errores (Nivel Examen):**  
   [`AD_Hoja_1-04_heroes.pdf`](file:///home/adrian/AD/Ejercicios/PostgreSQL/heroes_postgres/AD_Hoja_1-04_heroes.pdf).  
   *Qué entrenas:* `PostgreSQL`, listas en memoria para validar sin consultar cada vez, `setNull()`, `wasNull()`, y captura de `getSQLState()` (`23505`, `23503`, `23514`).

---

## 7. Cómo estudiar para el examen (Checklist final)

Antes del examen, asegúrate de poder hacer **sin mirar apuntes** estas 6 cosas:
- [ ] Configurar `pom.xml` con el driver correcto y leer `db.properties`.
- [ ] Escribir un `SELECT` con `PreparedStatement` + `?` y recorrer el `ResultSet` manejando `NULL` (`wasNull()`).
- [ ] Hacer `INSERT` / `UPDATE` / `DELETE` con `executeUpdate()` (comprobando si devolvió `0` filas) y recuperar un ID con `getGeneratedKeys()`.
- [ ] Escribir el bloque `setAutoCommit(false)` / `commit()` / `rollback()` / `setAutoCommit(true)` en un `try-catch-finally`.
- [ ] Capturar `SQLException` y distinguir por `getSQLState()` un duplicado (`23505`/`23000`) o un error personalizado (`45000`).
- [ ] Llamar con `CallableStatement` a un procedimiento con parámetros `IN` y `OUT`, y a una función.
