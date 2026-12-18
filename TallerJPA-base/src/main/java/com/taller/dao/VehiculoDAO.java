package com.taller.dao;

import com.taller.modelo.Cliente;
import com.taller.modelo.Vehiculo;
import com.taller.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Parte 2. Operaciones sobre vehículos. Complétala siguiendo el apartado 2.3
 * del enunciado.
 */
public class VehiculoDAO {

    public boolean insertar(Vehiculo v, String dniCliente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cliente c = em.createQuery("SELECT c FROM Cliente c WHERE c.dni = :dni", Cliente.class)
                    .setParameter("dni", dniCliente)
                    .getSingleResultOrNull();
            if (c == null) {
                em.getTransaction().rollback();
                return false;
            }
            c.addVehiculo(v);
            em.persist(v);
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

    public Vehiculo buscarPorMatricula(String matricula) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT v FROM Vehiculo v WHERE v.matricula = :matricula", Vehiculo.class)
                    .setParameter("matricula", matricula)
                    .getSingleResultOrNull();
        }
    }

    public List<Vehiculo> listarPorCliente(String dni) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT v FROM Vehiculo v WHERE v.cliente.dni = :dni ORDER BY v.matricula", Vehiculo.class)
                    .setParameter("dni", dni)
                    .getResultList();
        }
    }

    public boolean cambiarPropietario(String matricula, String dniNuevo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Vehiculo v = em.createQuery("SELECT v FROM Vehiculo v WHERE matricula = :matricula", Vehiculo.class)
                    .setParameter("matricula", matricula)
                    .getSingleResultOrNull();
            if (v == null) {
                em.getTransaction().rollback();
                return false;
            }
            Cliente c = em.createQuery("SELECT c FROM Cliente c WHERE c.dni = :dni", Cliente.class)
                    .setParameter("dni", dniNuevo)
                    .getSingleResultOrNull();
            if (c == null) {
                em.getTransaction().rollback();
                return false;
            }
            v.getCliente().getListaDeVehiculos().remove(v);
            c.addVehiculo(v);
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
}
