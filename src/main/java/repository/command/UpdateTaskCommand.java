package repository.command;

import exception.RepositoryCommandException;
import exception.TaskDescriptionReadException;
import exception.TaskIdReadException;
import exception.TaskNotFoundException;
import repository.TaskRepository;

public class UpdateTaskCommand extends ArgsCommand<String> {
    public UpdateTaskCommand(String[] args) {
        super(args);
    }

    @Override
    protected void execute() throws RepositoryCommandException {
        var id = readId();
        if (id.isPresent()) {
            var description = readDescription();
            if (description.isPresent()) {
                var status = readStatus();
                boolean updated;
                if (status.isPresent()) {
                    updated = TaskRepository.INSTANCE.update(id.get(), description.get(), status.get());
                }
                else {
                    updated = TaskRepository.INSTANCE.update(id.get(), description.get());
                }
                if (updated) {
                    onComplete("Задача обновлена");
                }
                else {
                    throw new TaskNotFoundException();
                }
            }
            else {
                throw new TaskDescriptionReadException();
            }
        }
        else {
            throw new TaskIdReadException();
        }
    }
}
