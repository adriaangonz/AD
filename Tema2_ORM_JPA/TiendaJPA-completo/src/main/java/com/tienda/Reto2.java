package com.tienda;

import com.tienda.dao.ProductoDAO;
import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;

/**
 * Prueba de los métodos añadidos en el Enunciado de la Parte 2 (Reto 2).
 */
public class Reto2 {

    public static void main(String[] args) {
        try {
            ProductoDAO dao = new ProductoDAO();

            System.out.println("=== Total productos (contar) ===");
            System.out.println("Total: " + dao.contar());

            System.out.println("\n=== Buscar por nombre 'teclado' (LIKE + LOWER) ===");
            dao.buscarPorNombre("teclado").forEach(System.out::println);

            System.out.println("\n=== Reponer stock ===");
            Producto primero = dao.listarTodos().get(0);
            System.out.println("Antes: " + primero);
            boolean repuesto = dao.reponerStock(primero.getId(), 10);
            System.out.println("Reponer +10 unidades (id=" + primero.getId() + "): " + repuesto);
            System.out.println("Después: " + dao.buscarPorId(primero.getId()));
            System.out.println("Reponer id 999: " + dao.reponerStock(999L, 5));
        } finally {
            JPAUtil.cerrar();
        }
    }
}
