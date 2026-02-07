package repository.command;

import exception.RepositoryCommandException;

public abstract class RepositoryCommand {
    public void performExecute() {
        try {
            execute();
        } catch (RepositoryCommandException ex) {
            System.out.println("При выполнении команды произошла ошибка. " + ex.getMessage());
        }
    }

    protected abstract void execute() throws RepositoryCommandException;
}
