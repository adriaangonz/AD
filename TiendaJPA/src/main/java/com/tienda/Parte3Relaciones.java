package com.tienda;

import com.tienda.modelo.Categoria;
import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Parte3Relaciones {

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();

        // 1. Crear categorías y productos, y relacionarlos
        Categoria perifericos = new Categoria("Periféricos");
        Categoria pantallas = new Categoria("Pantallas");

        Producto teclado = new Producto("Teclado mecánico", new BigDecimal("59.90"), 25, LocalDate.now());
        Producto raton = new Producto("Ratón inalámbrico", new BigDecimal("19.95"), 40, LocalDate.now());
        Producto monitor = new Producto("Monitor 27 pulgadas", new BigDecimal("229.00"), 8, LocalDate.now());

        perifericos.addProducto(teclado);
        perifericos.addProducto(raton);
        pantallas.addProducto(monitor);

        em.getTransaction().begin();
        // Gracias a cascade = CascadeType.PERSIST en Categoria, al persistir
        // las categorías se guardan automáticamente sus productos asociados.
        em.persist(perifericos);
        em.persist(pantallas);
        em.getTransaction().commit();
        em.close();

        // 2. Consulta JPQL navegando por la relación
        em = JPAUtil.getEntityManager();
        List<Producto> lista = em.createQuery(
                "SELECT p FROM Producto p WHERE p.categoria.nombre = :cat", Producto.class)
                .setParameter("cat", "Periféricos")
                .getResultList();

        System.out.println("\n=== Productos de la categoría Periféricos ===");
        lista.forEach(System.out::println);

        // 3. Navegar en el otro sentido: de la categoría a sus productos
        Categoria c = em.find(Categoria.class, perifericos.getId());
        System.out.println("\n=== " + c.getNombre() + " tiene " + c.getProductos().size() + " productos ===");
        c.getProductos().forEach(System.out::println);

        em.close();
        JPAUtil.cerrar();
    }
}
