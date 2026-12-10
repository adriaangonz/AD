package com.biblioteca.dao;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO (Data Access Object) para realizar operaciones CRUD y de negocio sobre Libro.
 * Cada método abre su propio EntityManager y lo cierra en el bloque finally.
 */
public class LibroDAO {

    /**
     * Inserta un nuevo libro en la base de datos dentro de una transacción.
     */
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

    /**
     * Busca un libro por su clave primaria. Devuelve null si no existe.
     */
    public Libro buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Libro.class, id);
        } finally {
            em.close();
        }
    }

    /**
     * Lista todos los libros ordenados alfabéticamente por título usando JPQL.
     */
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
     * Busca los libros de un autor concreto mediante consulta JPQL parametrizada.
     */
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
     * Presta un ejemplar del libro indicado restando 1 a disponibles.
     * No llama a merge(): al modificar el objeto gestionado dentro de la transacción,
     * Hibernate detecta el cambio (dirty checking) y ejecuta el UPDATE al hacer commit.
     *
     * @return false si el libro no existe o no quedan ejemplares disponibles.
     */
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

    /**
     * Devuelve un ejemplar del libro indicado sumando 1 a disponibles.
     * Aprovecha el dirty checking de Hibernate dentro de la transacción (sin merge).
     *
     * @return false si el libro no existe o si ya están todos sus ejemplares en la biblioteca.
     */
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
     * Elimina un libro de la base de datos.
     * Regla de negocio: no se permite eliminar un libro si tiene ejemplares prestados
     * (disponibles < ejemplares), ya que se perdería el control de los ejemplares en circulación.
     *
     * @return false si el libro no existe o tiene ejemplares prestados.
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
