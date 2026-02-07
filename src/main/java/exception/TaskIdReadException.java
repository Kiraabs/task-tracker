package exception;

public class TaskIdReadException extends RuntimeException {
    public TaskIdReadException() {
        super("Не удалось прочитать идентификатор задачи");
    }
}
