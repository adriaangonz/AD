package com.biblioteca.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase de utilidad para gestionar la EntityManagerFactory (única en toda la aplicación)
 * y proporcionar instancias ligeras de EntityManager para cada operación.
 */
public class JPAUtil {

    // Se crea una sola vez al cargar la clase leyendo src/main/resources/META-INF/persistence.xml
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("bibliotecaPU");

    // Constructor privado para evitar instanciación
    private JPAUtil() {
    }

    /**
     * Crea y devuelve un nuevo EntityManager para realizar operaciones con la BD.
     */
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    /**
     * Cierra la fábrica de EntityManager al finalizar la aplicación.
     */
    public static void cerrar() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}
