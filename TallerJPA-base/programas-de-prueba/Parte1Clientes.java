package com.taller;

import com.taller.dao.ClienteDAO;
import com.taller.modelo.Cliente;
import com.taller.util.JPAUtil;

/**
 * Parte 1 del repaso: entidad Cliente y ClienteDAO.
 * Antes de la primera ejecución, lanza taller_orm_reinicio.sql.
 */
public class Parte1Clientes {

    public static void main(String[] args) {
        // Arranco JPA fuera del try: si el mapeo no coincide con las tablas,
        // verás el error real y no uno provocado por JPAUtil.cerrar()
        JPAUtil.getEntityManager().close();
        try {
            ClienteDAO dao = new ClienteDAO();

            System.out.println("\n=== 1. Alta de clientes (solo si no existen) ===");
            alta(dao, "11111111H", "Marta Gómez Sainz", "600000001");
            alta(dao, "22222222J", "Javier Ortiz Cobo", "600000002");

            System.out.println("\n=== 2. Listar todos ===");
            dao.listarTodos().forEach(System.out::println);

            System.out.println("\n=== 3. Buscar por DNI ===");
            System.out.println("11111111H: " + dao.buscarPorDni("11111111H"));
            System.out.println("00000000T: " + dao.buscarPorDni("00000000T"));

            System.out.println("\n=== 4. Cambiar el teléfono (objeto gestionado) ===");
            Cliente marta = dao.buscarPorDni("11111111H");
            System.out.println("Marta: " + dao.actualizarTelefono(marta.getId(), "600111222"));
            System.out.println("Cliente 999: " + dao.actualizarTelefono(999L, "600999999"));

            System.out.println("\n=== 5. Insertar y eliminar ===");
            Cliente pedro = new Cliente("33333333P", "Pedro Sanz Ruiz", null);
            dao.insertar(pedro);
            System.out.println("Insertado con id " + pedro.getId());
            System.out.println("Eliminado: " + dao.eliminar(pedro.getId()));
            System.out.println("Eliminar 999: " + dao.eliminar(999L));

            System.out.println("\n=== 6. Estado final ===");
            dao.listarTodos().forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }

    /** Da de alta el cliente solo si su DNI no existe: así se puede repetir. */
    private static void alta(ClienteDAO dao, String dni, String nombre, String telefono) {
        if (dao.buscarPorDni(dni) == null) {
            dao.insertar(new Cliente(dni, nombre, telefono));
            System.out.println("Alta: " + nombre);
        } else {
            System.out.println("Ya existe: " + nombre);
        }
    }
}
