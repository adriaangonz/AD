package com.tienda;

import com.tienda.dao.ProductoDAO;
import com.tienda.util.JPAUtil;

public class Reto2 {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        System.out.println("\n=== 1. Contar productos ===");
        System.out.println("Total de productos: " + dao.contar());

        System.out.println("\n=== 2. Buscar por nombre ('rat') ===");
        dao.buscarPorNombre("rat").forEach(System.out::println);

        System.out.println("\n=== 3. Reponer stock del producto 1 (+15 unidades) ===");
        System.out.println("Antes: " + dao.buscarPorId(1L));
        boolean repuesto = dao.reponerStock(1L, 15);
        System.out.println("Repuesto: " + repuesto + " -> " + dao.buscarPorId(1L));

        System.out.println("\n=== 4. Reponer stock de un producto inexistente (id 999) ===");
        System.out.println("Repuesto id 999: " + dao.reponerStock(999L, 10));

        JPAUtil.cerrar();
    }
}
