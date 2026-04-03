package src.conexion;

import java.sql.Connection;
import java.sql.SQLException;

public class VerificarConexion {
    public static void main(String[] args) {
        try (Connection conn = Conexion.getConexion()) {
            if (conn != null) {
                System.out.println("✓ Conexión a BD exitosa");
            }
        } catch (SQLException e) {
            System.out.println("✗ Fallo conexión: " + e.getMessage());
        }
    }
}