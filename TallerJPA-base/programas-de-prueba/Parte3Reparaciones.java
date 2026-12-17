package com.taller;

import com.taller.dao.MecanicoDAO;
import com.taller.dao.ReparacionDAO;
import com.taller.modelo.Especialidad;
import com.taller.modelo.Mecanico;
import com.taller.modelo.Reparacion;
import com.taller.util.JPAUtil;

/**
 * Parte 3 del repaso: N:1 de Reparacion a Vehiculo, N:M con Mecanico y enum.
 * Necesita los vehículos de la Parte 2: ejecuta antes Parte2Vehiculos.
 */
public class Parte3Reparaciones {

    public static void main(String[] args) {
        JPAUtil.getEntityManager().close();   // arranque fuera del try
        try {
            MecanicoDAO mecanicoDAO = new MecanicoDAO();
            ReparacionDAO reparacionDAO = new ReparacionDAO();

            System.out.println("\n=== 1. Alta de mecánicos (solo si no existen) ===");
            alta(mecanicoDAO, "Luis Herrera Gil", Especialidad.MOTOR);
            alta(mecanicoDAO, "Sara Vidal Ramos", Especialidad.ELECTRICIDAD);
            alta(mecanicoDAO, "Pablo Ruiz Toca", Especialidad.CHAPA);
            mecanicoDAO.listarTodos().forEach(System.out::println);

            System.out.println("\n=== 2. Mecánicos de electricidad ===");
            mecanicoDAO.listarPorEspecialidad(Especialidad.ELECTRICIDAD).forEach(System.out::println);

            System.out.println("\n=== 3. Abrir reparaciones ===");
            Reparacion r1 = reparacionDAO.abrir("1234KLM", "Cambio de aceite y filtros");
            Reparacion r2 = reparacionDAO.abrir("9012BCD", "Fallo en el alternador");
            System.out.println(r1);
            System.out.println(r2);
            System.out.println("Para 0000AAA: " + reparacionDAO.abrir("0000AAA", "Revisión"));

            System.out.println("\n=== 4. Asignar mecánicos ===");
            System.out.println("Luis a r1: " + reparacionDAO.asignarMecanico(r1.getId(), "Luis Herrera Gil"));
            System.out.println("Luis a r1 otra vez: " + reparacionDAO.asignarMecanico(r1.getId(), "Luis Herrera Gil"));
            System.out.println("Sara a r2: " + reparacionDAO.asignarMecanico(r2.getId(), "Sara Vidal Ramos"));
            System.out.println("Luis a r2: " + reparacionDAO.asignarMecanico(r2.getId(), "Luis Herrera Gil"));
            System.out.println("Nadie a r2: " + reparacionDAO.asignarMecanico(r2.getId(), "Nadie"));

            System.out.println("\n=== 5. Reparaciones abiertas ===");
            reparacionDAO.listarAbiertas().forEach(System.out::println);

            System.out.println("\n=== 6. Reparaciones de 1234KLM ===");
            reparacionDAO.listarPorVehiculo("1234KLM").forEach(System.out::println);

            System.out.println("\n=== 7. Reparaciones de Luis ===");
            reparacionDAO.listarPorMecanico("Luis Herrera Gil").forEach(System.out::println);

            System.out.println("\n=== 8. Mecánicos de r2 ===");
            reparacionDAO.buscarConMecanicos(r2.getId()).getMecanicos().stream()
                    .map(Mecanico::getNombre)
                    .sorted()
                    .forEach(n -> System.out.println("   " + n));
        } finally {
            JPAUtil.cerrar();
        }
    }

    /** Da de alta el mecánico solo si no existe: así se puede repetir. */
    private static void alta(MecanicoDAO dao, String nombre, Especialidad especialidad) {
        if (dao.buscarPorNombre(nombre) == null) {
            dao.insertar(new Mecanico(nombre, especialidad));
        }
    }
}
