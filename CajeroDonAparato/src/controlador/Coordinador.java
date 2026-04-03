package src.controlador;

import src.gui.VentanaCliente;
import src.gui.VentanaCompra;
import src.gui.VentanaFactura;
import src.gui.VentanaLista;
import src.gui.VentanaPrincipal;
import src.gui.VentanaProducto;

public class Coordinador {
    private VentanaPrincipal ventanaPrincipal;
    private Relaciones relaciones;

    public Coordinador() {
        this.relaciones = new Relaciones();
    }

    public void setVentanaPrincipal(VentanaPrincipal vp) {
        this.ventanaPrincipal = vp;
    }

    public void abrirVentanaCliente() {
        VentanaCliente.abrir(this);
    }

    public void abrirVentanaProducto() {
        VentanaProducto.abrir(this);
    }

    public void abrirVentanaCompra() {
        VentanaCompra.abrir(this);
    }

    public void abrirVentanaLista(String tipo) {
        VentanaLista.abrir(this, tipo);
    }

    public void abrirVentanaFactura(Object[] datosFactura) {
        VentanaFactura.abrir(this, datosFactura);
    }

    public Relaciones getRelaciones() {
        return relaciones;
    }
}