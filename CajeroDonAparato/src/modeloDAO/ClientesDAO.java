package src.modeloDAO;

import src.conexion.Conexion;
import src.modeloDTO.ClientesDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAO {
    
    public boolean guardar(ClientesDTO cliente) {
        String sql = "INSERT INTO clientes (documento, nombre, apellido, edad, telefono, tipo) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cliente.getDocumento());
            stmt.setString(2, cliente.getNombre());
            stmt.setString(3, cliente.getApellido());
            stmt.setInt(4, cliente.getEdad());
            stmt.setString(5, cliente.getTelefono());
            stmt.setString(6, cliente.getTipo());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error guardar cliente: " + e.getMessage());
            return false;
        }
    }
    
    public ClientesDTO buscarPorDocumento(String documento) {
        String sql = "SELECT * FROM clientes WHERE documento = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, documento);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                ClientesDTO c = new ClientesDTO();
                c.setDocumento(rs.getString("documento"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setEdad(rs.getInt("edad"));
                c.setTelefono(rs.getString("telefono"));
                c.setTipo(rs.getString("tipo"));
                return c;
            }
            
        } catch (SQLException e) {
            System.err.println("Error buscar cliente: " + e.getMessage());
        }
        return null;
    }
    
    public boolean actualizar(ClientesDTO cliente) {
        String sql = "UPDATE clientes SET nombre=?, apellido=?, edad=?, telefono=?, tipo=? WHERE documento=?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setInt(3, cliente.getEdad());
            stmt.setString(4, cliente.getTelefono());
            stmt.setString(5, cliente.getTipo());
            stmt.setString(6, cliente.getDocumento());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error actualizar cliente: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminar(String documento) {
        String sql = "DELETE FROM clientes WHERE documento = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, documento);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error eliminar cliente: " + e.getMessage());
            return false;
        }
    }
    
    public List<ClientesDTO> listarTodos() {
        List<ClientesDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ClientesDTO c = new ClientesDTO();
                c.setDocumento(rs.getString("documento"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setEdad(rs.getInt("edad"));
                c.setTelefono(rs.getString("telefono"));
                c.setTipo(rs.getString("tipo"));
                lista.add(c);
            }
            
        } catch (SQLException e) {
            System.err.println("Error listar clientes: " + e.getMessage());
        }
        return lista;
    }
}