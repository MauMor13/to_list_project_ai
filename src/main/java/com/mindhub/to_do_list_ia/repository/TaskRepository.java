package com.mindhub.to_do_list_ia.repository;
import com.mindhub.to_do_list_ia.model.Task;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TaskRepository {
    private final Map<Long, Task> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Task> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idCounter.getAndIncrement());
            task.setCreatedAt(LocalDateTime.now());
        } else if (task.getCreatedAt() == null) {
            task.setCreatedAt(LocalDateTime.now());
        }
        store.put(task.getId(), task);
        return task;
    }

    public Optional<Task> update(Long id, Task task) {
        if (!store.containsKey(id)) return Optional.empty();
        task.setId(id);
        Task existing = store.get(id);
        if (task.getCreatedAt() == null) task.setCreatedAt(existing.getCreatedAt());
        store.put(id, task);
        return Optional.of(task);
    }

    public void delete(Long id) {
        store.remove(id);
    }
}

