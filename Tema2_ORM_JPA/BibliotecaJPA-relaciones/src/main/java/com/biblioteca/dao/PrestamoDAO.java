package com.biblioteca.dao;

import com.biblioteca.modelo.Libro;
import com.biblioteca.modelo.Prestamo;
import com.biblioteca.modelo.Socio;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.time.LocalDate;
import java.util.List;

/**
 * DAO para gestionar préstamos y devoluciones coordinando Libro y Prestamo en una sola transacción.
 */
public class PrestamoDAO {

    /**
     * Registra un préstamo en una única transacción atómica:
     * busca libro y socio, descuenta 1 ejemplar disponible y persiste el nuevo Prestamo.
     *
     * @return el Prestamo creado, o null si no existe el libro/socio o no hay ejemplares disponibles.
     */
    public Prestamo prestar(Long libroId, Long socioId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Libro libro = em.find(Libro.class, libroId);
            Socio socio = em.find(Socio.class, socioId);
            if (libro == null || socio == null || libro.getDisponibles() <= 0) {
                tx.rollback();
                return null;
            }
            libro.setDisponibles(libro.getDisponibles() - 1);
            Prestamo prestamo = new Prestamo(libro, socio);
            em.persist(prestamo);
            tx.commit();
            return prestamo;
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
     * Registra la devolución de un préstamo en una única transacción:
     * marca fechaDevolucion = hoy y suma 1 ejemplar disponible al libro.
     *
     * @return false si el préstamo no existe o ya estaba devuelto.
     */
    public boolean devolver(Long prestamoId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Prestamo p = em.find(Prestamo.class, prestamoId);
            if (p == null || !p.isActivo()) {
                tx.rollback();
                return false;
            }
            p.setFechaDevolucion(LocalDate.now());
            p.getLibro().setDisponibles(p.getLibro().getDisponibles() + 1);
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

    public List<Prestamo> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Prestamo p ORDER BY p.id", Prestamo.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Lista únicamente los préstamos activos (fechaDevolucion IS NULL).
     */
    public List<Prestamo> listarActivos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT p FROM Prestamo p WHERE p.fechaDevolucion IS NULL ORDER BY p.id",
                    Prestamo.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Lista todo el historial de préstamos de un socio navegando por la relación p.socio.id.
     */
    public List<Prestamo> listarPorSocio(Long socioId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT p FROM Prestamo p WHERE p.socio.id = :id ORDER BY p.id",
                    Prestamo.class)
                    .setParameter("id", socioId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
