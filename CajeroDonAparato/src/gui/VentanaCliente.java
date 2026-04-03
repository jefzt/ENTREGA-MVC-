package src.gui;

import src.controlador.Coordinador;
import src.modeloDTO.ClientesDTO;

import javax.swing.*;
import java.awt.*;

public class VentanaCliente extends JFrame {
    private Coordinador coordinador;
    
    private JTextField txtDocumento;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JTextField txtTipo;

    
    private static VentanaCliente instancia = null;

    public static void abrir(Coordinador coordinador) {
        if (instancia == null) {  
            instancia = new VentanaCliente(coordinador);
            instancia.setVisible(true);

            instancia.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    instancia = null;
                }
            });
        } else {
            
            instancia.toFront();
            instancia.requestFocus();
        }
    }
  
    public VentanaCliente(Coordinador coordinador) {
        this.coordinador = coordinador;
        
        setTitle("Clientes");
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        
        JLabel lblTitulo = new JLabel("SECCIÓN DE CLIENTES", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        
        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        panelForm.add(new JLabel("Documento"));
        txtDocumento = new JTextField(10);
        panelForm.add(txtDocumento);
        
        panelForm.add(new JLabel("Nombre"));
        txtNombre = new JTextField(10);
        panelForm.add(txtNombre);
        
        panelForm.add(new JLabel("Apellido"));
        txtApellido = new JTextField(10);
        panelForm.add(txtApellido);
        
        panelForm.add(new JLabel("Edad"));
        txtEdad = new JTextField(5);
        panelForm.add(txtEdad);
        
        panelForm.add(new JLabel("Telefono"));
        txtTelefono = new JTextField(10);
        panelForm.add(txtTelefono);
        
        panelForm.add(new JLabel("Tipo (A,B,C)"));
        txtTipo = new JTextField(5);
        panelForm.add(txtTipo);
        
        panel.add(panelForm, BorderLayout.CENTER);
        
        
        JPanel panelBotones = new JPanel(new GridLayout(2, 3, 10, 10));
        
        JButton btnRegistrar = new JButton("REGISTRAR");
        JButton btnConsultar = new JButton("CONSULTAR");
        JButton btnActualizar = new JButton("ACTUALIZAR");
        JButton btnEliminar = new JButton("ELIMINAR");
        JButton btnLista = new JButton("LISTA");
        JButton btnLimpiar = new JButton("LIMPIAR");
        
        panelBotones.add(btnRegistrar);
        panelBotones.add(btnConsultar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLista);
        panelBotones.add(btnLimpiar);
        
        panel.add(panelBotones, BorderLayout.SOUTH);
        
        add(panel);
        
        
        btnRegistrar.addActionListener(e -> registrar());
        btnConsultar.addActionListener(e -> consultar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLista.addActionListener(e -> coordinador.abrirVentanaLista("clientes"));
        btnLimpiar.addActionListener(e -> limpiar());
    }
    
    private void registrar() {
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }
        
        ClientesDTO c = new ClientesDTO();
        c.setDocumento(txtDocumento.getText().trim());
        c.setNombre(txtNombre.getText().trim());
        c.setApellido(txtApellido.getText().trim());
        c.setEdad(Integer.parseInt(txtEdad.getText().trim()));
        c.setTelefono(txtTelefono.getText().trim());
        c.setTipo(txtTipo.getText().trim().toUpperCase());
        
        boolean exito = coordinador.getRelaciones().registrarCliente(c);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Cliente registrado exitosamente");
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar cliente");
        }
    }
    
    private void consultar() {
        String doc = txtDocumento.getText().trim();
        if (doc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese documento:");
            return;
        }
        
        ClientesDTO c = coordinador.getRelaciones().consultarCliente(doc);
        
        if (c != null) {
            txtNombre.setText(c.getNombre());
            txtApellido.setText(c.getApellido());
            txtEdad.setText(String.valueOf(c.getEdad()));
            txtTelefono.setText(c.getTelefono());
            txtTipo.setText(c.getTipo());
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado");
        }
    }
    
    private void actualizar() {
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }
        
        ClientesDTO c = new ClientesDTO();
        c.setDocumento(txtDocumento.getText().trim());
        c.setNombre(txtNombre.getText().trim());
        c.setApellido(txtApellido.getText().trim());
        c.setEdad(Integer.parseInt(txtEdad.getText().trim()));
        c.setTelefono(txtTelefono.getText().trim());
        c.setTipo(txtTipo.getText().trim().toUpperCase());
        
        boolean exito = coordinador.getRelaciones().actualizarCliente(c);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "Cliente actualizado");
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar");
        }
    }
    
    private void eliminar() {
        String doc = txtDocumento.getText().trim();
        if (doc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese documento");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Eliminar cliente " + doc + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = coordinador.getRelaciones().eliminarCliente(doc);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar");
            }
        }
    }
    
    private void limpiar() {
        txtDocumento.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        txtTipo.setText("");
    }
    
    private boolean camposVacios() {
        return txtDocumento.getText().trim().isEmpty() ||
               txtNombre.getText().trim().isEmpty() ||
               txtApellido.getText().trim().isEmpty() ||
               txtEdad.getText().trim().isEmpty() ||
               txtTelefono.getText().trim().isEmpty();
    }
}