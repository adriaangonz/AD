package com.biblioteca.dao;

import com.biblioteca.modelo.Autor;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO para gestionar la entidad Autor y su asignación a libros.
 */
public class AutorDAO {

    public void insertar(Autor a) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(a);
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

    public Autor buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Autor.class, id);
        } finally {
            em.close();
        }
    }

    public Autor buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Autor> res = em.createQuery(
                    "SELECT a FROM Autor a WHERE a.nombre = :nombre", Autor.class)
                    .setParameter("nombre", nombre)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Busca un autor por nombre; si no existe, lo crea y lo persiste.
     */
    public Autor buscarOCrear(String nombre) {
        Autor existente = buscarPorNombre(nombre);
        if (existente != null) {
            return existente;
        }
        Autor nuevo = new Autor(nombre);
        insertar(nuevo);
        return nuevo;
    }

    public List<Autor> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT a FROM Autor a ORDER BY a.nombre", Autor.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * Carga el autor junto con sus libros (lado inverso) usando LEFT JOIN FETCH.
     */
    public Autor buscarConLibros(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Autor> res = em.createQuery(
                    "SELECT a FROM Autor a LEFT JOIN FETCH a.libros WHERE a.id = :id",
                    Autor.class)
                    .setParameter("id", id)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }

    /**
     * Asigna un autor a un libro en la tabla intermedia libro_autor.
     *
     * @return false si el libro o el autor no existen, o si el autor ya estaba asignado.
     */
    public boolean asignarAutor(Long libroId, Long autorId) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Libro libro = em.find(Libro.class, libroId);
            Autor autor = em.find(Autor.class, autorId);
            if (libro == null || autor == null || libro.getAutores().contains(autor)) {
                tx.rollback();
                return false;
            }
            libro.addAutor(autor);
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
