package com.tienda;

import com.tienda.dao.CategoriaDAO;
import com.tienda.dao.ProductoDAO;
import com.tienda.modelo.Categoria;
import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Parte 3 del Taller: Relaciones @ManyToOne / @OneToMany, cascade = CascadeType.PERSIST,
 * CategoriaDAO y ProductoDAO.buscarPorCategoria().
 */
public class Parte3Relaciones {

    public static void main(String[] args) {
        try {
            CategoriaDAO catDAO = new CategoriaDAO();
            ProductoDAO prodDAO = new ProductoDAO();

            // Gracias a cascade = CascadeType.PERSIST en Categoria.productos,
            // al insertar la categoría se guardan automáticamente sus productos nuevos.
            Categoria perifericos = catDAO.buscarPorNombre("Periféricos");
            if (perifericos == null) {
                perifericos = new Categoria("Periféricos");
                Producto p1 = new Producto("Teclado mecánico Pro", new BigDecimal("89.90"), 12, LocalDate.now());
                Producto p2 = new Producto("Ratón ergonómico", new BigDecimal("39.95"), 30, LocalDate.now());
                perifericos.addProducto(p1);
                perifericos.addProducto(p2);
                catDAO.insertar(perifericos);
                System.out.println("Categoría y sus productos persistidos en cascada.");
            }

            System.out.println("\n=== Todas las categorías ===");
            catDAO.listarTodas().forEach(System.out::println);

            System.out.println("\n=== Productos de la categoría 'Periféricos' ===");
            prodDAO.buscarPorCategoria("Periféricos").forEach(System.out::println);
        } finally {
            JPAUtil.cerrar();
        }
    }
}
