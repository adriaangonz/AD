package com.biblioteca;

import com.biblioteca.dao.AutorDAO;
import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Autor;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;

/**
 * Carga inicial de autores y libros (Parte 3: relación @ManyToMany).
 * Se puede ejecutar varias veces sin duplicar datos gracias a buscarOCrear y buscarPorTitulo.
 */
public class BibliotecaJPA {

    public static void main(String[] args) {
        try {
            AutorDAO autorDAO = new AutorDAO();
            LibroDAO libroDAO = new LibroDAO();

            Autor clarin = autorDAO.buscarOCrear("Leopoldo Alas Clarín");
            Autor unamuno = autorDAO.buscarOCrear("Miguel de Unamuno");

            Libro regenta = libroDAO.buscarPorTitulo("La Regenta");
            if (regenta == null) {
                regenta = new Libro("La Regenta", 3);
                libroDAO.insertar(regenta);
            }
            autorDAO.asignarAutor(regenta.getId(), clarin.getId());

            Libro niebla = libroDAO.buscarPorTitulo("Niebla");
            if (niebla == null) {
                niebla = new Libro("Niebla", 2);
                libroDAO.insertar(niebla);
            }
            autorDAO.asignarAutor(niebla.getId(), unamuno.getId());

            System.out.println("=== Autores ===");
            autorDAO.listarTodos().forEach(System.out::println);

            System.out.println("\n=== Libros ===");
            libroDAO.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
