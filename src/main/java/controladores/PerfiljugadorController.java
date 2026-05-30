package controladores;

import entidades.Perfiljugador;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class PerfiljugadorController {
    private final EntityManagerFactory emf;

    public PerfiljugadorController() {
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Perfiljugador perfil) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(perfil);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al crear perfil", ex);
        } finally {
            em.close();
        }
    }

    public Perfiljugador findById(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Perfiljugador.class, id);
        } finally {
            em.close();
        }
    }

    public List<Perfiljugador> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Perfiljugador.findAll", Perfiljugador.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Perfiljugador perfil) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(perfil);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar perfil", ex);
        } finally {
            em.close();
        }
    }

    public void delete(Integer id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Perfiljugador perfil = em.find(Perfiljugador.class, id);
            if (perfil != null) em.remove(perfil);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar perfil", ex);
        } finally {
            em.close();
        }
    }

    public void deleteAll() {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.createNativeQuery("DELETE FROM perfiljugador").executeUpdate();
            em.createNativeQuery("ALTER TABLE BD_RL.perfiljugador AUTO_INCREMENT = 1").executeUpdate();
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar todos los perfiles", ex);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
