package exception;

public class TaskNotFoundException extends RuntimeException {
    public TaskNotFoundException() {
        super("Не удалось найти задачу по указанному идентификатору");
    }
}
