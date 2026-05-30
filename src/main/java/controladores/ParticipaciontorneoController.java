package controladores;

import entidades.Participaciontorneo;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class ParticipaciontorneoController {
    private final EntityManagerFactory emf;

    public ParticipaciontorneoController() {
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Participaciontorneo participacion) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(participacion);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al crear participacion", ex);
        } finally {
            em.close();
        }
    }

    public Participaciontorneo findById(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Participaciontorneo.class, id);
        } finally {
            em.close();
        }
    }

    public List<Participaciontorneo> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Participaciontorneo.findAll", Participaciontorneo.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Participaciontorneo participacion) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(participacion);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar participacion", ex);
        } finally {
            em.close();
        }
    }

    public void delete(Integer id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Participaciontorneo participacion = em.find(Participaciontorneo.class, id);
            if (participacion != null) em.remove(participacion);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar participacion", ex);
        } finally {
            em.close();
        }
    }

    public void deleteAll() {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.createNativeQuery("DELETE FROM participaciontorneo").executeUpdate();
            em.createNativeQuery("ALTER TABLE BD_RL.participaciontorneo AUTO_INCREMENT = 1").executeUpdate();
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar todas las participaciones", ex);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
