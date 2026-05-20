import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class TaskService {

    int currentId = 1;

    private ArrayList<Task> tasksList = new ArrayList<>();

    public void addTask(String description){
        Task newTask = new Task(currentId, description);
        tasksList.add(newTask);
        currentId++;

    }

    public Optional<Task> findTaskById(int id){
        for (Task task: tasksList) {
            if (task.getId() == id) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }

    // Optional is NOT the real object
    // Task is the real object inside it

    public Boolean updateTask(int id, String des){
        Optional<Task> task = findTaskById(id);
        if (task.isPresent()){
            Task task1 = task.get();
            task1.setDescription(des);
            task1.setUpdatedAt(LocalDateTime.now());
            return true;
        }
        return false;
    }

    public String deleteTask(int id){
        Optional<Task> task = findTaskById(id);
        if (task.isPresent()){
            Task taskToDelete = task.get();
            tasksList.remove(taskToDelete);
            return "Task is deleted successfully";
        }
       return "Id is not valid";

    }

    public List<Task> listTasks(){
        return tasksList;
    }

    public List<Task> listTasks(String status){
        ArrayList<Task> newList = new ArrayList<>();
        if(status == null) {
            return tasksList;
        }
        for (Task task:tasksList){
           if (task.getStatus().equals(status)) {
                newList.add(task);

           }
        }
        return newList;
    }


    // file
    public void file() throws IOException {

        Path path = Path.of("newJson.json");

        if (Files.notExists(path)) {
            Files.createFile(path);
            System.out.println("file created");
        } else {
            System.out.println("file already existed");
        }

        for(Task task: tasksList){
            
    }


}






}
