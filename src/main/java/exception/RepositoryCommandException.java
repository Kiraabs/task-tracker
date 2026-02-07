package exception;

public class RepositoryCommandException extends RuntimeException {
    public RepositoryCommandException(String message) {
        super(message);
    }
}
