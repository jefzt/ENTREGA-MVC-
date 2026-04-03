package src.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/don_aparato";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✓ Conexión a BD exitosa");
            return conn;
        } catch (SQLException e) {
            System.err.println("✗ Fallo conexión: " + e.getMessage());
            return null; 
        }
    }
}