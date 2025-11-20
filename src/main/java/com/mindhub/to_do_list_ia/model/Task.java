package com.mindhub.to_do_list_ia.model;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class Task {

    private LocalDateTime createdAt;
    private boolean completed;
    private String description;
    private String title;
    private Long id;

    public Task(Long id, String title, String description, boolean completed, LocalDateTime createdAt) {
        this.createdAt = createdAt;
        this.completed = completed;
        this.description = description;
        this.title = title;
        this.id = id;
    }
}






