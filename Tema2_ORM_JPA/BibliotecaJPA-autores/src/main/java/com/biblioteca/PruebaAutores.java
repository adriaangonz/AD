package com.biblioteca;

import com.biblioteca.dao.AutorDAO;
import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Autor;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import org.hibernate.LazyInitializationException;

/**
 * Programa de prueba de la relación @ManyToMany y carga LAZY (Paso 13 del guion).
 */
public class PruebaAutores {

    public static void main(String[] args) {
        try {
            AutorDAO autorDAO = new AutorDAO();
            LibroDAO libroDAO = new LibroDAO();

            // 1. Crear San Manuel Bueno, mártir (2 ejemplares) si no existe y asignarle Miguel de Unamuno
            Autor unamuno = autorDAO.buscarOCrear("Miguel de Unamuno");
            Libro sanManuel = libroDAO.buscarPorTitulo("San Manuel Bueno, mártir");
            if (sanManuel == null) {
                sanManuel = new Libro("San Manuel Bueno, mártir", 2);
                libroDAO.insertar(sanManuel);
            }
            System.out.println("Asignar Unamuno (1ª vez): " + autorDAO.asignarAutor(sanManuel.getId(), unamuno.getId()));
            System.out.println("Asignar Unamuno (2ª vez, repetido): " + autorDAO.asignarAutor(sanManuel.getId(), unamuno.getId()));

            // 2. Listar los libros de Miguel de Unamuno con buscarPorAutor
            System.out.println("\n=== Libros de Miguel de Unamuno (JPQL JOIN) ===");
            libroDAO.buscarPorAutor("Miguel de Unamuno").forEach(System.out::println);

            // 3. Mostrar los autores de Niebla con buscarConAutores (lado propietario)
            Libro niebla = libroDAO.buscarPorTitulo("Niebla");
            System.out.println("\n=== Autores de Niebla (JOIN FETCH lado propietario) ===");
            Libro nieblaConAutores = libroDAO.buscarConAutores(niebla.getId());
            nieblaConAutores.getAutores().forEach(System.out::println);

            // 4. Mostrar los libros de Unamuno con buscarConLibros (lado inverso)
            System.out.println("\n=== Libros de Unamuno (JOIN FETCH lado inverso) ===");
            Autor unamunoConLibros = autorDAO.buscarConLibros(unamuno.getId());
            unamunoConLibros.getLibros().forEach(System.out::println);

            // 5. Demostración de LazyInitializationException fuera del EntityManager
            System.out.println("\n=== Prueba de carga LAZY con EntityManager cerrado ===");
            Libro nieblaSinAutores = libroDAO.buscarPorId(niebla.getId());
            try {
                System.out.println("Autores cargados sin FETCH: " + nieblaSinAutores.getAutores().size());
            } catch (LazyInitializationException ex) {
                System.out.println("Capturada LazyInitializationException esperada: " + ex.getMessage());
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
