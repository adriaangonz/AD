package com.taller;

import com.taller.dao.ClienteDAO;
import com.taller.dao.VehiculoDAO;
import com.taller.modelo.Cliente;
import com.taller.modelo.Vehiculo;
import com.taller.util.JPAUtil;

/**
 * Parte 2 del repaso: relación 1:N bidireccional entre Cliente y Vehiculo.
 * Necesita a Marta y a Javier: ejecuta antes Parte1Clientes.
 */
public class Parte2Vehiculos {

    public static void main(String[] args) {
        JPAUtil.getEntityManager().close();   // arranque fuera del try, como en la Parte 1
        try {
            ClienteDAO clienteDAO = new ClienteDAO();
            VehiculoDAO vehiculoDAO = new VehiculoDAO();

            System.out.println("\n=== 1. Alta de vehículos (solo si no existen) ===");
            alta(vehiculoDAO, "1234KLM", "Seat", "Ibiza", "11111111H");
            alta(vehiculoDAO, "5678MNP", "Toyota", "Corolla", "11111111H");
            alta(vehiculoDAO, "9012BCD", "Renault", "Clio", "22222222J");

            System.out.println("\n=== 2. Vehículo de un cliente que no existe ===");
            System.out.println("0000AAA para 00000000T: "
                    + vehiculoDAO.insertar(new Vehiculo("0000AAA", "Ford", "Focus"), "00000000T"));

            System.out.println("\n=== 3. Vehículos de Marta (consulta JPQL) ===");
            vehiculoDAO.listarPorCliente("11111111H").forEach(System.out::println);

            System.out.println("\n=== 4. Vehículos de Marta (navegando desde el cliente) ===");
            Cliente marta = clienteDAO.buscarConVehiculos("11111111H");
            marta.getListaDeVehiculos().stream()
                    .map(Vehiculo::getMatricula)
                    .sorted()
                    .forEach(m -> System.out.println("   " + m));

            System.out.println("\n=== 5. Eliminar a Marta (tiene vehículos) ===");
            System.out.println("Eliminada: " + clienteDAO.eliminar(marta.getId()));

            System.out.println("\n=== 6. 5678MNP pasa a Javier ===");
            System.out.println("Cambiado: " + vehiculoDAO.cambiarPropietario("5678MNP", "22222222J"));
            vehiculoDAO.listarPorCliente("22222222J").forEach(System.out::println);

            System.out.println("\n=== 7. 5678MNP vuelve a Marta ===");
            System.out.println("Cambiado: " + vehiculoDAO.cambiarPropietario("5678MNP", "11111111H"));
            vehiculoDAO.listarPorCliente("11111111H").forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }

    /** Da de alta el vehículo solo si su matrícula no existe: así se puede repetir. */
    private static void alta(VehiculoDAO dao, String matricula, String marca, String modelo, String dni) {
        if (dao.buscarPorMatricula(matricula) == null) {
            dao.insertar(new Vehiculo(matricula, marca, modelo), dni);
            System.out.println("Alta: " + matricula);
        } else {
            System.out.println("Ya existe: " + matricula);
        }
    }
}
