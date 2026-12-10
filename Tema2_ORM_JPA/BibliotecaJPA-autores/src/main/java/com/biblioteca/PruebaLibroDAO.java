package com.biblioteca;

import com.biblioteca.dao.AutorDAO;
import com.biblioteca.dao.LibroDAO;
import com.biblioteca.modelo.Autor;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;

/**
 * PruebaLibroDAO adaptada a la Parte 3 (busca por título y asigna Autor antes de eliminar).
 */
public class PruebaLibroDAO {

    public static void main(String[] args) {
        try {
            LibroDAO libroDAO = new LibroDAO();
            AutorDAO autorDAO = new AutorDAO();

            System.out.println("=== 1. Listar todos los libros ===");
            libroDAO.listarTodos().forEach(System.out::println);

            System.out.println("\n=== 2. Obtener Niebla por título ===");
            Libro niebla = libroDAO.buscarPorTitulo("Niebla");
            Long idNiebla = niebla.getId();
            System.out.println("Niebla id = " + idNiebla);

            System.out.println("\n=== 3. Buscar por id (existente e inexistente) ===");
            System.out.println("Id " + idNiebla + ": " + libroDAO.buscarPorId(idNiebla));
            System.out.println("Id 999: " + libroDAO.buscarPorId(999L));

            System.out.println("\n=== 4. Libros de Miguel de Unamuno ===");
            libroDAO.buscarPorAutor("Miguel de Unamuno").forEach(System.out::println);

            System.out.println("\n=== 5. Prestar Niebla hasta agotar ejemplares ===");
            int prestamosExitosos = 0;
            while (libroDAO.prestar(idNiebla)) {
                prestamosExitosos++;
                System.out.println("Préstamo #" + prestamosExitosos + ": true");
            }
            System.out.println("Siguiente préstamo: false");

            System.out.println("\n=== 6. Devolver Niebla ===");
            for (int i = 1; i <= prestamosExitosos; i++) {
                System.out.println("Devolución #" + i + ": " + libroDAO.devolver(idNiebla));
            }

            System.out.println("\n=== 7. Insertar Luces de bohemia con autor y eliminar ===");
            Autor valle = autorDAO.buscarOCrear("Ramón del Valle-Inclán");
            Libro luces = new Libro("Luces de bohemia", 1);
            libroDAO.insertar(luces);
            autorDAO.asignarAutor(luces.getId(), valle.getId());
            System.out.println("Insertado: " + luces + " con autor " + valle.getNombre());
            boolean eliminado = libroDAO.eliminar(luces.getId());
            System.out.println("Eliminado Luces de bohemia (borra su fila en libro_autor): " + eliminado);

            System.out.println("\n=== 8. Listado final ===");
            libroDAO.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
