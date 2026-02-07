package util;

import model.TaskModel;

import java.util.List;

public class TasksPrinter {
    public static void printTasks(List<TaskModel> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("[]");
        }
        else {
            System.out.println("Id | Описание | Статус | Создана | Последнее обновление");
            for (TaskModel task : tasks) {
                System.out.println(task);
            }
        }
    }

    public static void printTask(TaskModel task) {
        System.out.println("Id | Описание | Статус | Создана | Последнее обновление");
        System.out.println(task);
    }
}
