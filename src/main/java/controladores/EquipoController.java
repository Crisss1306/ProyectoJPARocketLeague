package controladores;

import entidades.Equipo;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class EquipoController {
    private final EntityManagerFactory emf;

    public EquipoController() {
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Equipo equipo) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(equipo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al crear equipo", ex);
        } finally {
            em.close();
        }
    }

    public Equipo findById(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Equipo.class, id);
        } finally {
            em.close();
        }
    }

    public List<Equipo> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Equipo.findAll", Equipo.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Equipo equipo) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(equipo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar equipo", ex);
        } finally {
            em.close();
        }
    }

    public void delete(Integer id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Equipo equipo = em.find(Equipo.class, id);
            if (equipo != null) em.remove(equipo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar equipo", ex);
        } finally {
            em.close();
        }
    }

    public void deleteAll() {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.createNativeQuery("DELETE FROM estadistica").executeUpdate();
            em.createNativeQuery("DELETE FROM inventario").executeUpdate();
            em.createNativeQuery("DELETE FROM perfiljugador").executeUpdate();
            em.createNativeQuery("DELETE FROM jugador").executeUpdate();
            em.createNativeQuery("DELETE FROM participaciontorneo").executeUpdate();
            em.createNativeQuery("DELETE FROM partida").executeUpdate();
            em.createNativeQuery("DELETE FROM equipo").executeUpdate();
            em.createNativeQuery("ALTER TABLE BD_RL.equipo AUTO_INCREMENT = 1").executeUpdate();
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar todos los equipos", ex);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
