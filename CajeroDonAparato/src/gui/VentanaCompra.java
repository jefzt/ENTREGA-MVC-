package src.gui;

import src.controlador.Coordinador;
import src.modelo.Procesos;
import src.modeloDTO.ClientesDTO;
import src.modeloDTO.ComprasDTO;
import src.modeloDTO.ProductosDTO;

import javax.swing.*;
import java.awt.*;

public class VentanaCompra extends JFrame {
    private Coordinador coordinador;

    private JTextField txtDocCliente;
    private JTextField txtCodProducto;
    private JTextField txtCantidad;
    private JTextArea txtResultado;

   
    private static VentanaCompra instancia = null;
    public static void abrir(Coordinador coordinador) {
        if (instancia == null) {
            instancia = new VentanaCompra(coordinador);
        }
        instancia.setVisible(true);
        instancia.toFront();
    }
  

    public VentanaCompra(Coordinador coordinador) {
        this.coordinador = coordinador;

        setTitle("Compras");
        setSize(550, 400);
        setLocationRelativeTo(null);

        initComponents();


        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                instancia = null;
            }
        });
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("SECCIÓN COMPRAS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblTitulo, BorderLayout.NORTH);


        JPanel panelCentral = new JPanel(new BorderLayout(15, 0));

        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS));

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        p1.add(new JLabel("Documento Cliente:"));
        txtDocCliente = new JTextField(12);
        txtDocCliente.setPreferredSize(new Dimension(120, 25));
        p1.add(txtDocCliente);
        panelCampos.add(p1);
        panelCampos.add(Box.createVerticalStrut(5));

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        p2.add(new JLabel("Codigo Producto:"));
        txtCodProducto = new JTextField(12);
        txtCodProducto.setPreferredSize(new Dimension(120, 25));
        p2.add(txtCodProducto);
        panelCampos.add(p2);
        panelCampos.add(Box.createVerticalStrut(5));

        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        p3.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField(5);
        txtCantidad.setPreferredSize(new Dimension(60, 25));
        p3.add(txtCantidad);
        panelCampos.add(p3);

        panelCentral.add(panelCampos, BorderLayout.WEST);

       
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));

        JButton btnRegistrar = new JButton("REGISTRAR");
        btnRegistrar.setMaximumSize(new Dimension(160, 28));
        btnRegistrar.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnLimpiar = new JButton("LIMPIAR");
        btnLimpiar.setMaximumSize(new Dimension(160, 28));
        btnLimpiar.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelBotones.add(btnRegistrar);
        panelBotones.add(Box.createVerticalStrut(5));
        panelBotones.add(btnLimpiar);
        panelBotones.add(Box.createVerticalStrut(15));

        JButton btnConsultarClientes = new JButton("CONSULTAR CLIENTES");
        btnConsultarClientes.setMaximumSize(new Dimension(160, 28));
        btnConsultarClientes.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnConsultarProductos = new JButton("CONSULTAR PRODUCTOS");
        btnConsultarProductos.setMaximumSize(new Dimension(160, 28));
        btnConsultarProductos.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnConsultarLista = new JButton("CONSULTAR LISTA");
        btnConsultarLista.setMaximumSize(new Dimension(160, 28));
        btnConsultarLista.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnStock = new JButton("STOCK");  
        btnStock.setMaximumSize(new Dimension(160, 28));
        btnStock.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelBotones.add(btnConsultarClientes);
        panelBotones.add(Box.createVerticalStrut(5));
        panelBotones.add(btnConsultarProductos);
        panelBotones.add(Box.createVerticalStrut(5));
        panelBotones.add(btnConsultarLista);
        panelBotones.add(Box.createVerticalStrut(5));
        panelBotones.add(btnStock);

        panelCentral.add(panelBotones, BorderLayout.EAST);

        panel.add(panelCentral, BorderLayout.CENTER);

    
        txtResultado = new JTextArea(5, 40);
        txtResultado.setEditable(false);
        txtResultado.setBorder(BorderFactory.createTitledBorder("Resultado"));
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(txtResultado);
        panel.add(scroll, BorderLayout.SOUTH);

        add(panel);

        
        btnRegistrar.addActionListener(e -> registrar());
        btnConsultarClientes.addActionListener(e -> consultarClientes());
        btnConsultarProductos.addActionListener(e -> consultarProductos());
        btnConsultarLista.addActionListener(e -> coordinador.abrirVentanaLista("compras"));
        btnLimpiar.addActionListener(e -> limpiar());
        btnStock.addActionListener(e -> mostrarStock()); 
    }

    private void registrar() {
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }

        String doc = txtDocCliente.getText().trim();
        String cod = txtCodProducto.getText().trim();
        int cantidad = Integer.parseInt(txtCantidad.getText().trim());

        ClientesDTO cliente = coordinador.getRelaciones().consultarCliente(doc);
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Cliente no existe");
            return;
        }

        ProductosDTO producto = coordinador.getRelaciones().consultarProducto(cod);
        if (producto == null) {
            JOptionPane.showMessageDialog(this, "Producto no existe");
            return;
        }

        ComprasDTO compra = Procesos.crearCompra(cliente, producto, cantidad);

        boolean exito = coordinador.getRelaciones().registrarCompra(doc, cod, cantidad);

        if (exito) {
            mostrarFactura(cliente, producto, compra);
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar compra");
        }
    }

    private void mostrarFactura(ClientesDTO cliente, ProductosDTO producto, ComprasDTO compra) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== FACTURA DE COMPRA ===\n\n");
        sb.append("Cliente: ").append(cliente.getNombreCompleto()).append("\n");
        sb.append("Tipo: ").append(cliente.getTipo().isEmpty() ? "Sin tipo" : cliente.getTipo()).append("\n");
        sb.append("Producto: ").append(producto.getNombre()).append("\n");
        sb.append("Cantidad: ").append(compra.getCantidad()).append("\n");
        sb.append("Valor Unitario: $").append(producto.getValorUnitario()).append("\n");
        sb.append("Total sin descuento: $").append(String.format("%.2f", compra.getTotal())).append("\n");
        sb.append(Procesos.getTextoDescuento(cliente)).append("\n");
        sb.append("Descuento: $").append(String.format("%.2f", compra.getDescuentoAplicado())).append("\n");
        sb.append("TOTAL A PAGAR: $").append(String.format("%.2f", compra.getTotalFinal())).append("\n");

        txtResultado.setText(sb.toString());
    }

    private void mostrarStock() {
        String cod = txtCodProducto.getText().trim();
        if (cod.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese código de producto para consultar stock");
            return;
        }

        int stock = coordinador.getRelaciones().consultarStockProducto(cod);
        if (stock >= 0) {
            JOptionPane.showMessageDialog(this, "Stock disponible: " + stock);
        } else {
            JOptionPane.showMessageDialog(this, "Producto no existe");
        }
    }

    private void consultarClientes() {
        coordinador.abrirVentanaLista("clientes");
    }

    private void consultarProductos() {
        coordinador.abrirVentanaLista("productos");
    }

    private void limpiar() {
        txtDocCliente.setText("");
        txtCodProducto.setText("");
        txtCantidad.setText("");
        txtResultado.setText("");
    }

    private boolean camposVacios() {
        return txtDocCliente.getText().trim().isEmpty() ||
               txtCodProducto.getText().trim().isEmpty() ||
               txtCantidad.getText().trim().isEmpty();
    }
}