package com.biblioteca.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    // TODO 1: Crea la fábrica estática UNA sola vez con Persistence.createEntityManagerFactory("bibliotecaPU")
    private static final EntityManagerFactory emf = null;

    // TODO 2: Devuelve un EntityManager nuevo llamando a emf.createEntityManager()
    public static EntityManager getEntityManager() {
        return null;
    }

    // TODO 3: Cierra la fábrica si está abierta (if (emf != null && emf.isOpen()) emf.close();)
    public static void cerrar() {
    }
}
