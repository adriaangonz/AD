package com.tienda;

import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Parte1Insertar {

    public static void main(String[] args) {
        try {
            EntityManager em = JPAUtil.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                Producto p1 = new Producto("Teclado mecánico", new BigDecimal("59.90"), 25, LocalDate.of(2026, 9, 15));
                Producto p2 = new Producto("Ratón inalámbrico", new BigDecimal("19.95"), 40, LocalDate.of(2026, 10, 1));
                Producto p3 = new Producto("Monitor 27 pulgadas", new BigDecimal("249.00"), 10, LocalDate.now());
                em.persist(p1);
                em.persist(p2);
                em.persist(p3);
                tx.commit();
                System.out.println("Productos insertados: " + p1 + ", " + p2 + ", " + p3);
            } finally {
                em.close();
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
