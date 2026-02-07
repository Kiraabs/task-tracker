package repository.command;

import exception.RepositoryCommandException;
import repository.TaskRepository;

public class CommitCommand extends RepositoryCommand<String> {
    @Override
    protected void execute() throws RepositoryCommandException {
        if (TaskRepository.INSTANCE.commit()) {
            onComplete("Изменения сохранены");
        }
        throw new RepositoryCommandException("Изменения не сохранены");
    }
}
