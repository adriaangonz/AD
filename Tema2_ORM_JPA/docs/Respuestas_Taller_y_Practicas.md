# Respuestas a las Cuestiones del Taller y Prácticas (UD2 - ORM / JPA / Hibernate)

Este documento recopila las respuestas razonadas a todas las preguntas (`P1`–`P15`) del **Taller de Hibernate (JPA)**, así como el análisis de los experimentos y las sentencias `CREATE TABLE` generadas en las prácticas de la Unidad 2.

---

## 1. Taller Hibernate (`TiendaJPA-completo`)

### Parte 1: Montaje, `EntityManager` y `create` vs `update`
- **P1–P3 (JDBC vs Hibernate/JPA):**
  Con JDBC tendríamos que abrir la conexión manualmente, escribir el `INSERT INTO productos (...) VALUES (?, ?, ?, ?)`, copiar cada atributo al `PreparedStatement`, ejecutar `executeUpdate()` y recuperar el `id` autogenerado con `getGeneratedKeys()`. Con JPA/Hibernate solo creamos el objeto Java y llamamos a `em.persist(p)` dentro de una transacción; Hibernate genera el SQL, asigna los parámetros y rellena el `id` automáticamente.
- **P4 (`create` vs `update`):**
  - `hibernate.hbm2ddl.auto = create`: al iniciar la `EntityManagerFactory`, Hibernate lanza `DROP TABLE IF EXISTS productos` y vuelve a ejecutar `CREATE TABLE productos (...)`. Por eso, al reejecutar `Parte1Insertar`, la tabla siempre vuelve a empezar de cero con solo 3 filas.
  - `hibernate.hbm2ddl.auto = update`: no borra ni vacía la tabla existente; solo crea tablas o añade columnas nuevas si faltan. Por eso, al ejecutar `Parte1Insertar` dos veces más, las inserciones se acumulan (productos repetidos con nuevos `id`).
- **P5 (Entorno de producción):**
  Nunca debe usarse `create` ni `create-drop` en producción (borraría los datos reales). En producción se usa `validate` (comprueba que el esquema de la BD coincide con las entidades) o `none` (no toca el esquema), gestionando los cambios de tablas mediante scripts SQL o herramientas de migración (Flyway / Liquibase).

### Parte 2: CRUD, estados de entidad y JPQL
- **P6–P7 (Objeto separado / *detached* y `merge()`):**
  Al cerrar el `EntityManager` tras `insertar()` o `buscarPorId()`, el objeto pasa a estado **detached** (separado). Modificarlo en memoria (`p.setStock(0)`) no afecta a la BD hasta que se vuelve a asociar a un `EntityManager` dentro de una transacción mediante `em.merge(p)` (que lanza un `SELECT` y un `UPDATE` al hacer `commit`).
- **P8 (Búsqueda y borrado de un `id` inexistente):**
  `buscarPorId(999L)` devuelve `null` (porque `em.find()` devuelve `null` si no existe la fila). `eliminar(999L)` comprueba `if (p == null)` y devuelve `false` de forma limpia sin lanzar ninguna excepción.
- **P9 (Asignación de `id` tras `persist()`):**
  Aunque `insertar(Producto p)` es `void`, pasa la referencia del objeto `temporal`. Como la estrategia es `GenerationType.IDENTITY`, Hibernate ejecuta el `INSERT` al instante (o en el `commit`), recupera el `AUTO_INCREMENT` generado por MySQL y llama internamente a `setId(...)` sobre el mismo objeto en memoria.
- **P10 (Ampliación: errores de JPQL y constructor vacío):**
  1. `SELECT p FROM productos p` falla porque JPQL trabaja con **nombres de clases y atributos Java** (`Producto`), no con nombres de tablas SQL (`productos`).
  2. Comentar el constructor vacío provoca un error de instanciación (`InstantiationException` / `HibernateException`) porque JPA/Hibernate crea los objetos mediante reflexión llamando al constructor sin parámetros al leer filas de la BD.

### Parte 3: Relaciones `@ManyToOne` / `@OneToMany`, `LAZY` y `cascade`
- **P11–P12 (Navegación en JPQL):**
  En `SELECT p FROM Producto p WHERE p.categoria.nombre = :nombre`, aunque no hayamos escrito `JOIN` explícitamente, Hibernate detecta la navegación por la relación `@ManyToOne` (`p.categoria`) y genera automáticamente un `INNER JOIN categorias c ON c.id = p.categoria_id` en SQL.
- **P13 (Restricción `UNIQUE` en `categorias.nombre`):**
  Al ejecutar `Parte3Relaciones` por segunda vez con `update` intentando insertar otra categoría `"Periféricos"`, MySQL lanza `SQLIntegrityConstraintViolationException: Duplicate entry 'Periféricos' for key ...` debido a `@Column(unique = true)`. Por eso en código robusto se comprueba antes con `catDAO.buscarPorNombre("Periféricos")`.
- **P14 (Lado propietario vs lado inverso):**
  Si solo hacemos `perifericos.getProductos().add(teclado)` sin `teclado.setCategoria(perifericos)`, la columna `categoria_id` en la tabla `productos` queda a `NULL`. El que manda al guardar en la BD es siempre el **lado propietario** (la entidad que tiene la clave ajena, es decir, `Producto` con `@ManyToOne`). El método auxiliar `addProducto()` sincroniza ambos lados.
- **P15 (`LazyInitializationException`):**
  Las colecciones `@OneToMany` y `@ManyToMany` tienen carga `LAZY` (perezosa) por defecto: Hibernate no carga los hijos al hacer `find()` del padre, sino un proxy que lanzará el `SELECT` la primera vez que se acceda a la colección. Si el `EntityManager` ya está cerrado cuando se intenta leer `c.getProductos()`, no hay conexión activa y salta `LazyInitializationException`. Solución: usar `LEFT JOIN FETCH` en JPQL.

---

## 2. Práctica UD2-03: Mapeo de entidades y valores (`EmpleadosJPA`)

### Estrategia de `@Id` elegida
Se usa `GenerationType.IDENTITY` porque en MySQL 8 se traduce directamente a `AUTO_INCREMENT` nativo en la clave primaria, sin necesidad de tablas auxiliares (`_SEQ` como ocurre con `AUTO` o `SEQUENCE` en MySQL) y sin saltos de bloques de 50 en 50 entre ejecuciones.

### `CREATE TABLE` generado por Hibernate y explicación línea a línea
```sql
create table empleados (
    salario decimal(10,2),                                      -- @Column(precision = 10, scale = 2)
    creado datetime(6) not null,                                -- LocalDateTime + @Column(updatable = false, nullable = false) + @PrePersist
    id bigint not null auto_increment,                          -- @Id + @GeneratedValue(strategy = GenerationType.IDENTITY)
    modificado datetime(6) not null,                            -- LocalDateTime + @PrePersist / @PreUpdate
    dni varchar(9) not null,                                    -- @Column(nullable = false, unique = true, length = 9)
    codigo_postal varchar(10),                                  -- @Embedded Direccion -> @Column(name = "codigo_postal", length = 10)
    numero varchar(10),                                         -- @Embedded Direccion -> @Column(length = 10)
    ciudad varchar(60),                                         -- @Embedded Direccion -> @Column(length = 60)
    oficio varchar(80),                                         -- @Column(length = 80)
    nombre varchar(100) not null,                               -- @Column(nullable = false, length = 100)
    calle varchar(120),                                         -- @Embedded Direccion -> @Column(length = 120)
    departamento enum ('CONTABILIDAD','INFORMATICA','RRHH','VENTAS') not null, -- @Enumerated(EnumType.STRING)
    primary key (id)
) engine=InnoDB;

alter table empleados add constraint UK... unique (dni);        -- @Column(unique = true) en dni
```
> **Nota:** `getSalarioAnual()` (14 pagas) no genera ninguna columna en la tabla porque el acceso es por atributo y los métodos calculados no se persisten.

---

## 3. Práctica UD2-04: Relaciones entre entidades (`BibliotecaJPA-autores`)

### Tablas generadas y lado propietario
1. **`@ManyToOne` / `@OneToMany` (`Prestamo` ↔ `Libro`):**
   - **Clave ajena:** `libro_id` en la tabla `prestamos` (`foreign key (libro_id) references libros (id)`).
   - **Lado propietario:** `Prestamo` (`@ManyToOne @JoinColumn(name = "libro_id")`).
   - **Lado inverso:** `Libro` (`@OneToMany(mappedBy = "libro")`), no crea columnas nuevas.
2. **`@OneToOne` (`Carnet` ↔ `Socio`):**
   - **Clave ajena:** `socio_id` en la tabla `carnets`, con restricción `UNIQUE` (`unique (socio_id)`) y `foreign key (socio_id) references socios (id)`.
   - **Lado propietario:** `Carnet` (contiene `@OneToOne @JoinColumn(name = "socio_id", unique = true)`).
   - **Lado inverso:** `Socio` (`@OneToOne(mappedBy = "socio")`).
3. **`@ManyToMany` (`Libro` ↔ `Autor`):**
   - **Tabla intermedia:** `libro_autor (libro_id bigint not null, autor_id bigint not null, primary key (libro_id, autor_id))` con dos claves ajenas hacia `libros` y `autores`.
   - **Lado propietario:** `Libro` (define `@JoinTable(name = "libro_autor", ...)`).
   - **Lado inverso:** `Autor` (`@ManyToMany(mappedBy = "autores")`).
