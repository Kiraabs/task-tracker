package repository.command;

import exception.RepositoryCommandException;
import model.TaskModel;
import repository.TaskRepository;
import util.TasksPrinter;

import java.util.List;

public class ListOfTasksCommand extends ArgsCommand<List<TaskModel>> {
    public ListOfTasksCommand(String[] args) {
        super(args);
    }

    @Override
    public void execute() throws RepositoryCommandException {
        while (reader.hasNext()) {
            var status = readStatus();
            if (status.isPresent()) {
                var list = TaskRepository.INSTANCE.listOf(status.get());
                onComplete(list);
            }
            else {
                throw new RepositoryCommandException("Статус команды не распознан");
            }
        }
    }

    @Override
    protected void onComplete(List<TaskModel> tasks) {
        TasksPrinter.printTasks(tasks);
    }
}
