package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clasa DataBase este responsabila pentru gestionarea conexiunii la baza de date.
 * Ea se ocupa cu stabilirea conexiunii la baza de date si crearea unui obiect Statement 
 * pentru executarea interogarilor SQL.
 */
public class DataBase {

    private Connection connection;
    private Statement statement;

    /**
     * Constructorul clasei DataBase.
     * Incarca driverul MySQL JDBC si stabileste o conexiune la baza de date 
     * folosind datele de conectare specificate (localhost, utilizator root si fara parola).
     * De asemenea, creeaza un obiect Statement pentru executarea interogarilor.
     */
    public DataBase() {
        try {
            // Incarca driverul MySQL JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Stabileste conexiunea la baza de date
            this.connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
            
            // Creeaza un obiect Statement
            this.statement = connection.createStatement();
        } catch (ClassNotFoundException e) {
            System.err.println("Driverul JDBC nu a fost gasit: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Eroare la conectarea la baza de date: " + e.getMessage());
        }
    }

    /**
     * Obtine obiectul de conexiune la baza de date.
     * 
     * @return Obiectul de conexiune la baza de date
     */
    public Connection getConnection() {
        return this.connection;
    }

    /**
     * Obtine obiectul Statement folosit pentru a executa interogari SQL.
     * 
     * @return Obiectul Statement
     */
    public Statement getStatement() {
        return this.statement;
    }

    /**
     * Inchide resursele utilizate de aceasta clasa, adica Statement-ul si Conexiunea la baza de date.
     */
    public void close() {
        try {
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Eroare la inchiderea resurselor: " + e.getMessage());
        }
    }
}
