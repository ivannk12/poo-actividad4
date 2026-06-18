import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz grafica que permite
 * ingresar los datos de un vendedor, verificar su edad y mostrar el resultado o
 * la excepcion generada.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    Container contenedor;
    JLabel etiquetaNombre, etiquetaApellidos, etiquetaEdad;
    JTextField campoNombre, campoApellidos, campoEdad;
    JButton verificar, limpiar;
    JTextArea areaResultado;
    JScrollPane scroll;

    public VentanaPrincipal() {
        inicio();
        setTitle("Verificacion de Vendedor");
        setSize(340, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etiquetaNombre = new JLabel("Nombre:");
        etiquetaNombre.setBounds(20, 20, 90, 23);
        campoNombre = new JTextField();
        campoNombre.setBounds(115, 20, 195, 23);

        etiquetaApellidos = new JLabel("Apellidos:");
        etiquetaApellidos.setBounds(20, 50, 90, 23);
        campoApellidos = new JTextField();
        campoApellidos.setBounds(115, 50, 195, 23);

        etiquetaEdad = new JLabel("Edad:");
        etiquetaEdad.setBounds(20, 80, 90, 23);
        campoEdad = new JTextField();
        campoEdad.setBounds(115, 80, 195, 23);

        verificar = new JButton("Verificar");
        verificar.setBounds(20, 115, 140, 28);
        verificar.addActionListener(this);

        limpiar = new JButton("Limpiar");
        limpiar.setBounds(170, 115, 140, 28);
        limpiar.addActionListener(this);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 155, 290, 140);

        contenedor.add(etiquetaNombre);
        contenedor.add(campoNombre);
        contenedor.add(etiquetaApellidos);
        contenedor.add(campoApellidos);
        contenedor.add(etiquetaEdad);
        contenedor.add(campoEdad);
        contenedor.add(verificar);
        contenedor.add(limpiar);
        contenedor.add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == verificar) {
            try {
                String n = campoNombre.getText();
                String a = campoApellidos.getText();
                int e = Integer.parseInt(campoEdad.getText());
                Vendedor vendedor = new Vendedor(n, a);
                vendedor.verificarEdad(e);
                areaResultado.setText("Vendedor valido:\n\n" + vendedor.imprimir());
            } catch (NumberFormatException ex) {
                areaResultado.setText("Error: la edad debe ser un numero entero.");
            } catch (IllegalArgumentException ex) {
                areaResultado.setText("Excepcion generada:\n\n" + ex.getMessage());
            }
        }
        if (evento.getSource() == limpiar) {
            campoNombre.setText("");
            campoApellidos.setText("");
            campoEdad.setText("");
            areaResultado.setText("");
        }
    }
}
