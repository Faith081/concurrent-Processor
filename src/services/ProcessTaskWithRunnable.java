package services;
import models.Task;



public class ProcessTaskWithRunnable implements Runnable {
 private final Task task;

 public ProcessTaskWithRunnable(Task task){
     this.task = task;
 }

 @Override
    public void run(){
     System.out.println("Processing task: " + task.getTaskName());
     task.setStatus(Task.TaskStatus.RUNNING);

     try {
         Thread.sleep(task.getDuration());
         task.setStatus(Task.TaskStatus.COMPLETED);
     }catch (InterruptedException e){
         task.setStatus(Task.TaskStatus.FAILED);
         Thread.currentThread().interrupt();
     }
 }

}
