package utils;

import java.io.Serializable;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import model.Dot;

@ApplicationScoped
public class DBManager implements Serializable {

    @PersistenceContext(unitName = "Data")
    private EntityManager em;

    @Transactional
    public boolean addPoint(Dot dot) {
        try {
            em.persist(dot);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Dot> getPoints() {
        return em.createQuery(
                "SELECT d FROM Dot d ORDER BY d.id DESC",
                Dot.class
        )
        .setMaxResults(50)
        .getResultList();
    }

    @Transactional
    public void clearPoints() {
        em.createQuery("DELETE FROM Dot").executeUpdate();
    }
}