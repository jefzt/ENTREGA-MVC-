package src.gui;

import javax.swing.*;
import src.controlador.Coordinador;
import java.awt.*;

public class VentanaFactura extends JDialog {
    private Coordinador coordinador;
    
    
    private static VentanaFactura instancia = null;

    private VentanaFactura(Coordinador coordinador, Object[] datos) {
        this.coordinador = coordinador;
        
        setTitle("Factura");
        setSize(400, 500);
        setModal(true);
        setLocationRelativeTo(null);
        
        initComponents(datos);
    }

    public static void abrir(Coordinador coordinador, Object[] datos) {
        if (instancia == null || !instancia.isDisplayable()) {
            instancia = new VentanaFactura(coordinador, datos);
        }
        instancia.setVisible(true);
    }

    private void initComponents(Object[] datos) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblTitulo = new JLabel("FACTURA - DON APARATO", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.NORTH);
        
        JButton btnCerrar = new JButton("CERRAR");
        btnCerrar.addActionListener(e -> dispose());
        
        panel.add(btnCerrar, BorderLayout.SOUTH);
        
        add(panel);
    }
}