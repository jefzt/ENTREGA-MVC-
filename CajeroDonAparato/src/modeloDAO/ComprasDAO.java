package src.modeloDAO;

import src.conexion.Conexion;
import src.modeloDTO.ComprasDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComprasDAO {
    
    public boolean guardar(ComprasDTO compra) {
        String sql = "INSERT INTO compras (documento_cliente, codigo_producto, cantidad, total, descuento_aplicado, total_final, fecha) VALUES (?, ?, ?, ?, ?, ?, NOW())";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, compra.getDocumentoCliente());
            stmt.setString(2, compra.getCodigoProducto());
            stmt.setInt(3, compra.getCantidad());
            stmt.setDouble(4, compra.getTotal());
            stmt.setDouble(5, compra.getDescuentoAplicado());
            stmt.setDouble(6, compra.getTotalFinal());
            
            boolean exito = stmt.executeUpdate() > 0;
            
            if (exito) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    compra.setIdCompra(rs.getInt(1));
                }
                rs.close();
            }
            
            return exito;
            
        } catch (SQLException e) {
            System.err.println("Error guardar compra: " + e.getMessage());
            return false;
        }
    }
    
    public List<ComprasDTO> listarTodas() {
        List<ComprasDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras ORDER BY fecha DESC";
        
        try (Connection conn = Conexion.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ComprasDTO c = new ComprasDTO();
                c.setIdCompra(rs.getInt("id_compra"));
                c.setDocumentoCliente(rs.getString("documento_cliente"));
                c.setCodigoProducto(rs.getString("codigo_producto"));
                c.setCantidad(rs.getInt("cantidad"));
                c.setTotal(rs.getDouble("total"));
                c.setDescuentoAplicado(rs.getDouble("descuento_aplicado"));
                c.setTotalFinal(rs.getDouble("total_final"));
                lista.add(c);
            }
            
        } catch (SQLException e) {
            System.err.println("Error listar compras: " + e.getMessage());
        }
        return lista;
    }
    
    public List<ComprasDTO> buscarPorCliente(String documentoCliente) {
        List<ComprasDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras WHERE documento_cliente = ? ORDER BY fecha DESC";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, documentoCliente);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                ComprasDTO c = new ComprasDTO();
                c.setIdCompra(rs.getInt("id_compra"));
                c.setDocumentoCliente(rs.getString("documento_cliente"));
                c.setCodigoProducto(rs.getString("codigo_producto"));
                c.setCantidad(rs.getInt("cantidad"));
                c.setTotal(rs.getDouble("total"));
                c.setDescuentoAplicado(rs.getDouble("descuento_aplicado"));
                c.setTotalFinal(rs.getDouble("total_final"));
                lista.add(c);
            }
            rs.close();
            
        } catch (SQLException e) {
            System.err.println("Error buscar compras cliente: " + e.getMessage());
        }
        return lista;
    }
}