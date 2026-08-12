package services;

import models.Task;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class ProcessTaskWithExecutorServiceUsingCallable {

    private final ExecutorService executor;

    public ProcessTaskWithExecutorServiceUsingCallable(ExecutorService executor){
        this.executor = executor;
    }

    Future<String> createTask(Task task){
        return executor.submit(() ->{
            System.out.println("Processing task : " + " " + task.getTaskName());
            task.setStatus(Task.TaskStatus.RUNNING);

            Thread.sleep(task.getDuration());
            task.setStatus(Task.TaskStatus.COMPLETED);
            return "Task processed successfully" + " " + task.getId() + " " + task.getTaskName();

        });
    }

}
