package src.controlador;

import javax.swing.UIManager;

import src.gui.VentanaPrincipal;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        Coordinador coordinador = new Coordinador();    
    
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setCoordinador(coordinador);
        coordinador.setVentanaPrincipal(ventana);
        
        ventana.setVisible(true);
    }
}