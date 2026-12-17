package com.kata;

import com.kata.dao.JuegoDAO;
import com.kata.modelo.Categoria;
import com.kata.modelo.Juego;
import com.kata.util.JPAUtil;

public class Main {

    public static void main(String[] args) {
        JuegoDAO dao = new JuegoDAO();

        // Ve descomentando cuando completes JuegoDAO y las entidades:
        /*
        // 1. INSERTAR (Categoria primero, luego Juegos apuntando a esa Categoria)
        Categoria rpg = new Categoria("RPG");
        dao.guardar(rpg);

        Juego j1 = new Juego("Elden Ring", 59.99, rpg);
        Juego j2 = new Juego("Baldur's Gate 3", 59.99, rpg);
        dao.guardar(j1);
        dao.guardar(j2);

        // 2. LISTAR TODOS (JPQL)
        System.out.println("\n--- LISTA DE JUEGOS ---");
        dao.listarTodos().forEach(System.out::println);

        // 3. BUSCAR POR ID
        System.out.println("\n--- BUSCAR ID 1 ---");
        System.out.println(dao.buscarPorId(1L));

        // 4. ACTUALIZAR (subir precio +10€ al id 1)
        System.out.println("\n--- SUBIR PRECIO ID 1 ---");
        dao.subirPrecio(1L, 10.0);
        System.out.println(dao.buscarPorId(1L));

        // 5. ELIMINAR (borrar el id 2)
        System.out.println("\n--- ELIMINAR ID 2 ---");
        dao.eliminar(2L);
        dao.listarTodos().forEach(System.out::println);
        */

        JPAUtil.cerrar();
    }
}
