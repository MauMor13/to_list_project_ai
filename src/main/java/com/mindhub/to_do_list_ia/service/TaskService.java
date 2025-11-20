package com.mindhub.to_do_list_ia.service;

import com.mindhub.to_do_list_ia.exception.NotFoundException;
import com.mindhub.to_do_list_ia.model.Task;
import com.mindhub.to_do_list_ia.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> listAll() {
        return repository.findAll();
    }

    public Task getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Task not found with id " + id));
    }

    public Task create(Task task) {
        return repository.save(task);
    }

    public Task update(Long id, Task task) {
        return repository.update(id, task).orElseThrow(() -> new NotFoundException("Task not found with id " + id));
    }

    public void delete(Long id) {
        // no-op if not present
        repository.delete(id);
    }
}

