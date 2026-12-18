package com.taller.dao;

import com.taller.modelo.Cliente;
import com.taller.modelo.Vehiculo;
import com.taller.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import javax.swing.text.html.HTML;

/**
 * Parte 1. Operaciones sobre clientes. Complétala siguiendo el apartado 1.3 del
 * enunciado. En la Parte 2 la amplías.
 */
public class ClienteDAO {

    public void insertar(Cliente c) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    public Cliente buscarPorId(Long id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Cliente.class, id);
        }
    }

    public Cliente buscarPorDni(String dni) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT c FROM Cliente c WHERE dni = :dni", Cliente.class)
                    .setParameter("dni", dni)
                    .getSingleResultOrNull();
            //getResultList()
            //return lista.isEmpty() ? null : lista.get(0);
        }
    }

    public List<Cliente> listarTodos() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT c FROM Cliente c ORDER BY c.nombre", Cliente.class)
                    .getResultList();
        }
    }

    public boolean actualizarTelefono(Long id, String telefono) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente c = em.find(Cliente.class, id);
            if (c == null) {
                em.getTransaction().rollback();
                return false;
            }
            c.setTelefono(telefono);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            em.close();
        }
    }

    public boolean eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente c = em.find(Cliente.class, id);
            if (c == null || !c.getListaDeVehiculos().isEmpty()) {
                em.getTransaction().rollback();
                return false;
            }
            em.remove(c);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            em.close();
        }
    }

    public List<Cliente> listarSinTelefono() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT c FROM Cliente c WHERE c.telefono IS NULL ORDER BY c.nombre", Cliente.class)
                    .getResultList();
        }
    }

    public Long contar() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            long clientes = em.createQuery("SELECT COUNT(c) FROM Cliente c", Long.class).getSingleResult();
            return clientes == 0 ? null : clientes;
        }
    }

    public Cliente actualizar(Cliente c) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente actualizado = em.merge(c);
            em.getTransaction().commit();
            return actualizado;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return null;
        } finally {
            em.close();
        }
    }
    
    public Cliente buscarConVehiculos(String dni) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT c FROM Cliente c LEFT JOIN FETCH c.listaDeVehiculos WHERE dni = :dni", Cliente.class)
                    .setParameter("dni", dni)
                    .getSingleResultOrNull();
        }
    }
}
