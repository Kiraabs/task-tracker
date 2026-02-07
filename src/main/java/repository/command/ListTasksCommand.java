package repository.command;

import exception.RepositoryCommandException;
import model.TaskModel;
import repository.TaskRepository;

import java.util.List;

public class ListTasksCommand extends RepositoryCommand<List<TaskModel>> {
    @Override
    public void execute() throws RepositoryCommandException {
        var list = TaskRepository.INSTANCE.list();
        onComplete(list);
    }
}
