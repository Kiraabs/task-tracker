package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import model.TaskModel;
import model.TaskStatus;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public enum TaskRepository {
    INSTANCE;

    private int indexer = 0;
    private List<TaskModel> tasks = new ArrayList<>();

    TaskRepository() {
        restore();
    }

    public int addTask(String description) {
        tasks.add(new TaskModel(++indexer, description));
        return indexer;
    }

    public int addTask(String description, TaskStatus status) {
        tasks.add(new TaskModel(++indexer, description, status));
        return indexer;
    }

    public boolean update(int id, String description) {
        var task = get(id);
        if (task.isPresent()) {
            task.get().changeDescription(description);
            return true;
        }
        return false;
    }

    public boolean update(int id, String description, TaskStatus status) {
        var task = get(id);
        if (task.isPresent()) {
            task.get().changeDescription(description);
            task.get().updateStatus(status);
            return true;
        }
        return false;
    }

    public boolean remove(int id) {
        return tasks.removeIf(i -> i.getId() == id);
    }

    public boolean mark(int id, TaskStatus status) {
        var task = get(id);
        if (task.isPresent()) {
            task.get().updateStatus(status);
            return true;
        }
        return false;
    }

    public Optional<TaskModel> get(int id) {
        return tasks.stream().filter(i -> i.getId() == id).findFirst();
    }

    public List<TaskModel> list() {
        return tasks;
    }

    public List<TaskModel> listOf(TaskStatus status) {
        return tasks.stream().filter(i -> i.getStatus() == status).toList();
    }

    public boolean commit() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        try {
            RepositoryHelper.save(mapper.writeValueAsString(tasks));
            return true;
        }
        catch (IOException ex) {
            System.out.println(ex.getMessage());
            return false;
        }
    }

    private void restore() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            String data = RepositoryHelper.load();
            tasks = mapper.readValue(data, new TypeReference<>(){});
            if (!tasks.isEmpty()) {
                indexer = tasks.getLast().getId();
            }
        }
        catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
