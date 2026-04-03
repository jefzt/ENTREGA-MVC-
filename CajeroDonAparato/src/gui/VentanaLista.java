package src.gui;

import src.controlador.Coordinador;
import src.modeloDTO.ClientesDTO;
import src.modeloDTO.ComprasDTO;
import src.modeloDTO.ProductosDTO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaLista extends JFrame {
    private Coordinador coordinador;
    private String tipo;
    private JTextArea txtArea;

    
    private static VentanaLista instancia = null;

    private VentanaLista(Coordinador coordinador, String tipo) {
        this.coordinador = coordinador;
        this.tipo = tipo;

        setTitle("Lista de " + tipo.toUpperCase());
        setSize(600, 400);
        setLocationRelativeTo(null);

        initComponents();
        cargarDatos();
    }

    public static void abrir(Coordinador coordinador, String tipo) {
        if (instancia == null || !instancia.isDisplayable()) {
            instancia = new VentanaLista(coordinador, tipo);
        }
        instancia.setVisible(true);
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitulo = new JLabel("LISTA DE " + tipo.toUpperCase(), JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(lblTitulo, BorderLayout.NORTH);

        txtArea = new JTextArea();
        txtArea.setEditable(false);
        txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(txtArea);
        panel.add(scroll, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("CERRAR");
        btnCerrar.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnCerrar);
        panel.add(panelBoton, BorderLayout.SOUTH);

        add(panel);
    }

    private void cargarDatos() {
        StringBuilder sb = new StringBuilder();

        switch(tipo) {
            case "clientes":
                List<ClientesDTO> clientes = coordinador.getRelaciones().listarClientes();
                sb.append(String.format("%-15s %-15s %-15s %-5s %-15s %-5s\n",
                    "DOCUMENTO", "NOMBRE", "APELLIDO", "EDAD", "TELEFONO", "TIPO"));
                sb.append("--------------------------------------------------------------------------------\n");
                for (ClientesDTO c : clientes) {
                    sb.append(String.format("%-15s %-15s %-15s %-5d %-15s %-5s\n",
                        c.getDocumento(), c.getNombre(), c.getApellido(),
                        c.getEdad(), c.getTelefono(), c.getTipo()));
                }
                break;

            case "productos":
                List<ProductosDTO> productos = coordinador.getRelaciones().listarProductos();
                sb.append(String.format("%-15s %-30s %-15s\n", "CODIGO", "NOMBRE", "VALOR UNITARIO"));
                sb.append("--------------------------------------------------------------------\n");
                for (ProductosDTO p : productos) {
                    sb.append(String.format("%-15s %-30s $%-14.2f\n",
                        p.getCodigo(), p.getNombre(), p.getValorUnitario()));
                }
                break;

            case "compras":
                List<ComprasDTO> compras = coordinador.getRelaciones().listarCompras();
                sb.append(String.format("%-5s %-15s %-15s %-5s %-12s %-12s %-12s\n",
                    "ID", "DOC CLIENTE", "COD PRODUCTO", "CANT", "TOTAL", "DESCUENTO", "TOTAL FINAL"));
                sb.append("----------------------------------------------------------------------------------------\n");
                for (ComprasDTO c : compras) {
                    sb.append(String.format("%-5d %-15s %-15s %-5d $%-11.2f $%-11.2f $%-11.2f\n",
                        c.getIdCompra(), c.getDocumentoCliente(), c.getCodigoProducto(),
                        c.getCantidad(), c.getTotal(), c.getDescuentoAplicado(), c.getTotalFinal()));
                }
                break;
        }

        txtArea.setText(sb.toString());
    }
}