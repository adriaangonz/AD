package com.taller;

import com.taller.dao.ReparacionDAO;
import com.taller.modelo.Reparacion;
import com.taller.util.JPAUtil;

/**
 * Parte 4 del repaso: carga de relaciones (LAZY, EAGER, N+1 y JOIN FETCH).
 * Usa los datos de la Parte 3: ejecuta antes Parte3Reparaciones.
 * Mira la consola: las líneas === separan el SQL de cada bloque.
 */
public class Parte4Carga {

    public static void main(String[] args) {
        JPAUtil.getEntityManager().close();   // arranque fuera del try
        try {
            ReparacionDAO dao = new ReparacionDAO();
            Long id = dao.listarPorVehiculo("1234KLM").get(0).getId();

            System.out.println("\n=== 1. Reparación cargada con find ===");
            Reparacion r = dao.buscarPorId(id);
            System.out.println("Vehículo: " + r.getVehiculo().getMatricula());
            try {
                System.out.println("Mecánicos: " + r.getMecanicos().size());
            } catch (RuntimeException ex) {
                System.out.println("Mecánicos: " + ex.getClass().getSimpleName());
            }

            System.out.println("\n=== 2. La misma reparación con JOIN FETCH ===");
            r = dao.buscarConMecanicos(id);
            System.out.println("Mecánicos: " + r.getMecanicos().size());

            System.out.println("\n=== 3. Reparaciones abiertas, sin JOIN FETCH ===");
            dao.resumenAbiertas().forEach(System.out::println);

            System.out.println("\n=== 4. Reparaciones abiertas, con JOIN FETCH ===");
            dao.resumenAbiertasFetch().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
