package com.example.todo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.dto.TaskRequest;
import com.example.todo.entity.Task;
import com.example.todo.exception.TaskNotFoundException;
import com.example.todo.repository.TaskRepository;

@Service
public class TaskService {
	private final TaskRepository taskRepository;
	
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task create(TaskRequest request) {
        Task t = new Task();
        t.setTitle(request.getTitle());
        t.setDescription(request.getDescription());
        if (request.getDone() != null) t.setDone(request.getDone());
        t.setDueDate(request.getDueDate());
        return taskRepository.save(t);
    }
    
    public List<Task> getAll(Boolean done) {
        if (done == null) return taskRepository.findAll();
        return taskRepository.findByDone(done);
    }
    
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
    
    public Task update(Long id, TaskRequest req) {
        Task t = getById(id);
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        if (req.getDone() != null) t.setDone(req.getDone());
        t.setDueDate(req.getDueDate());
        return taskRepository.save(t);
    }
    

    public Task patchDone(Long id, boolean done) {
        Task t = getById(id);
        t.setDone(done);
        return taskRepository.save(t);
    }

    public void delete(Long id) {
        if (!taskRepository.existsById(id)) throw new RuntimeException("Task not found: " + id);
        taskRepository.deleteById(id);
    }
}
