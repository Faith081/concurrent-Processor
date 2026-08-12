package services;

import models.Task;

class ProcessTaskWithThread extends Thread {
    private String task;

    public ProcessTaskWithThread(Task task){
        System.out.println("processing Task: " + task.getTaskName());
        task.setStatus(Task.TaskStatus.RUNNING);
        try {
            Thread.sleep(task.getDuration());
            task.setStatus(Task.TaskStatus.COMPLETED);
        }catch (InterruptedException e){
         task.setStatus(Task.TaskStatus.FAILED);
            System.out.println(task.getTaskName() + " " + "failed");
            Thread.currentThread().interrupt();
        }
    }
}
