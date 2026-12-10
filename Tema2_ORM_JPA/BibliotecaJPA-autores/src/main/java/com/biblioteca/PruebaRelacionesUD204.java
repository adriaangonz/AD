package com.biblioteca;

import com.biblioteca.dao.CarnetDAO;
import com.biblioteca.dao.LibroDAO;
import com.biblioteca.dao.SocioDAO;
import com.biblioteca.modelo.Carnet;
import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Socio;
import com.biblioteca.util.JPAUtil;
import java.time.LocalDate;

/**
 * Programa de prueba específico para los puntos adicionales de la Práctica UD2-04:
 * - Relación @OneToOne entre Carnet y Socio.
 * - Relación @OneToMany bidireccional Libro - Prestamo con JOIN FETCH.
 */
public class PruebaRelacionesUD204 {

    public static void main(String[] args) {
        try {
            SocioDAO socioDAO = new SocioDAO();
            CarnetDAO carnetDAO = new CarnetDAO();
            LibroDAO libroDAO = new LibroDAO();

            // 1. Crear carnet @OneToOne para Ana García si no tiene
            Socio ana = socioDAO.buscarPorEmail("ana@correo.es");
            if (ana != null) {
                Carnet carnetAna = carnetDAO.buscarPorSocioId(ana.getId());
                if (carnetAna == null) {
                    carnetAna = new Carnet("BIB-2026-0001", LocalDate.now().plusYears(2), ana);
                    carnetDAO.insertar(carnetAna);
                }
                System.out.println("=== Carnet @OneToOne de Ana ===");
                System.out.println(carnetAna);
            }

            // 2. Obtener Niebla junto con sus préstamos usando LEFT JOIN FETCH
            Libro niebla = libroDAO.buscarPorTitulo("Niebla");
            if (niebla != null) {
                Libro nieblaConPrestamos = libroDAO.buscarConPrestamos(niebla.getId());
                System.out.println("\n=== Préstamos de Niebla cargados con JOIN FETCH ===");
                System.out.println("Total préstamos registrados: " + nieblaConPrestamos.getPrestamos().size());
                nieblaConPrestamos.getPrestamos().forEach(System.out::println);
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
