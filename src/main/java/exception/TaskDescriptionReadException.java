package exception;

public class TaskDescriptionReadException extends RuntimeException {
    public TaskDescriptionReadException() {
        super("Не удалось прочитать описание задачи");
    }
}
