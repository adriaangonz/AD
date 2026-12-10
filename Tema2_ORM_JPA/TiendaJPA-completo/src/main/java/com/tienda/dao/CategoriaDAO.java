package com.tienda.dao;

import com.tienda.modelo.Categoria;
import com.tienda.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO para Categoria (Enunciado de la Parte 3 del Taller).
 */
public class CategoriaDAO {

    public void insertar(Categoria c) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(c);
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

    public Categoria buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Categoria> res = em.createQuery(
                    "SELECT c FROM Categoria c WHERE c.nombre = :nombre", Categoria.class)
                    .setParameter("nombre", nombre)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    public List<Categoria> listarTodas() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categoria c ORDER BY c.nombre", Categoria.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }
}
