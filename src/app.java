import models.Task;
import services.ProcessTaskWithCallable;
import services.ProcessTaskWithComputableFuture;
import services.ProcessTaskWithRunnable;

import javax.annotation.processing.Processor;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class app {
    public static void main(String[] args){

        ProcessTaskWithComputableFuture computableTask =
                new ProcessTaskWithComputableFuture();


        Task payroll = new Task(
                "T001",
                "Generate Payroll",
                Task.TaskStatus.PENDING,
                3000
        );

        Task email = new Task(
                "T002",
                "Send email",
                Task.TaskStatus.RUNNING,
                2000
        );

        Task backUp = new Task(
                "T003",
                "BackUp database",
                Task.TaskStatus.PENDING,
                2500
        );


        Task invoice = new Task(
                "T005",
                "Generate Invoice",
                Task.TaskStatus.PENDING,
                1500
        );
        System.out.println("Processing the Concurrent Tasks");

//   CompletableFuture<Void> executeTasks =
//           computableTask.handleTasks(
//                   payroll,
//                   email,
//                   backUp,
//                   invoice
//           );
//
//      executeTasks.join();
//
//        System.out.println("\nAll tasks completed!");
//
//        System.out.println(payroll);
//        System.out.println(email);
//        System.out.println(backUp);
//        System.out.println(invoice);
//
//


//        ProcessTaskWithRunnable runnableTask =
//                new ProcessTaskWithRunnable(email);
//
//        Thread thread = new Thread(runnableTask);
//
//        thread.start();


        ProcessTaskWithCallable taskWithCallable =
                new ProcessTaskWithCallable();

       Callable<String> callableTask =
               taskWithCallable.createTask(payroll);

       // futueTask act as a bridge, it used to do 2 tasks, acts as runnable and hold result that is produces by callable
        FutureTask<String> futureTask =
                new FutureTask<>(callableTask);

        Thread callableThread = new Thread(futureTask);

        callableThread.start();

        try {
            // .get() gives me the result of the callable, if it hasnt finish, wait until it finish
            String result = futureTask.get();
            System.out.println(result);
        }catch (InterruptedException | ExecutionException e){
          Thread.currentThread().interrupt();
            System.out.println(e.getMessage());
        }



    }
}
