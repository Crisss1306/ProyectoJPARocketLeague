package controladores;

import entidades.Jugador;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class JugadorController {
    private final EntityManagerFactory emf;

    public JugadorController() {
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Jugador jugador) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(jugador);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al crear jugador", ex);
        } finally {
            em.close();
        }
    }

    public Jugador findById(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Jugador.class, id);
        } finally {
            em.close();
        }
    }

    public List<Jugador> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Jugador.findAll", Jugador.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Jugador jugador) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(jugador);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar jugador", ex);
        } finally {
            em.close();
        }
    }

    public void delete(Integer id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Jugador jugador = em.find(Jugador.class, id);
            if (jugador != null) em.remove(jugador);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar jugador", ex);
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
            em.createNativeQuery("ALTER TABLE BD_RL.jugador AUTO_INCREMENT = 1").executeUpdate();
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar todos los jugadores", ex);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
