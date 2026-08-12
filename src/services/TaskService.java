package services;

import models.Task;

import java.util.List;

public class TaskService {

    // display a single task
    public void displayTask(Task task){
        System.out.println(task);
    }

    // display all tasks
    public void displayAllTasks(List<Task> task){
        task.forEach(System.out::println);
    }

    public void processTask(Task task){
        System.out.println("Processing Task:" + " " + task.getTaskName());
        task.setStatus(Task.TaskStatus.RUNNING);
        task.setStatus(Task.TaskStatus.COMPLETED);
    }


    public void processAllTask(List<Task> tasks){
       for(Task task : tasks){
           processTask(task);
       }
    }

    public void updateTask(Task task,  Task.TaskStatus status){
      task.setStatus(status);
    }

}
