package repository.command;

import exception.RepositoryCommandException;
import model.TaskModel;
import repository.TaskRepository;
import util.TasksPrinter;

import java.util.List;

public class ListTasksCommand extends RepositoryCallbackCommand<List<TaskModel>> {
    @Override
    public void execute() throws RepositoryCommandException {
        var list = TaskRepository.INSTANCE.list();
        onComplete(list);
    }

    @Override
    protected void onComplete(List<TaskModel> tasks) {
        TasksPrinter.printTasks(tasks);
    }
}
