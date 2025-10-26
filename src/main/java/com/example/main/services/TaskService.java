package com.example.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.main.entities.Task;
import com.example.main.repositories.TaskRepository;


@Service
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	public Task createTask(Task task) {
		return taskRepository.save(task);
	}
	
	public List<Task> getAllTask(){
		return taskRepository.findAll();
	}
	
	public Optional<Task> getTaskById(Long id) {
		return taskRepository.findById(id);
	}
	
	public boolean deleteTask(Long id) {
		if(taskRepository.existsById(id)) {
			taskRepository.deleteById(id);
			return true;
		}
		return false;
	}
	
	public Task updateTask(long id,Task task) {
		Optional<Task> optionalTask= taskRepository.findById(id);
		
		if(optionalTask.isPresent()) {
			Task t = optionalTask.get();
			t.setTitle(task.getTitle());
			t.setCompleted(task.isCompleted());
			return taskRepository.save(t);
		}
		
		return null;
		
	}
	
}
