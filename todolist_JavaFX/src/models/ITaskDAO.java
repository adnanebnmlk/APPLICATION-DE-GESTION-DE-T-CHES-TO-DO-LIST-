package models;

import java.util.List;

public interface ITaskDAO {
    void addTask(Task task);         // Create
    List<Task> getAllTasks();       // Read
    void updateTask(Task task);      
    void deleteTask(int idTache);    
}