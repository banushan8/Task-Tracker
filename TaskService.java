import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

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


}
