package com.biblioteca.dao;

import com.biblioteca.modelo.Carnet;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

/**
 * DAO para la entidad Carnet (relación @OneToOne con Socio, Práctica UD2-04).
 */
public class CarnetDAO {

    public void insertar(Carnet c) {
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

    public Carnet buscarPorSocioId(Long socioId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Carnet> res = em.createQuery(
                    "SELECT c FROM Carnet c WHERE c.socio.id = :socioId", Carnet.class)
                    .setParameter("socioId", socioId)
                    .getResultList();
            return res.isEmpty() ? null : res.get(0);
        } finally {
            em.close();
        }
    }
}
