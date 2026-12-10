package com.biblioteca.dao;

import com.biblioteca.modelo.Socio;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO para gestionar las operaciones CRUD sobre la entidad Socio.
 */
public class SocioDAO {

    public void insertar(Socio s) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(s);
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

    public Socio buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Socio.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Busca un socio por su email. Se usa getResultList() en lugar de getSingleResult()
     * para devolver null de forma limpia si no existe, sin lanzar NoResultException.
     */
    public Socio buscarPorEmail(String email) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Socio> res = em.createQuery(
                    "SELECT s FROM Socio s WHERE s.email = :email", Socio.class)
                    .setParameter("email", email)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    public List<Socio> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT s FROM Socio s ORDER BY s.nombre", Socio.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Elimina un socio solo si existe y no tiene préstamos asociados.
     */
    public boolean eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Socio s = em.find(Socio.class, id);
            if (s == null) {
                tx.rollback();
                return false;
            }
            Long numPrestamos = em.createQuery(
                    "SELECT COUNT(p) FROM Prestamo p WHERE p.socio.id = :id", Long.class)
                    .setParameter("id", id)
                    .getSingleResult();
            if (numPrestamos > 0) {
                tx.rollback();
                return false;
            }
            em.remove(s);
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
}
