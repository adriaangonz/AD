# TallerJPA-base

Proyecto de partida del repaso de ORM (taller de coches). Lo usas en todas las
partes: no te voy a dar otro proyecto.

Antes de nada, sigue el enunciado de la **Parte 0. Arranque**: crea la base de
datos con `sql/taller_orm_inicial.sql` y renombra el proyecto con tus iniciales
(nombre y dos apellidos), por ejemplo `TallerJPA_ARP`.

## Qué hay en el proyecto

| Carpeta o paquete | Contenido |
|---|---|
| `com.taller` | `Parte0Arranque`. Aquí irás copiando los programas de prueba |
| `com.taller.util` | `JPAUtil` |
| `com.taller.modelo` | Las clases de las entidades, **vacías**. Cada una dice en qué parte la completas |
| `com.taller.dao` | Los DAO, **vacíos**. Cada uno dice en qué parte lo completas |
| `programas-de-prueba` | Los programas de prueba de las Partes 1 a 5 |
| `sql` | `taller_orm_inicial.sql` y `taller_orm_reinicio.sql` |

## Los programas de prueba

Están fuera de `src` a propósito: si estuvieran dentro, el proyecto no compilaría
hasta que terminaras todas las partes. Cuando llegues a una parte, copia su
programa al paquete `com.taller` (en NetBeans, arrástralo sobre el paquete o
cópialo y pégalo). Son los mismos que aparecen en el enunciado.

| Parte | Programa |
|---|---|
| 1 | `Parte1Clientes.java` |
| 2 | `Parte2Vehiculos.java` |
| 3 | `Parte3Reparaciones.java` |
| 4 | `Parte4Carga.java` |
| 5 | `Parte5Consultas.java` |

Ejecuta cada programa con botón derecho sobre el fichero → **Run File** (Mayús+F6).
