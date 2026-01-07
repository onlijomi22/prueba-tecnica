package net.xiliosoft.prueba_tecnica.service;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;

import net.xiliosoft.prueba_tecnica.model.Task;
import net.xiliosoft.prueba_tecnica.repository.TaskRepository;

@Stateless
public class TaskService {
		
	@Inject
    private TaskRepository taskRepository;

    public void create(Task task) {
    	taskRepository.create(task);
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public void update(Task task) {
    	taskRepository.update(task);
    }

    public void delete(Long id) {
    	taskRepository.delete(id);
    }
	

}
