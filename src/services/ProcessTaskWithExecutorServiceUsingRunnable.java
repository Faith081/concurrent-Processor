package services;
import models.Task;
import java.util.concurrent.ExecutorService;

public class ProcessTaskWithExecutorServiceUsingRunnable {

    private final ExecutorService executor;

    public ProcessTaskWithExecutorServiceUsingRunnable(ExecutorService executor){
        this.executor = executor;
    }

    public void executeTask(Task task){
        executor.execute(() ->{
            System.out.println("Processing task : " + " " + task.getTaskName());
            task.setStatus(Task.TaskStatus.RUNNING);
            try {
                Thread.sleep(task.getDuration());
                task.setStatus(Task.TaskStatus.COMPLETED);
            }catch (InterruptedException e){
                task.setStatus(Task.TaskStatus.FAILED);
                Thread.currentThread().interrupt();
            }
        });
    }
}
