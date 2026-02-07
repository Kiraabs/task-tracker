package repository.command;

import model.TaskStatus;

import java.util.Optional;
import java.util.Scanner;

public abstract class ArgsCommand<T> extends RepositoryCallbackCommand<T> {
    protected final Scanner reader;

    public ArgsCommand(String[] args) {
        reader = new Scanner(String.join(" ", args));
    }

    protected final Optional<Integer> readId() {
        if (reader.hasNext() && reader.next().equals("-id") && reader.hasNextInt()) {
            return Optional.of(reader.nextInt());
        }
        return Optional.empty();
    }

    protected final Optional<String> readDescription() {
        if (reader.hasNext() && reader.next().equals("-d") && reader.hasNext()) {
            reader.useDelimiter("(?=--)");
            String description = reader.next().replace("\"", "").trim();
            return description.describeConstable();
        }
        return Optional.empty();
    }

    protected final Optional<TaskStatus> readStatus() {
        if (reader.hasNext()) {
            return TaskStatus.fromString(reader.next());
        }
        return Optional.empty();
    }
}
