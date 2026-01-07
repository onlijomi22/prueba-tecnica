package net.xiliosoft.prueba_tecnica.repository;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import net.xiliosoft.prueba_tecnica.model.Task;

@Stateless
public class TaskRepository {

	
	@PersistenceContext(unitName = "prueba-tecnica")
    private EntityManager em;

    public void create(Task task) {
        em.persist(task);
    }

    public Task findById(Long id) {
        return em.find(Task.class, id);
    }

    public List<Task> findAll() {
        return em.createQuery(
            "SELECT t FROM Task t ORDER BY t.createdAt DESC",
            Task.class
        ).getResultList();
    }

    public Task update(Task task) {
        return em.merge(task);
    }

    public void delete(Long id) {
        Task task = findById(id);
        if (task != null) {
            em.remove(task);
        }
    }
	
	
}
