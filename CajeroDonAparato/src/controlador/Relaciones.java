package src.controlador;

import src.modelo.Procesos;
import src.modeloDAO.ClientesDAO;
import src.modeloDAO.ComprasDAO;
import src.modeloDAO.ProductosDAO;
import src.modeloDTO.ClientesDTO;
import src.modeloDTO.ComprasDTO;
import src.modeloDTO.ProductosDTO;

import java.util.List;

public class Relaciones {
    private ClientesDAO clientesDAO;
    private ProductosDAO productosDAO;
    private ComprasDAO comprasDAO;
    
    public Relaciones() {
        this.clientesDAO = new ClientesDAO();
        this.productosDAO = new ProductosDAO();
        this.comprasDAO = new ComprasDAO();
    }
    
    
    public boolean registrarCliente(ClientesDTO cliente) {
        return clientesDAO.guardar(cliente);
    }
    
    public ClientesDTO consultarCliente(String documento) {
        return clientesDAO.buscarPorDocumento(documento);
    }
    
    public boolean actualizarCliente(ClientesDTO cliente) {
        return clientesDAO.actualizar(cliente);
    }
    
    public boolean eliminarCliente(String documento) {
        return clientesDAO.eliminar(documento);
    }
    
    public List<ClientesDTO> listarClientes() {
        return clientesDAO.listarTodos();
    }
    
    
    public boolean registrarProducto(ProductosDTO producto) {
        return productosDAO.guardar(producto);
    }
    
    public ProductosDTO consultarProducto(String codigo) {
        return productosDAO.buscarPorCodigo(codigo);
    }
    
    public boolean eliminarProducto(String codigo) { 
        return productosDAO.eliminar(codigo);
    }
    
    public List<ProductosDTO> listarProductos() {
        return productosDAO.listarTodos();
    }
    
    public int consultarStockProducto(String codigo) { 
        ProductosDTO producto = productosDAO.buscarPorCodigo(codigo);
        if (producto != null) {
            return producto.getStock(); 
        } else {
            return -1;
        }
    }
    
    
    public boolean registrarCompra(String docCliente, String codProducto, int cantidad) {
        ClientesDTO cliente = clientesDAO.buscarPorDocumento(docCliente);
        if (cliente == null) {
            System.err.println("Cliente no existe");
            return false;
        }
        
        ProductosDTO producto = productosDAO.buscarPorCodigo(codProducto);
        if (producto == null) {
            System.err.println("Producto no existe");
            return false;
        }
        
        ComprasDTO compra = Procesos.crearCompra(cliente, producto, cantidad);
        return comprasDAO.guardar(compra);
    }
    
    public List<ComprasDTO> listarCompras() {
        return comprasDAO.listarTodas();
    }
    
    public List<ComprasDTO> listarComprasPorCliente(String documento) {
        return comprasDAO.buscarPorCliente(documento);
    }
    
    public Object[] obtenerDatosFactura(int idCompra) {
        return null;
    }
}