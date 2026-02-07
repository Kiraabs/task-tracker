package repository.command;

import exception.RepositoryCommandException;
import exception.TaskDescriptionReadException;
import repository.TaskRepository;

public class AddTaskCommand extends ArgsCommand<String> {
    public AddTaskCommand(String[] args) {
        super(args);
    }

    @Override
    protected void execute() throws RepositoryCommandException {
        var description = readDescription();
        if (description.isPresent()) {
            var status = readStatus();
            int id;
            if (status.isPresent()) {
                id = TaskRepository.INSTANCE.addTask(description.get(), status.get());
            }
            else {
                id = TaskRepository.INSTANCE.addTask(description.get());
            }
            onComplete("Задача добавлена [Id = " + id + "]");
        }
        else {
            throw new TaskDescriptionReadException();
        }
    }
}
