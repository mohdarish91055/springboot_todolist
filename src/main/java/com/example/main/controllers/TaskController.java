package com.example.main.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.main.entities.Task;
import com.example.main.services.TaskService;

@RestController
@RequestMapping("/api/task")
public class TaskController {

	private final TaskService taskService;
	
	public TaskController (TaskService taskService) {
		this.taskService = taskService;
	}
	
	//create the task
	@PostMapping
	public Task createTask(@RequestBody Task task) {
		return taskService.createTask(task);
	}
	
	
	//get the all task
	@GetMapping
	public List<Task> getAllTasks() {
		return taskService.getAllTask();
	}
	
	//get the task by id
	@GetMapping("/{id}")
	public Optional<Task> getTaskById(@PathVariable long id) {
		
		return taskService.getTaskById(id);
	
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Object> deleteTask(@PathVariable long id) {
		System.out.println(id);
		boolean deleted = taskService.deleteTask(id);
		return deleted? ResponseEntity.noContent().build() :ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable long id,@RequestBody Task task) {
		Task updatedTask= taskService.updateTask(id, task);
		if(updatedTask != null) {
			return ResponseEntity.ok(updatedTask);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	
	}

	
}
