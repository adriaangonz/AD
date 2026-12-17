package com.biblioteca;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;

public class BibliotecaJPA {

    public static void main(String[] args) {
        // Descomenta esto cuando completes Libro.java y JPAUtil.java:
        /*
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(new Libro("La Regenta", "Leopoldo Alas Clarín", 3));
            em.persist(new Libro("Niebla", "Miguel de Unamuno", 2));
            em.getTransaction().commit();
            System.out.println("Libros guardados correctamente.");
        } finally {
            em.close();
            JPAUtil.cerrar();
        }
        */
    }
}
