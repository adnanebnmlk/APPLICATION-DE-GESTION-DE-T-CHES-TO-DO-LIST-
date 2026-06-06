package models;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnection {
    private static Connection connection;

    static {
        try {
            // Chargement du pilote JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Établissement de la connexion avec 'todolist_db'
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/todolist_db", "root", "");
            System.out.println("Connexion réussie à la base de données todolist_db !");
        } catch (Exception e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}