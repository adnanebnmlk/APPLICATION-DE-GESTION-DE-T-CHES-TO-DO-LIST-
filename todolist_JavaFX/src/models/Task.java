package models;

import java.time.LocalDate;

public class Task {
    private int idTache;
    private String titre;
    private String description;
    private String statut;
    private LocalDate dateEcheance;

    // Constructeur sans ID 
    public Task(String titre, String description, String statut, LocalDate dateEcheance) {
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.dateEcheance = dateEcheance;
    }

    // Constructeur avec ID 
    public Task(int idTache, String titre, String description, String statut, LocalDate dateEcheance) {
        this.idTache = idTache;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.dateEcheance = dateEcheance;
    }

    // Getters et Setters
    public int getIdTache() { return idTache; }
    public void setIdTache(int idTache) { this.idTache = idTache; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDate getDateEcheance() { return dateEcheance; }
    public void setDateEcheance(LocalDate dateEcheance) { this.dateEcheance = dateEcheance; }
}