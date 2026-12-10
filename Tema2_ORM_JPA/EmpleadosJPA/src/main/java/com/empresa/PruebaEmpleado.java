package com.empresa;

import com.empresa.modelo.Departamento;
import com.empresa.modelo.Direccion;
import com.empresa.modelo.Empleado;
import com.empresa.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.util.List;

/**
 * Programa de prueba para la Práctica UD2-03 (Mapeo de entidades y valores).
 */
public class PruebaEmpleado {

    public static void main(String[] args) {
        try {
            // 1. Insertar empleados (dispara @PrePersist)
            EntityManager em = JPAUtil.getEntityManager();
            EntityTransaction tx = em.getTransaction();
            Long idElena;
            try {
                tx.begin();
                Empleado e1 = new Empleado(
                        "12345678A",
                        "Elena Ruiz",
                        "Desarrolladora Java",
                        new BigDecimal("2200.00"),
                        Departamento.INFORMATICA,
                        new Direccion("Calle Burgos", "14", "Santander", "39008")
                );
                Empleado e2 = new Empleado(
                        "87654321B",
                        "Carlos Gómez",
                        "Comercial",
                        new BigDecimal("1850.50"),
                        Departamento.VENTAS,
                        new Direccion("Av. España", "11", "Los Corrales de Buelna", "39400")
                );
                em.persist(e1);
                em.persist(e2);
                tx.commit();
                idElena = e1.getId();
            } finally {
                em.close();
            }

            // 2. Modificar salario de Elena (dispara @PreUpdate)
            em = JPAUtil.getEntityManager();
            tx = em.getTransaction();
            try {
                tx.begin();
                Empleado e = em.find(Empleado.class, idElena);
                e.setSalario(new BigDecimal("2450.00"));
                tx.commit();
            } finally {
                em.close();
            }

            // 3. Listar todos los empleados comprobando salario anual (14 pagas) y timestamps
            em = JPAUtil.getEntityManager();
            try {
                List<Empleado> lista = em.createQuery("SELECT e FROM Empleado e", Empleado.class)
                                         .getResultList();
                System.out.println("\n=== Empleados registrados ===");
                for (Empleado emp : lista) {
                    System.out.println(emp);
                }
            } finally {
                em.close();
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
