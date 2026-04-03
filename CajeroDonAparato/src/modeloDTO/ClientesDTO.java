package src.modeloDTO;

public class ClientesDTO {
    private String documento;
    private String nombre;
    private String apellido;
    private int edad;
    private String telefono;
    private String tipo; 
    
    public ClientesDTO() {}
    
   
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    
    public double getDescuentoPorcentaje() {
        if (tipo == null || tipo.isEmpty()) return 0;
        switch(tipo.toUpperCase()) {
            case "A": return 0.40;
            case "B": return 0.20;
            case "C": return 0.10;
            default: return 0;
        }
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}