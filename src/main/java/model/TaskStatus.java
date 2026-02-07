package model;

import java.util.Optional;

public enum TaskStatus {
    TODO("Сделать"),
    PROGRESS("В процессе"),
    DONE("Готово");

    private final String label;

    TaskStatus(String label) {
        this.label = label;
    }

    public static Optional<TaskStatus> fromString(String str) {
        return switch (str) {
            case "--todo" -> Optional.of(TODO);
            case "--progress" -> Optional.of(PROGRESS);
            case "--done" -> Optional.of(DONE);
            default -> Optional.empty();
        };
    }

    @Override
    public String toString() {

        return label;
    }
}
