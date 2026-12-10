package com.biblioteca.dao;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO de Libro actualizado para la Parte 2 (incluye contar() y control de préstamos al eliminar).
 */
public class LibroDAO {

    public void insertar(Libro l) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(l);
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

    public Libro buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Libro.class, id);
        } finally {
            em.close();
        }
    }

    public List<Libro> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT l FROM Libro l ORDER BY l.titulo", Libro.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Libro> buscarPorAutor(String autor) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT l FROM Libro l WHERE l.autor = :autor ORDER BY l.titulo",
                    Libro.class)
                    .setParameter("autor", autor)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Devuelve el número total de libros registrados en la base de datos.
     */
    public long contar() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT COUNT(l) FROM Libro l", Long.class)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    public boolean prestar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Libro l = em.find(Libro.class, id);
            if (l == null || l.getDisponibles() <= 0) {
                tx.rollback();
                return false;
            }
            l.setDisponibles(l.getDisponibles() - 1);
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

    public boolean devolver(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Libro l = em.find(Libro.class, id);
            if (l == null || l.getDisponibles() >= l.getEjemplares()) {
                tx.rollback();
                return false;
            }
            l.setDisponibles(l.getDisponibles() + 1);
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
     * Elimina un libro solo si existe, no tiene ejemplares prestados
     * y no tiene préstamos registrados en el historial (restricción FK de prestamos).
     */
    public boolean eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Libro l = em.find(Libro.class, id);
            if (l == null || l.getDisponibles() < l.getEjemplares()) {
                tx.rollback();
                return false;
            }
            Long numPrestamos = em.createQuery(
                    "SELECT COUNT(p) FROM Prestamo p WHERE p.libro.id = :id", Long.class)
                    .setParameter("id", id)
                    .getSingleResult();
            if (numPrestamos > 0) {
                tx.rollback();
                return false;
            }
            em.remove(l);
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
