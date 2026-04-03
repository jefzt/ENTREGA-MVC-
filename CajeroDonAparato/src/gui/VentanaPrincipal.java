package src.gui;

import javax.swing.*;

import src.controlador.Coordinador;

import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private Coordinador coordinador;
    
    public VentanaPrincipal() {
        setTitle("DON APARATO - Tienda de Electrodomésticos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    public void setCoordinador(Coordinador c) {
        this.coordinador = c;
    }
    
    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        
        JLabel lblTitulo = new JLabel("BIENVENIDO A LA TIENDA DE ELECTRODOMESTICOS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        
        JLabel lblSubtitulo = new JLabel("\"DON APARATO\"", JLabel.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.BOLD, 15));
        
        JLabel lblInstruccion = new JLabel("Eliga la sección a la que desea ingresar", JLabel.CENTER);
        lblInstruccion.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JPanel panelTitulo = new JPanel(new GridLayout(3, 1, 10, 10));
        panelTitulo.add(lblTitulo);
        panelTitulo.add(lblSubtitulo);
        panelTitulo.add(lblInstruccion);
        
        panel.add(panelTitulo, BorderLayout.NORTH);
        
      
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 20, 0));
        
        JButton btnClientes = new JButton("<html><center>CLIENTES</center></html>");
        btnClientes.setFont(new Font("Arial", Font.BOLD, 14));
        btnClientes.setToolTipText("Para registrarse, actualizar, eliminar y consultar");
        
        JButton btnProductos = new JButton("<html><center>PRODUCTOS</center></html>");
        btnProductos.setFont(new Font("Arial", Font.BOLD, 14));
        btnProductos.setToolTipText("Registrar, consultar lista");
        
        JButton btnCompras = new JButton("<html><center>COMPRAS</center></html>");
        btnCompras.setFont(new Font("Arial", Font.BOLD, 14));
        btnCompras.setToolTipText("Realizar compras, consultar lista");
        
        panelBotones.add(btnClientes);
        panelBotones.add(btnProductos);
        panelBotones.add(btnCompras);
        
        panel.add(panelBotones, BorderLayout.CENTER);
        
        
        JPanel panelDesc = new JPanel(new GridLayout(1, 3, 20, 0));
        panelDesc.add(new JLabel("<html><center>Para registrarse,<br>actualizar, eliminar<br>y consultar</center></html>", JLabel.CENTER));
        panelDesc.add(new JLabel("<html><center>Registrar,<br>consultar lista</center></html>", JLabel.CENTER));
        panelDesc.add(new JLabel("<html><center>Realizar compras,<br>consultar lista</center></html>", JLabel.CENTER));
        
        panel.add(panelDesc, BorderLayout.SOUTH);
        
        add(panel);
        
       
        btnClientes.addActionListener(e -> coordinador.abrirVentanaCliente());
        btnProductos.addActionListener(e -> coordinador.abrirVentanaProducto());
        btnCompras.addActionListener(e -> coordinador.abrirVentanaCompra());
    }
}