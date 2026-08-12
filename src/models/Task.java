package models;

public class Task {

    public enum TaskStatus{
        PENDING,
        RUNNING,
        COMPLETED,
        FAILED
    }

    private String id;
   private String taskName;
   private TaskStatus status;
   private long duration;

   public Task(String id, String taskName, TaskStatus status, long duration){
       this.id = id;
       this.taskName = taskName;
       this.status = status;
       this.duration = duration;
   }

    public String getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public TaskStatus getStatus(){
        return status;
    }

    public long getDuration() {
        return duration;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setDuration(long duration){
       this.duration = duration;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", taskName='" + taskName + '\'' +
                ", status=" + status +
                ", duration=" + duration + "s" +
                '}';
    }
}
