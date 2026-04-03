package src.modeloDTO;

public class ProductosDTO {
    private String codigo;
    private String nombre;
    private double valorUnitario;
    private int stock; 

    public ProductosDTO() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}