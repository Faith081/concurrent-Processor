package services;
import models.Task;
import java.util.concurrent.Callable;

// Runnable handle a check operation naturally.

public class ProcessTaskWithCallable {

  public Callable<String> createTask(Task task){
       return () ->{
           System.out.println("Processing task : " + " " + task.getTaskName());
           task.setStatus(Task.TaskStatus.RUNNING);

           Thread.sleep(task.getDuration());
           task.setStatus(Task.TaskStatus.COMPLETED);
           return "Task processed successfully" + " " + task.getId() + " " + task.getTaskName();
       };
   }

}
