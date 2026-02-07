package repository.command;

import exception.RepositoryCommandException;
import exception.TaskNotFoundException;
import repository.TaskRepository;

public class MarkTaskCommand extends ArgsCommand<String> {
    public MarkTaskCommand(String[] args) {
        super(args);
    }

    @Override
    public void execute() throws RepositoryCommandException {
        var id = readId();
        var status = readStatus();
        if (id.isPresent() && status.isPresent()) {
            if (TaskRepository.INSTANCE.mark(id.get(), status.get())) {
                onComplete("Статус задачи обновлен");
            }
            else {
                throw new TaskNotFoundException();
            }
        }
        else {
            throw new RepositoryCommandException("Не удалось прочитать аргументы для обновления статуса задачи");
        }
    }
}
