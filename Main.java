import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main{

    public static void main(String[] args){
        TaskService taskService = new TaskService();
        taskService.addTask("banushan");
        List<Task> task= taskService.listTasks();
        System.out.println(task.toString());

    }

}