package src.modelo;

import src.modeloDTO.ClientesDTO;
import src.modeloDTO.ComprasDTO;
import src.modeloDTO.ProductosDTO;

public class Procesos {
    
    public static double calcularSubtotal(ProductosDTO producto, int cantidad) {
        return producto.getValorUnitario() * cantidad;
    }
    
    public static double calcularDescuento(double subtotal, ClientesDTO cliente) {
        return subtotal * cliente.getDescuentoPorcentaje();
    }
    
    public static double calcularTotalFinal(double subtotal, double descuento) {
        return subtotal - descuento;
    }
    
    public static String getTextoDescuento(ClientesDTO cliente) {
        double porcentaje = cliente.getDescuentoPorcentaje();
        if (porcentaje == 0) {
            return "No se le realiza descuento";
        }
        return String.format("Descuento del %.0f%%", porcentaje * 100);
    }
    
    public static ComprasDTO crearCompra(ClientesDTO cliente, ProductosDTO producto, int cantidad) {
        ComprasDTO compra = new ComprasDTO();
        compra.setDocumentoCliente(cliente.getDocumento());
        compra.setCodigoProducto(producto.getCodigo());
        compra.setCantidad(cantidad);
        
        double subtotal = calcularSubtotal(producto, cantidad);
        double descuento = calcularDescuento(subtotal, cliente);
        double totalFinal = calcularTotalFinal(subtotal, descuento);
        
        compra.setTotal(subtotal);
        compra.setDescuentoAplicado(descuento);
        compra.setTotalFinal(totalFinal);
        
        return compra;
    }
}