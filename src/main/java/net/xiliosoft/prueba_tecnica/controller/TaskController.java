package net.xiliosoft.prueba_tecnica.controller;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

import net.xiliosoft.prueba_tecnica.model.Task;
import net.xiliosoft.prueba_tecnica.service.TaskService;

@Named("taskBean")
@ViewScoped
public class TaskController implements Serializable {

	
	 private Task task;
	    private List<Task> tasks;

	    @Inject
	    private TaskService taskService;

	    @PostConstruct
	    public void init() {
	        limpiar();
	        listar();
	    }

	    public void listar() {
	        tasks = taskService.findAll();
	    }

	    public void guardar() {
	        if (task.getId() == null) {
	            taskService.create(task);
	        } else {
	            taskService.update(task);
	        }
	        limpiar();
	        listar();
	    }

	    public void editar(Task task) {
	        this.task = task;
	    }

	    public void eliminar(Task task) {
	        taskService.delete(task.getId());
	        listar();
	    }

	    public void limpiar() {
	        task = new Task();
	    }
	    
	    public void completado(Task task) {
	        taskService.update(task);
	    }


	    public Task getTask() {
	        return task;
	    }

	    public List<Task> getTasks() {
	        return tasks;
	    }

		public void setTask(Task task) {
			this.task = task;
		}

		public void setTasks(List<Task> tasks) {
			this.tasks = tasks;
		}
	
	
}
