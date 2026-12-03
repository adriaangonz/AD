package com.tienda;

import com.tienda.dao.CategoriaDAO;
import com.tienda.dao.ProductoDAO;
import com.tienda.modelo.Categoria;
import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Reto3 {

    public static void main(String[] args) {
        CategoriaDAO catDao = new CategoriaDAO();
        ProductoDAO prodDao = new ProductoDAO();

        System.out.println("\n=== 1. Listar todas las categorías ===");
        catDao.listarTodas().forEach(System.out::println);

        System.out.println("\n=== 2. Buscar categoría por nombre ('Periféricos') ===");
        System.out.println("Encontrada: " + catDao.buscarPorNombre("Periféricos"));
        System.out.println("Inexistente: " + catDao.buscarPorNombre("Audio"));

        System.out.println("\n=== 3. Buscar productos de la categoría 'Pantallas' ===");
        prodDao.buscarPorCategoria("Pantallas").forEach(System.out::println);

        System.out.println("\n=== 4. Insertar nueva categoría con producto en cascada ===");
        if (catDao.buscarPorNombre("Almacenamiento") == null) {
            Categoria almacenamiento = new Categoria("Almacenamiento");
            Producto ssd = new Producto("SSD NVMe 1TB", new BigDecimal("74.95"), 15, LocalDate.now());
            almacenamiento.addProducto(ssd);
            catDao.insertar(almacenamiento);
            System.out.println("Insertada categoría: " + almacenamiento);
        }

        System.out.println("\n=== 5. Estado final de productos de 'Almacenamiento' ===");
        prodDao.buscarPorCategoria("Almacenamiento").forEach(System.out::println);

        JPAUtil.cerrar();
    }
}
