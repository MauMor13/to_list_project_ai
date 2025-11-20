package com.mindhub.to_do_list_ia.controller;
import com.mindhub.to_do_list_ia.model.Task;
import com.mindhub.to_do_list_ia.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    /**
     * Obtiene todas las tareas.
     *
     * @return Lista de {@link Task} con código HTTP 200 (OK).
     */
    @GetMapping
    public List<Task> listAllTasks() {
        return service.listAll();
    }

    /**
     * Devuelve una tarea por su id.
     *
     * @param id Identificador de la tarea (PathVariable).
     * @return {@code ResponseEntity<Task>} con la tarea y HTTP 200 (OK) si existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    /**
     * Crea una nueva tarea.
     *
     * @param task {@link Task} enviado en el cuerpo de la petición (RequestBody).
     * @return {@code ResponseEntity<Task>} con la tarea creada y HTTP 201 (Created).
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task created = service.create(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Actualiza una tarea existente.
     *
     * @param id Identificador de la tarea (PathVariable).
     * @param task {@link Task} con los datos a actualizar (RequestBody).
     * @return {@code ResponseEntity<Task>} con la tarea actualizada y HTTP 200 (OK).
     */
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        return ResponseEntity.ok(service.update(id, task));
    }

    /**
     * Elimina una tarea por id.
     *
     * @param id Identificador de la tarea (PathVariable).
     * @return {@code ResponseEntity<Void>} con HTTP 204 (No Content) si la eliminación fue exitosa.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
