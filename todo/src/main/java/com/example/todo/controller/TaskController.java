package com.example.todo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.dto.TaskRequest;
import com.example.todo.entity.Task;
import com.example.todo.service.TaskService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	@PostMapping
    public Task create(@Valid @RequestBody TaskRequest req) {
        return taskService.create(req);
    }
	
    @GetMapping
    public List<Task> getAll(@RequestParam(required = false) Boolean done) {
        return taskService.getAll(done);
    }
    
    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id) {
        return taskService.getById(id);
    }
    

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody TaskRequest req) {
        return taskService.update(id, req);
    }
    

    @PatchMapping("/{id}/done")
    public Task markDone(@PathVariable Long id, @RequestParam boolean value) {
        return taskService.patchDone(id, value);
    }
    

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
    	taskService.delete(id);
    }
}
