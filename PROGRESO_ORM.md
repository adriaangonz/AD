# Progreso de Estudio — Acceso a Datos (ORM / JPA / Hibernate)

> **Instrucciones para la IA que trabaje en este repositorio:**
> 1. Lee este archivo antes de empezar para saber exactamente en qué punto está Adrián.
> 2. **Método de estudio:** Adrián aprende mejor **picando código él mismo en bloques cortos** (sin muros de teoría). Explícale el patrón mínimo necesario y guíale `TODO` a `TODO`.
> 3. **Actualiza este archivo** cada vez que complete un paso o proyecto (marcando `[x]` y añadiendo notas de lo que le costó o quedó pendiente) para mantener la continuidad entre clase y casa.

---

## Contexto y Fecha Límite
- **Examen:** Lunes **21 de diciembre de 2026** (Unidad 2: ORM con JPA / Hibernate y MySQL/MariaDB).
- **Credenciales locales usadas en sus proyectos:** usuario `adrian`, contraseña `adrian` (en clase puede variar a `root` / lo que tenga allí).
- **Regla importante:** Usar siempre `jakarta.persistence.*` (nunca `javax.persistence.*`).

---

## Estado Actual (Última actualización: 2026-12-17 14:16)

### 1. `KataORM/` — Mini-proyecto para tocar todas las piezas (EN CURSO)
Base de datos: `kata_orm` | Unidad de persistencia: `kataPU`

- [x] `pom.xml` y `persistence.xml` configurados (`Categoria`, `Juego`, `hibernate.hbm2ddl.auto=update`).
- [x] `JPAUtil.java` completado.
- [x] Entidades `Categoria.java` y `Juego.java` completadas (`@Entity`, `@Id`, `@GeneratedValue`, `@Column`, `@ManyToOne`, constructor vacío).
- [ ] `JuegoDAO.java`:
  - [x] `guardar(Object obj)` — ⚠️ **Nota para corregir con él:** en el `catch` escribió `em.getTransaction().begin();` en lugar de `em.getTransaction().rollback();`.
  - [x] `buscarPorId(Long id)`
  - [ ] `listarTodos()` (JPQL: `SELECT j FROM Juego j ORDER BY j.titulo`)
  - [ ] `subirPrecio(Long id, double extra)` (`find` + `setPrecio` dentro de transacción)
  - [ ] `eliminar(Long id)` (`find` + `remove` dentro de transacción)
- [ ] `Main.java`: descomentar el bloque de prueba y ejecutar para ver el SQL generado por Hibernate.

---

### 2. `BibliotecaJPA/` — Guion completo del profesor (PENDIENTE)
Base de datos: `biblioteca_orm` | Unidad de persistencia: `bibliotecaPU`
*(Esqueleto ya creado con `pom.xml`, `persistence.xml`, `Libro.java`, `JPAUtil.java` y `BibliotecaJPA.java` con `TODO`s).*

- [ ] **Parte 1 (`BibliotecaJPA-basico`):** `Libro` + `JPAUtil` + `LibroDAO` (CRUD + `prestar`/`devolver` + buscar por autor con parámetro `:autor`).
- [ ] **Parte 2 (`BibliotecaJPArelaciones`):** `Socio` y `Prestamo` (`@ManyToOne` / `@OneToMany`, lado propietario vs `mappedBy`).
- [ ] **Parte 3 (`BibliotecaJPAautores`):** `Autor` (`@ManyToMany` sustituyendo a `String autor`).

---

### 3. Repaso adicional antes del lunes
- [ ] Anotaciones de `UNIDAD2-03` (`nullable`, `length`, `unique`, `@Enumerated`, `@Transient`, `BigDecimal` con `precision`/`scale`).
- [ ] **Simulacro cronometrado (Domingo 20):** Proyecto JPA completo desde cero (config + entidades con relación + DAO + `Main`) midiendo tiempo.

---

## Registro de Sesiones
- **2026-12-17 (mañana):** Se repasó el mapa mental de ORM vs JDBC (4 piezas: `persistence.xml`, `JPAUtil`, `@Entity`, `EntityManager` con 2 plantillas de DAO). Se montaron `BibliotecaJPA` y `KataORM`. Adrián completó `persistence.xml`, `JPAUtil`, `Categoria`, `Juego` y los 2 primeros métodos de `JuegoDAO`.
