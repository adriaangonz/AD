package com.taller;

import com.taller.dao.InformeDAO;
import com.taller.util.JPAUtil;
import java.time.LocalDate;

/**
 * Parte 5 del repaso: consultas JPQL de búsqueda y de resumen.
 * Usa los datos de la Parte 3. No modifica nada: se puede ejecutar las veces que quieras.
 */
public class Parte5Consultas {

    public static void main(String[] args) {
        JPAUtil.getEntityManager().close();   // arranque fuera del try
        try {
            InformeDAO dao = new InformeDAO();

            System.out.println("\n=== 1. Buscar clientes por nombre ===");
            System.out.println("gomez: " + dao.buscarClientesPorNombre("gomez"));
            System.out.println("ORTIZ: " + dao.buscarClientesPorNombre("ORTIZ"));
            System.out.println("xyz: " + dao.buscarClientesPorNombre("xyz"));

            System.out.println("\n=== 2. Reparaciones por mecánico ===");
            for (Object[] fila : dao.reparacionesPorMecanico()) {
                String nombre = (String) fila[0];
                Long numero = (Long) fila[1];
                System.out.println(nombre + ": " + numero);
            }

            System.out.println("\n=== 3. Reparaciones por marca ===");
            for (Object[] fila : dao.reparacionesPorMarca()) {
                System.out.println(fila[0] + ": " + fila[1]);
            }

            System.out.println("\n=== 4. Mecánicos con más de una reparación ===");
            dao.mecanicosConVariasReparaciones().forEach(System.out::println);

            System.out.println("\n=== 5. Reparaciones por fecha de entrada ===");
            LocalDate hoy = LocalDate.now();
            System.out.println("Desde hoy: " + dao.contarReparacionesDesde(hoy));
            System.out.println("Desde mañana: " + dao.contarReparacionesDesde(hoy.plusDays(1)));
        } finally {
            JPAUtil.cerrar();
        }
    }
}
