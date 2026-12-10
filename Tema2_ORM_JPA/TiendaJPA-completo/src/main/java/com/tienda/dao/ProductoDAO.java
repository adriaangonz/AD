package com.tienda.dao;

import com.tienda.modelo.Producto;
import com.tienda.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO completo de Producto (Partes 2 y 3 del Taller, incluyendo Reto2 y buscarPorCategoria).
 */
public class ProductoDAO {

    public void insertar(Producto p) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(p);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Producto buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    public List<Producto> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Producto p ORDER BY p.id", Producto.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public void actualizar(Producto p) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(p);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public boolean eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Producto p = em.find(Producto.class, id);
            if (p == null) {
                tx.rollback();
                return false;
            }
            em.remove(p);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Reto 2: Busca productos cuyo nombre contenga el texto, sin importar mayúsculas/minúsculas.
     */
    public List<Producto> buscarPorNombre(String texto) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:patron) ORDER BY p.nombre",
                    Producto.class)
                    .setParameter("patron", "%" + texto + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Reto 2: Devuelve el número total de productos.
     */
    public long contar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(p) FROM Producto p", Long.class)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    /**
     * Reto 2: Suma unidades al stock de un producto. Devuelve false si no existe.
     */
    public boolean reponerStock(Long id, int unidades) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Producto p = em.find(Producto.class, id);
            if (p == null) {
                tx.rollback();
                return false;
            }
            p.setStock(p.getStock() + unidades);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    /**
     * Enunciado Parte 3: Busca los productos pertenecientes a una categoría por su nombre.
     */
    public List<Producto> buscarPorCategoria(String nombreCategoria) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT p FROM Producto p WHERE p.categoria.nombre = :nombre ORDER BY p.nombre",
                    Producto.class)
                    .setParameter("nombre", nombreCategoria)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
