package repository.command;

import exception.RepositoryCommandException;

public abstract class RepositoryCallbackCommand<T> extends RepositoryCommand {
    protected void onComplete(T result) {
        System.out.println(result);
    }
}
