package src.modeloDAO;

import src.conexion.Conexion;
import src.modeloDTO.ProductosDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductosDAO {
    
    public boolean guardar(ProductosDTO producto) {
        String sql = "INSERT INTO productos (codigo, nombre, valor_unitario) VALUES (?, ?, ?)";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, producto.getCodigo());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getValorUnitario());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error guardar producto: " + e.getMessage());
            return false;
        }
    }
    
    public ProductosDTO buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM productos WHERE codigo = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, codigo);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                ProductosDTO p = new ProductosDTO();
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setValorUnitario(rs.getDouble("valor_unitario"));
                return p;
            }
            
        } catch (SQLException e) {
            System.err.println("Error buscar producto: " + e.getMessage());
        }
        return null;
    }
    
    public List<ProductosDTO> listarTodos() {
        List<ProductosDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ProductosDTO p = new ProductosDTO();
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setValorUnitario(rs.getDouble("valor_unitario"));
                lista.add(p);
            }
            
        } catch (SQLException e) {
            System.err.println("Error listar productos: " + e.getMessage());
        }
        return lista;
    }
    
    // NUEVO MÉTODO ELIMINAR
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM productos WHERE codigo = ?";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, codigo);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error eliminar producto: " + e.getMessage());
            return false;
        }
    }
}