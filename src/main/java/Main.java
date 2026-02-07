import repository.command.*;

void main(String[] args) {
    args = new String[] {"show", "-id", "1"};
    if (args.length < 1) {
        System.out.println("Not enough args were passed");
    }
    else {
        String[] cmdArgs = Arrays.copyOfRange(args, 1, args.length);
        switch (args[0]) {
            case "show" -> new ShowTaskCommand(cmdArgs).performExecute();
            case "add" -> new AddTaskCommand(cmdArgs).performExecute();
            case "remove" -> new RemoveTaskCommand(cmdArgs).performExecute();
            case "update" -> new UpdateTaskCommand(cmdArgs).performExecute();
            case "mark" -> new MarkTaskCommand(cmdArgs).performExecute();
            case "list" -> new ListTasksCommand().performExecute();
            case "list-of" -> new ListOfTasksCommand(cmdArgs).performExecute();
            default -> System.out.println("Unrecognized command");
        }
        new CommitCommand().performExecute();
    }
}