package src.gui;

import src.controlador.Coordinador;
import src.modeloDTO.ProductosDTO;

import javax.swing.*;
import java.awt.*;

public class VentanaProducto extends JFrame {
    private Coordinador coordinador;
    
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtValor;

    private static VentanaProducto instancia; 

    private VentanaProducto(Coordinador coordinador) {
        this.coordinador = coordinador;
        
        setTitle("Productos");
        setSize(500, 300);
        setLocationRelativeTo(null);
        
        initComponents();
    }

    public static void abrir(Coordinador coordinador) {
        if (instancia == null) {
            instancia = new VentanaProducto(coordinador);
            instancia.setVisible(true);
            instancia.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            instancia.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    instancia = null; 
                }
            });
        } else {
            instancia.toFront();
            instancia.requestFocus();
        }
    }
    
    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblTitulo = new JLabel("SECCIÓN DE PRODUCTOS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 10));
        panelForm.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        panelForm.add(txtCodigo);
        
        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);
        
        panelForm.add(new JLabel("Valor Unitario:"));
        txtValor = new JTextField();
        panelForm.add(txtValor);
        
        panel.add(panelForm, BorderLayout.CENTER);
        
        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnRegistrar = new JButton("REGISTRAR");
        JButton btnConsultar = new JButton("CONSULTAR");
        JButton btnLista = new JButton("LISTA");
        JButton btnLimpiar = new JButton("LIMPIAR");
        JButton btnEliminar = new JButton("ELIMINAR"); 
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnLista);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEliminar);
        
        panel.add(panelBotones, BorderLayout.SOUTH);
        
        add(panel);
        
        btnRegistrar.addActionListener(e -> registrar());
        btnConsultar.addActionListener(e -> consultar());
        btnLista.addActionListener(e -> coordinador.abrirVentanaLista("productos"));
        btnLimpiar.addActionListener(e -> limpiar());
        btnEliminar.addActionListener(e -> eliminar()); 
    }
    
    private void registrar() {
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }
        
        ProductosDTO p = new ProductosDTO();
        p.setCodigo(txtCodigo.getText().trim());
        p.setNombre(txtNombre.getText().trim());
        p.setValorUnitario(Double.parseDouble(txtValor.getText().trim()));
        
        boolean exito = coordinador.getRelaciones().registrarProducto(p);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Producto registrado");
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar");
        }
    }
    
    private void consultar() {
        String cod = txtCodigo.getText().trim();
        if (cod.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese código");
            return;
        }
        
        ProductosDTO p = coordinador.getRelaciones().consultarProducto(cod);
        
        if (p != null) {
            txtNombre.setText(p.getNombre());
            txtValor.setText(String.valueOf(p.getValorUnitario()));
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado");
        }
    }
    
    private void eliminar() {
        String cod = txtCodigo.getText().trim();
        if (cod.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese código del producto a eliminar");
            return;
        }
        
        boolean exito = coordinador.getRelaciones().eliminarProducto(cod);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Producto eliminado");
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo eliminar el producto");
        }
    }
    
    private void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtValor.setText("");
    }
    
    private boolean camposVacios() {
        return txtCodigo.getText().trim().isEmpty() ||
               txtNombre.getText().trim().isEmpty() ||
               txtValor.getText().trim().isEmpty();
    }
}