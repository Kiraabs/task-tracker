package model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TaskModel {
    @JsonProperty
    private final int id;

    @JsonProperty
    private String description;

    @JsonProperty
    private TaskStatus status = TaskStatus.TODO;

    @JsonProperty
    private final LocalDateTime createdAt;

    @JsonProperty
    private LocalDateTime updatedAt;

    @JsonCreator
    private TaskModel(
        @JsonProperty("id") int id,
        @JsonProperty("description") String description,
        @JsonProperty("status") TaskStatus status,
        @JsonProperty("createdAt") String createdAt,
        @JsonProperty("updatedAt") String updatedAt
    ) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = LocalDateTime.parse(createdAt);
        this.updatedAt = LocalDateTime.parse(updatedAt);
    }

    public TaskModel(int id, String description) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id is <= 0");
        }
        this.id = id;
        this.description = description;
        validateDescription();
        createdAt = updatedAt = LocalDateTime.now();
    }

    public TaskModel(int id, String description, TaskStatus status) {
        this(id, description);
        this.status = status;
        validateStatus();
    }

    public int getId() {
        return id;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void updateStatus(TaskStatus status) {
        this.status = status;
        validateStatus();
        update();
    }

    public void changeDescription(String description) {
        this.description = description;
        validateDescription();
        update();
    }

    @Override
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm dd.MM.yyyy EEEE");
        return id + " | " + description + " | " + status + " | " + createdAt.format(format) + " | " + updatedAt.format(format);
    }

    private void validateDescription() {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is empty");
        }
    }

    private void validateStatus() {
        if (status == null) {
            throw new IllegalArgumentException("Status in null");
        }
    }

    private void update() {
        updatedAt = LocalDateTime.now();
    }
}
