package repository.command;

import exception.RepositoryCommandException;

public abstract class RepositoryCommand<T> {
    public void performExecute() {
        try {
            onComplete(execute());
        } catch (RepositoryCommandException ex) {
            System.out.println("При выполнении команды произошла ошибка. " + ex.getMessage());
        }
    }

    protected abstract T execute() throws RepositoryCommandException;

    protected void onComplete(T result) {
        System.out.println(result);
    }
}
