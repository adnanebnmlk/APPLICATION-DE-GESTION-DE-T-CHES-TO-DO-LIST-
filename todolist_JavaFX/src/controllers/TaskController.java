package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.ITaskDAO;
import models.Task;
import models.TaskDAOImpl;

import java.time.LocalDate;
import java.util.List;

public class TaskController {

    @FXML private TextField txtTitre;
    @FXML private TextArea txtDescription;
    @FXML private ComboBox<String> cmbStatut;
    @FXML private DatePicker dateEcheance;

    @FXML private TableView<Task> tableTaches;
    @FXML private TableColumn<Task, Integer> colId;
    @FXML private TableColumn<Task, String> colTitre;
    @FXML private TableColumn<Task, String> colDescription;
    @FXML private TableColumn<Task, String> colStatut;
    @FXML private TableColumn<Task, LocalDate> colEcheance;

    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;

    private ITaskDAO taskDAO = new TaskDAOImpl();
    private ObservableList<Task> taskList = FXCollections.observableArrayList();

    
    @FXML
    public void initialize() {
        
        cmbStatut.setItems(FXCollections.observableArrayList("EN_COURS", "TERMINEE"));
        cmbStatut.setValue("EN_COURS");

        
        colId.setCellValueFactory(new PropertyValueFactory<>("idTache"));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colEcheance.setCellValueFactory(new PropertyValueFactory<>("dateEcheance"));

        
        chargerTaches();

        
        tableTaches.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtTitre.setText(newSelection.getTitre());
                txtDescription.setText(newSelection.getDescription());
                cmbStatut.setValue(newSelection.getStatut());
                dateEcheance.setValue(newSelection.getDateEcheance());
            }
        });
    }

    
    private void chargerTaches() {
        taskList.clear();
        List<Task> tasks = taskDAO.getAllTasks();
        taskList.addAll(tasks);
        tableTaches.setItems(taskList);
    }

    // bouton Ajouter g
    @FXML
    private void handleAjouter() {
        if (txtTitre.getText().isEmpty() || dateEcheance.getValue() == null) {
            afficherAlerte("Erreur", "Le titre et la date d'échéance sont obligatoires !");
            return;
        }

        Task newTask = new Task(
            txtTitre.getText(),
            txtDescription.getText(),
            cmbStatut.getValue(),
            dateEcheance.getValue()
        );

        taskDAO.addTask(newTask);
        chargerTaches(); 
        viderFormulaire();
    }

    // bouton Modifier
    @FXML
    private void handleModifier() {
        Task selectedTask = tableTaches.getSelectionModel().getSelectedItem();
        if (selectedTask == null) {
            afficherAlerte("Sélection requise", "Veuillez sélectionner une tâche à modifier !");
            return;
        }

        selectedTask.setTitre(txtTitre.getText());
        selectedTask.setDescription(txtDescription.getText());
        selectedTask.setStatut(cmbStatut.getValue());
        selectedTask.setDateEcheance(dateEcheance.getValue());

        taskDAO.updateTask(selectedTask);
        chargerTaches(); // Rafraîchir le tableau
        viderFormulaire();
    }

    // Action du bouton Supprimer
    @FXML
    private void handleSupprimer() {
        Task selectedTask = tableTaches.getSelectionModel().getSelectedItem();
        if (selectedTask == null) {
            afficherAlerte("Sélection requise", "Veuillez sélectionner une tâche à supprimer !");
            return;
        }

        taskDAO.deleteTask(selectedTask.getIdTache());
        chargerTaches(); 
        viderFormulaire();
    }

    private void viderFormulaire() {
        txtTitre.clear();
        txtDescription.clear();
        cmbStatut.setValue("EN_COURS");
        dateEcheance.setValue(null);
        tableTaches.getSelectionModel().clearSelection();
    }

    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}