package com.kata.dao;

import com.kata.modelo.Juego;
import com.kata.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

public class JuegoDAO {

    // TODO 1 (INSERT): Pide un EntityManager, abre transacción, haz em.persist(obj), commit y cierra en finally.
    // (Lo dejamos con Object para que te sirva tanto para guardar Categoria como Juego)
    public void guardar(Object obj) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().begin();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    // TODO 2 (SELECT por ID): Pide un EntityManager y devuelve em.find(Juego.class, id). Cierra en finally.
    // (Para leer NO hace falta transacción)
    public Juego buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Juego.class, id);
        } finally {
            em.close();
        }
    }

    // TODO 3 (SELECT todos con JPQL): Pide em y haz:
    // em.createQuery("SELECT j FROM Juego j ORDER BY j.titulo", Juego.class).getResultList()
    public List<Juego> listarTodos() {
        return Collections.emptyList();
    }

    // TODO 4 (UPDATE): Abre transacción, busca con em.find(Juego.class, id).
    // Si existe (!= null), súmale extra al precio con setPrecio(...) y haz commit.
    // (Al estar dentro de la transacción, Hibernate lanza el UPDATE solo al hacer commit)
    public boolean subirPrecio(Long id, double extra) {
        return false;
    }

    // TODO 5 (DELETE): Abre transacción, busca con em.find(Juego.class, id).
    // Si existe (!= null), haz em.remove(j) y commit.
    public boolean eliminar(Long id) {
        return false;
    }
}
