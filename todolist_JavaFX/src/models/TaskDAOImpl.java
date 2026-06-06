package models;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TaskDAOImpl implements ITaskDAO {

    // Ajouter une tâche 
    @Override
    public void addTask(Task task) {
        Connection connection = SingletonConnection.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO taches (titre, description, statut, date_echeance) VALUES (?, ?, ?, ?)"
            );
            ps.setString(1, task.getTitre());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getStatut());
            ps.setDate(4, Date.valueOf(task.getDateEcheance()));
            ps.executeUpdate();
            ps.close();
            System.out.println("Tâche ajoutée avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Récupérer toutes les tâches 
    @Override
    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        Connection connection = SingletonConnection.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM taches");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Task task = new Task(
                    rs.getInt("id_tache"),
                    rs.getString("titre"),
                    rs.getString("description"),
                    rs.getString("statut"),
                    rs.getDate("date_echeance").toLocalDate()
                );
                tasks.add(task);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tasks;
    }

    // Modifier
    @Override
    public void updateTask(Task task) {
        Connection connection = SingletonConnection.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement(
                "UPDATE taches SET titre=?, description=?, statut=?, date_echeance=? WHERE id_tache=?"
            );
            ps.setString(1, task.getTitre());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getStatut());
            ps.setDate(4, Date.valueOf(task.getDateEcheance()));
            ps.setInt(5, task.getIdTache());
            ps.executeUpdate();
            ps.close();
            System.out.println("Tâche modifiée avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Supprimer 
    @Override
    public void deleteTask(int idTache) {
        Connection connection = SingletonConnection.getConnection();
        try {
            PreparedStatement ps = connection.prepareStatement("DELETE FROM taches WHERE id_tache=?");
            ps.setInt(1, idTache);
            ps.executeUpdate();
            ps.close();
            System.out.println("Tâche supprimée avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}