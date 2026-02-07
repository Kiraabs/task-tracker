package repository.command;

import exception.RepositoryCommandException;
import exception.TaskIdReadException;
import exception.TaskNotFoundException;
import repository.TaskRepository;

public class RemoveTaskCommand extends ArgsCommand<String> {
    public RemoveTaskCommand(String[] args) {
        super(args);
    }

    @Override
    protected void execute() throws RepositoryCommandException {
        var id = readId();
        if (id.isPresent()) {
            if (TaskRepository.INSTANCE.remove(id.get())) {
                onComplete("Задача удалена");
            }
            else {
                throw new TaskNotFoundException();
            }
        }
        else {
            throw new TaskIdReadException();
        }
    }
}
