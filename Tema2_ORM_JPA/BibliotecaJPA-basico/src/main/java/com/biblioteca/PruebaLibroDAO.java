package com.biblioteca;

import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import java.util.List;

/**
 * Programa de prueba completo para LibroDAO (Parte 1 del guion).
 */
public class PruebaLibroDAO {

    public static void main(String[] args) {
        try {
            LibroDAO dao = new LibroDAO();

            // Aseguramos datos iniciales si se ejecuta directamente
            if (dao.listarTodos().isEmpty()) {
                dao.insertar(new Libro("La Regenta", "Leopoldo Alas Clarín", 3));
                dao.insertar(new Libro("Niebla", "Miguel de Unamuno", 2));
            }

            // 1. Listar todos los libros
            System.out.println("=== 1. Listar todos los libros ===");
            dao.listarTodos().forEach(System.out::println);

            // 2. Obtener Niebla y guardar su id
            System.out.println("\n=== 2. Obtener Niebla ===");
            List<Libro> unamuno = dao.buscarPorAutor("Miguel de Unamuno");
            Libro niebla = unamuno.get(0);
            Long idNiebla = niebla.getId();
            System.out.println("Niebla encontrada con id = " + idNiebla);

            // 3. Buscar por id (existente e inexistente)
            System.out.println("\n=== 3. Buscar por id ===");
            System.out.println("Id " + idNiebla + ": " + dao.buscarPorId(idNiebla));
            System.out.println("Id 999: " + dao.buscarPorId(999L));

            // 4. Listar libros de Miguel de Unamuno
            System.out.println("\n=== 4. Libros de Miguel de Unamuno ===");
            dao.buscarPorAutor("Miguel de Unamuno").forEach(System.out::println);

            // 5. Prestar Niebla hasta que devuelva false
            System.out.println("\n=== 5. Prestar Niebla hasta agotar ejemplares ===");
            int prestamosExitosos = 0;
            while (dao.prestar(idNiebla)) {
                prestamosExitosos++;
                System.out.println("Préstamo #" + prestamosExitosos + " realizado: true");
            }
            System.out.println("Siguiente intento de préstamo: false (total prestados: " + prestamosExitosos + ")");

            // 6. Devolver Niebla tantas veces como se prestó
            System.out.println("\n=== 6. Devolver Niebla ===");
            for (int i = 1; i <= prestamosExitosos; i++) {
                boolean devuelto = dao.devolver(idNiebla);
                System.out.println("Devolución #" + i + ": " + devuelto);
            }

            // 7. Insertar Luces de bohemia y eliminarlo
            System.out.println("\n=== 7. Insertar y eliminar Luces de bohemia ===");
            Libro luces = new Libro("Luces de bohemia", "Ramón del Valle-Inclán", 1);
            dao.insertar(luces);
            System.out.println("Insertado: " + luces);
            boolean eliminado = dao.eliminar(luces.getId());
            System.out.println("Eliminado id " + luces.getId() + ": " + eliminado);

            // 8. Volver a listar todos los libros
            System.out.println("\n=== 8. Listado final ===");
            dao.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
