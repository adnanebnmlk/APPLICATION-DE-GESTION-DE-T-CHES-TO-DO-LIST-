package models;

import java.util.List;

public class Test {
    public static void main(String[] args) {
    
        ITaskDAO taskDAO = new TaskDAOImpl();

        System.out.println("--- Test de récupération des tâches depuis la BD ---");
        
        
        List<Task> listeTaches = taskDAO.getAllTasks();

        
        if (listeTaches.isEmpty()) {
            System.out.println("Aucune tâche trouvée f la base de données.");
        } else {
            for (Task t : listeTaches) {
                System.out.println("ID: " + t.getIdTache() + 
                                   " | Titre: " + t.getTitre() + 
                                   " | Statut: " + t.getStatut() + 
                                   " | Échéance: " + t.getDateEcheance());
            }
        }
    }
}