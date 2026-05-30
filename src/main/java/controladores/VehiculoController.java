package controladores;

import entidades.Vehiculo;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class VehiculoController {
    private final EntityManagerFactory emf;

    public VehiculoController() {
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Vehiculo vehiculo) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(vehiculo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al crear vehiculo", ex);
        } finally {
            em.close();
        }
    }

    public Vehiculo findById(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Vehiculo.class, id);
        } finally {
            em.close();
        }
    }

    public List<Vehiculo> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createNamedQuery("Vehiculo.findAll", Vehiculo.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void update(Vehiculo vehiculo) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(vehiculo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al actualizar vehiculo", ex);
        } finally {
            em.close();
        }
    }

    public void delete(Integer id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Vehiculo vehiculo = em.find(Vehiculo.class, id);
            if (vehiculo != null) em.remove(vehiculo);
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar vehiculo", ex);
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
            em.createNativeQuery("DELETE FROM vehiculo").executeUpdate();
            em.createNativeQuery("ALTER TABLE BD_RL.vehiculo AUTO_INCREMENT = 1").executeUpdate();
            tx.commit();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Error al eliminar todos los vehiculos", ex);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) emf.close();
    }
}
