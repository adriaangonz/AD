package com.biblioteca;

import com.biblioteca.dao.LibroDAO;
import com.biblioteca.dao.PrestamoDAO;
import com.biblioteca.dao.SocioDAO;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Socio;
import com.biblioteca.util.JPAUtil;

/**
 * Programa de prueba para la Parte 2 (Socios y Préstamos con @ManyToOne).
 */
public class PruebaPrestamos {

    public static void main(String[] args) {
        try {
            LibroDAO libroDAO = new LibroDAO();
            SocioDAO socioDAO = new SocioDAO();
            PrestamoDAO prestamoDAO = new PrestamoDAO();

            // Asegurar que existen los libros iniciales
            if (libroDAO.contar() == 0) {
                libroDAO.insertar(new Libro("La Regenta", "Leopoldo Alas Clarín", 3));
                libroDAO.insertar(new Libro("Niebla", "Miguel de Unamuno", 2));
            }

            // 1. Crear socios Ana García y Luis Pérez solo si no existen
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

            System.out.println("=== Socios registrados ===");
            socioDAO.listarTodos().forEach(System.out::println);

            // 2. Obtener Niebla y La Regenta con buscarPorAutor
            Libro niebla = libroDAO.buscarPorAutor("Miguel de Unamuno").get(0);
            Libro regenta = libroDAO.buscarPorAutor("Leopoldo Alas Clarín").get(0);

            // 3. Prestar Niebla a Ana, La Regenta a Ana y Niebla a Luis
            System.out.println("\n=== Realizar préstamos ===");
            Prestamo p1 = prestamoDAO.prestar(niebla.getId(), ana.getId());
            Prestamo p2 = prestamoDAO.prestar(regenta.getId(), ana.getId());
            Prestamo p3 = prestamoDAO.prestar(niebla.getId(), luis.getId());
            System.out.println("Préstamo 1 (Niebla -> Ana): " + p1);
            System.out.println("Préstamo 2 (La Regenta -> Ana): " + p2);
            System.out.println("Préstamo 3 (Niebla -> Luis): " + p3);

            // 4. Intentar otro préstamo de Niebla (debe dar null) y préstamo a socio inexistente 999 (null)
            System.out.println("\n=== Préstamos inválidos ===");
            System.out.println("Otro préstamo de Niebla (sin ejemplares): " + prestamoDAO.prestar(niebla.getId(), ana.getId()));
            System.out.println("Préstamo a socio 999: " + prestamoDAO.prestar(regenta.getId(), 999L));

            // 5. Listar préstamos activos
            System.out.println("\n=== Préstamos activos ===");
            prestamoDAO.listarActivos().forEach(System.out::println);

            // 6. Devolver el primer préstamo (true) y volver a devolverlo (false)
            System.out.println("\n=== Devolución del primer préstamo ===");
            if (p1 != null) {
                System.out.println("Primera devolución: " + prestamoDAO.devolver(p1.getId()));
                System.out.println("Segunda devolución (ya devuelto): " + prestamoDAO.devolver(p1.getId()));
            }

            // 7. Listar el historial de Ana
            System.out.println("\n=== Historial de Ana ===");
            prestamoDAO.listarPorSocio(ana.getId()).forEach(System.out::println);

            // 8. Intentar eliminar Niebla (false: tiene préstamos)
            System.out.println("\n=== Intentar eliminar Niebla ===");
            System.out.println("¿Eliminada Niebla?: " + libroDAO.eliminar(niebla.getId()));

            // 9. Listar los libros
            System.out.println("\n=== Estado final de los libros ===");
            libroDAO.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
