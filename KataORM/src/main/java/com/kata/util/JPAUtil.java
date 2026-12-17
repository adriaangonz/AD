package com.kata.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    // TODO 1: Inicializa emf llamando a Persistence.createEntityManagerFactory("kataPU")
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("kataPU");

    // TODO 2: Devuelve emf.createEntityManager()
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // TODO 3: Cierra emf si está abierto: if (emf != null && emf.isOpen()) emf.close();
    public static void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
