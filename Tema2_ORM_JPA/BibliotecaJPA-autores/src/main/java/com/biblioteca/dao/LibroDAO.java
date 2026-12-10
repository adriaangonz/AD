package com.biblioteca.dao;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO de Libro para la Parte 3: navega por la relación @ManyToMany con Autor
 * y usa LEFT JOIN FETCH para cargar colecciones LAZY antes de cerrar el EntityManager.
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

    public Libro buscarPorTitulo(String titulo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Libro> res = em.createQuery(
                    "SELECT l FROM Libro l WHERE l.titulo = :titulo", Libro.class)
                    .setParameter("titulo", titulo)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Carga el libro junto con su colección de autores usando LEFT JOIN FETCH
     * para evitar LazyInitializationException al acceder a getAutores() fuera del DAO.
     */
    public Libro buscarConAutores(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Libro> res = em.createQuery(
                    "SELECT l FROM Libro l LEFT JOIN FETCH l.autores WHERE l.id = :id",
                    Libro.class)
                    .setParameter("id", id)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Carga el libro junto con sus préstamos usando LEFT JOIN FETCH (Práctica UD2-04).
     */
    public Libro buscarConPrestamos(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Libro> res = em.createQuery(
                    "SELECT l FROM Libro l LEFT JOIN FETCH l.prestamos WHERE l.id = :id",
                    Libro.class)
                    .setParameter("id", id)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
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

    /**
     * Busca libros de un autor navegando por la relación @ManyToMany l.autores.
     */
    public List<Libro> buscarPorAutor(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT l FROM Libro l JOIN l.autores a WHERE a.nombre = :nombre ORDER BY l.titulo",
                    Libro.class)
                    .setParameter("nombre", nombre)
                    .getResultList();
        } finally {
            em.close();
        }
    }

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
     * Elimina un libro si no tiene ejemplares prestados ni préstamos registrados.
     * Al ser Libro el lado propietario de @ManyToMany, Hibernate elimina automáticamente
     * sus filas de la tabla intermedia libro_autor sin borrar los autores.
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
