package com.taller;

import com.taller.util.JPAUtil;
import jakarta.persistence.EntityManager;

/**
 * Parte 0 del repaso: comprueba que Hibernate arranca y se conecta a MySQL.
 * No hace falta que lo cambies: los errores están en otros ficheros.
 */
public class Parte0Arranque {

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        // Consulta SQL nativa: solo sirve para ver a qué base de datos
        // te has conectado. En el resto del repaso usaremos JPQL.
        Object bd = em.createNativeQuery("SELECT DATABASE()").getSingleResult();
        System.out.println("Conectado a la base de datos: " + bd);
        System.out.println("Unidad de persistencia tallerPU arrancada correctamente");
        em.close();
        JPAUtil.cerrar();
    }
}
