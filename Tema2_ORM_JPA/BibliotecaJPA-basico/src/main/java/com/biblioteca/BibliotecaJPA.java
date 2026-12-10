package com.biblioteca;

import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;

/**
 * Programa inicial de carga y listado de libros usando LibroDAO y JPAUtil.
 */
public class BibliotecaJPA {

    public static void main(String[] args) {
        try {
            LibroDAO dao = new LibroDAO();

            // Solo insertamos los libros iniciales si la tabla está vacía
            if (dao.listarTodos().isEmpty()) {
                dao.insertar(new Libro("La Regenta", "Leopoldo Alas Clarín", 3));
                dao.insertar(new Libro("Niebla", "Miguel de Unamuno", 2));
                System.out.println("Libros iniciales insertados correctamente.");
            } else {
                System.out.println("La tabla ya contiene libros. No se duplican.");
            }

            System.out.println("\n=== Catálogo de libros ===");
            for (Libro l : dao.listarTodos()) {
                System.out.println(l);
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
