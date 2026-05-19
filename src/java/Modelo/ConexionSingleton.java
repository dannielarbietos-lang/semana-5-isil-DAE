package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSingleton {
    
    private static final String URL = "jdbc:mysql://localhost:3306/semana2";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection connection = null;

    private ConexionSingleton() {
        // Constructor privado para el patrón Singleton
    }

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexión exitosa a la base de datos.");
            } catch (SQLException e) {
                System.err.println("Error al conectar a la base de datos.");
                e.printStackTrace();
                throw e; // Relanza la excepción
            }
        }
        return connection;
    }

    // En una aplicación web, la conexión se cierra al apagar el servidor o
    // al usar un Pool de Conexiones. Para este Singleton, se mantiene la función.
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión.");
                e.printStackTrace();
            }
        }
    }
}