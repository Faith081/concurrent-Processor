package services;

import models.Task;

import java.util.concurrent.CompletableFuture;

public class ProcessTaskWithComputableFuture {


    public CompletableFuture<Void> processTask(Task task){
     return CompletableFuture.runAsync(() ->{
         System.out.println("Processing Task : " + task.getTaskName());
         System.out.println("TaskId: " +task.getId());
         System.out.println("task state : " + task.getStatus());

         task.setStatus(Task.TaskStatus.RUNNING);
         try{
             Thread.sleep(task.getDuration());
             System.out.println("Task completed" + " " + task.getTaskName());
             task.setStatus(Task.TaskStatus.COMPLETED);

         }catch (InterruptedException e){
          task.setStatus(Task.TaskStatus.FAILED);
          Thread.currentThread().interrupt();
         }
     }) ;
    }



      public CompletableFuture<String> taskProcess(Task task){

         return CompletableFuture.supplyAsync(() ->{
            System.out.println("Processing Task : " + task.getTaskName());

            task.setStatus(Task.TaskStatus.RUNNING);
            try{
                Thread.sleep(task.getDuration());
                task.setStatus(Task.TaskStatus.COMPLETED);
                return "Task completed" + task.getTaskName() + " "
                + task.getId();
            }catch (InterruptedException e){
                task.setStatus(Task.TaskStatus.FAILED);
                Thread.currentThread().interrupt();
                return "Task failed" + task.getTaskName();
            }
        });


    }

    public void handleTask(Task task){
                 taskProcess(task)
                .thenAccept((result) -> {
                    System.out.println(result);
                });
    }


    public CompletableFuture<String> recreateTask(Task task){
     return taskProcess(task)
             .thenApply(result ->{
               return result.toUpperCase();
             });
    }

// Task... tasks this method will receive any number of tasks
    public CompletableFuture<Void> handleTasks(Task... tasks){
     // this hold multiple computable futures
        CompletableFuture<?>[] futures =
                // we are creating an array that can hold one computableFuture for each task
                new CompletableFuture<?>[tasks.length];

        for(int i = 0; i< tasks.length; i++) {
            futures[i] = taskProcess(tasks[i]);
        }
        return CompletableFuture.allOf(futures);
    };

}



