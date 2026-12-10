package com.tienda;

import com.tienda.dao.ProductoDAO;
import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Parte2Crud {

    public static void main(String[] args) {
        try {
            ProductoDAO dao = new ProductoDAO();

            System.out.println("=== Listar todos ===");
            dao.listarTodos().forEach(System.out::println);

            Producto temporal = new Producto("Alfombrilla RGB", new BigDecimal("24.50"), 15, LocalDate.now());
            dao.insertar(temporal);
            System.out.println("Insertado con id: " + temporal.getId());

            temporal.setStock(0);
            System.out.println("En memoria tras setStock(0): " + temporal);
            System.out.println("En la BD antes de merge: " + dao.buscarPorId(temporal.getId()));

            dao.actualizar(temporal);
            System.out.println("En la BD tras merge: " + dao.buscarPorId(temporal.getId()));

            System.out.println("Eliminar temporal: " + dao.eliminar(temporal.getId()));
            System.out.println("Eliminar 999L: " + dao.eliminar(999L));
        } finally {
            JPAUtil.cerrar();
        }
    }
}
