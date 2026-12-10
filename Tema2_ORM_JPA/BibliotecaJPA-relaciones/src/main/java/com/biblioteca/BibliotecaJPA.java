package com.biblioteca;

import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;

/**
 * Carga inicial de libros usando contar() para evitar duplicados.
 */
public class BibliotecaJPA {

    public static void main(String[] args) {
        try {
            LibroDAO dao = new LibroDAO();
            if (dao.contar() == 0) {
                dao.insertar(new Libro("La Regenta", "Leopoldo Alas Clarín", 3));
                dao.insertar(new Libro("Niebla", "Miguel de Unamuno", 2));
                System.out.println("Libros iniciales insertados.");
            } else {
                System.out.println("La tabla ya tiene " + dao.contar() + " libros.");
            }
            dao.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
