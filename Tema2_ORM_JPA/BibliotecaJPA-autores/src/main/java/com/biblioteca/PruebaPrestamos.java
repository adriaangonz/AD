package com.biblioteca;

import com.biblioteca.dao.LibroDAO;
import com.biblioteca.dao.PrestamoDAO;
import com.biblioteca.dao.SocioDAO;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Socio;
import com.biblioteca.util.JPAUtil;

/**
 * PruebaPrestamos adaptada a la Parte 3 (obtiene Niebla y La Regenta con buscarPorTitulo).
 */
public class PruebaPrestamos {

    public static void main(String[] args) {
        try {
            LibroDAO libroDAO = new LibroDAO();
            SocioDAO socioDAO = new SocioDAO();
            PrestamoDAO prestamoDAO = new PrestamoDAO();

            Socio ana = socioDAO.buscarPorEmail("ana@correo.es");
            if (ana == null) {
                ana = new Socio("Ana García", "ana@correo.es");
                socioDAO.insertar(ana);
            }
            Socio luis = socioDAO.buscarPorEmail("luis@correo.es");
            if (luis == null) {
                luis = new Socio("Luis Pérez", "luis@correo.es");
                socioDAO.insertar(luis);
            }

            System.out.println("=== Socios ===");
            socioDAO.listarTodos().forEach(System.out::println);

            Libro niebla = libroDAO.buscarPorTitulo("Niebla");
            Libro regenta = libroDAO.buscarPorTitulo("La Regenta");

            System.out.println("\n=== Préstamos ===");
            Prestamo p1 = prestamoDAO.prestar(niebla.getId(), ana.getId());
            Prestamo p2 = prestamoDAO.prestar(regenta.getId(), ana.getId());
            Prestamo p3 = prestamoDAO.prestar(niebla.getId(), luis.getId());
            System.out.println("P1: " + p1);
            System.out.println("P2: " + p2);
            System.out.println("P3: " + p3);

            System.out.println("\n=== Préstamos inválidos ===");
            System.out.println("Niebla sin stock: " + prestamoDAO.prestar(niebla.getId(), ana.getId()));
            System.out.println("Socio 999: " + prestamoDAO.prestar(regenta.getId(), 999L));

            System.out.println("\n=== Préstamos activos ===");
            prestamoDAO.listarActivos().forEach(System.out::println);

            if (p1 != null) {
                System.out.println("\nDevolver P1 (1ª vez): " + prestamoDAO.devolver(p1.getId()));
                System.out.println("Devolver P1 (2ª vez): " + prestamoDAO.devolver(p1.getId()));
            }

            System.out.println("\n=== Historial de Ana ===");
            prestamoDAO.listarPorSocio(ana.getId()).forEach(System.out::println);

            System.out.println("\n¿Eliminar Niebla con préstamos?: " + libroDAO.eliminar(niebla.getId()));

            System.out.println("\n=== Libros ===");
            libroDAO.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
