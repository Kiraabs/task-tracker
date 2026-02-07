package repository.command;

import exception.RepositoryCommandException;
import exception.TaskIdReadException;
import exception.TaskNotFoundException;
import model.TaskModel;
import repository.TaskRepository;
import util.TasksPrinter;

public class ShowTaskCommand extends ArgsCommand<TaskModel> {
    public ShowTaskCommand(String[] args) {
        super(args);
    }

    @Override
    protected void execute() throws RepositoryCommandException {
        var id = readId();
        if (id.isPresent()) {
            var task = TaskRepository.INSTANCE.get(id.get());
            if (task.isPresent()) {
                onComplete(task.get());
            }
            else {
                throw new TaskNotFoundException();
            }
        }
        else {
            throw new TaskIdReadException();
        }
    }

    @Override
    protected void onComplete(TaskModel task) {
        TasksPrinter.printTask(task);
    }
}
