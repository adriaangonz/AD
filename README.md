# Acceso a Datos (AD) — DAM2

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Project-C71A36?style=flat-square&logo=apachemaven)
![Hibernate](https://img.shields.io/badge/Hibernate-JPA-59666C?style=flat-square&logo=hibernate)
![MySQL](https://img.shields.io/badge/MySQL%20%2F%20SQLite-JDBC-4479A1?style=flat-square&logo=mysql)

Repositorio unificado de la asignatura **Acceso a Datos (DAM2)** con apuntes, guías en PDF, enunciados y proyectos Maven resueltos.

---

## Estructura del repositorio

```text
AD/
├── Tema1_JDBC/               # Proyectos Maven con JDBC (MySQL, SQLite, PostgreSQL)
├── Tema2_ORM_JPA/            # Proyectos resueltos de ORM con JPA / Hibernate + Guía PDF
├── Tema6_Componentes_APIs_JavaBeans/ # Proyectos de Componentes, APIs y JavaBeans
├── Materiales/               # Apuntes, PDFs de teoría y enunciados por unidad
│   ├── UD1_JDBC/
│   ├── UD2_ORM_JPA/
│   └── UD4_Acceso_a_Ficheros/
└── README.md
```

---

## Tema 1 — JDBC (`Tema1_JDBC/`)

Proyectos NetBeans/Maven trabajando directamente con JDBC (`Connection`, `PreparedStatement`, `ResultSet`, transacciones, procedimientos almacenados y lotes):

- `Biblioteca_MySQL_JDBC` / `Biblioteca_SQLite_JDBC`
- `Conexiones_JDBC`
- `ExamenRepaso_JDBC`
- `GestionPeliculas_JDBC`
- `Practica_Batch_Callable_JDBC`
- `PracticaVeterinaria_JDBC`
- `PreguntasTest_JDBC`
- `Superheroes_JDBC`
- `Taller_JDBC`

> **Guía destacada:** [`TUTORIAL_COMPLETO_JDBC.pdf`](Materiales/UD1_JDBC/Teoria/TUTORIAL_COMPLETO_JDBC.pdf)

---

## Tema 2 — ORM, JPA e Hibernate (`Tema2_ORM_JPA/`)

> **Guía completa:** [`Guia_Completa_ORM_Hibernate_JPA.pdf`](Tema2_ORM_JPA/Guia_Completa_ORM_Hibernate_JPA.pdf) — explicación visual de qué es un ORM, arquitectura Hibernate/JPA, ciclo de vida de entidades, relaciones (`@OneToOne`, `@OneToMany`, `@ManyToOne`, `@ManyToMany`), transacciones, *dirty checking* y JPQL.
>
> **Respuestas y SQL:** [`Respuestas_Taller_y_Practicas.md`](Tema2_ORM_JPA/docs/Respuestas_Taller_y_Practicas.md)

| Proyecto | Contenido principal |
|---|---|
| `BibliotecaJPA-basico` | Entidad `Libro`, `JPAUtil`, `LibroDAO` (CRUD + prestar/devolver) |
| `BibliotecaJPA-relaciones` | `Socio`, `Prestamo` (`@ManyToOne`), transacciones atómicas y control FK |
| `BibliotecaJPA-autores` | `Autor` (`@ManyToMany`), `Carnet` (`@OneToOne`), `LEFT JOIN FETCH`, `LazyInitializationException` |
| `TiendaJPA-completo` | `Producto`, `Categoria` (`@OneToMany` + `CascadeType.PERSIST`) y consultas JPQL |
| `TiendaJPA` | Versión inicial del taller de tienda |
| `EmpleadosJPA` | `Empleado`, `Departamento` (`@Enumerated`), `Direccion` (`@Embeddable`), callbacks `@PrePersist`/`@PreUpdate` |

*(Nota: los archivos `persistence.xml` con credenciales locales están excluidos en `.gitignore`; cada proyecto incluye su `persistence.xml.example`.)*

---

## Materiales (`Materiales/`)

- **`Materiales/UD1_JDBC/`**: teoría JDBC, `ResultSet`, SQLite, comparativa de gestores y hojas de ejercicios (`Hoja_00` a `Hoja_1-05`).
- **`Materiales/UD2_ORM_JPA/`**: guiones y prácticas de Hibernate/JPA.
- **`Materiales/UD4_Acceso_a_Ficheros/`**: apuntes de ficheros, CSV, XML (JAXB), serialización y expresiones regulares.

---

## Tema 6 — Componentes, APIs y JavaBeans (`Tema6_Componentes_APIs_JavaBeans/`)

- **`tienda-beans`**: Proyecto Maven con el JavaBean `Producto` (`Serializable`, propiedad ligada `stockActual`, restringida `pvp` e indexada `etiquetas`) y los receptores `Pedido`, `ControlPrecio` y `AvisoAlmacen`, junto con `PruebaEventos`.
