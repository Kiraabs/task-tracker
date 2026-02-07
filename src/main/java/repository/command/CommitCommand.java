package repository.command;

import exception.RepositoryCommandException;
import repository.TaskRepository;

public class CommitCommand extends RepositoryCommand {
    @Override
    protected void execute() throws RepositoryCommandException {
        TaskRepository.INSTANCE.commit();
    }
}
