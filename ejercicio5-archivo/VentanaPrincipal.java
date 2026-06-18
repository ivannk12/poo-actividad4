import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.*;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz grafica que permite
 * seleccionar un archivo de texto, leerlo mediante un flujo de bytes y mostrar
 * su contenido en pantalla, gestionando la excepcion de entrada/salida.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    Container contenedor;
    JLabel etiquetaRuta;
    JTextField campoRuta;
    JButton examinar, leer, limpiar;
    JTextArea areaContenido;
    JScrollPane scroll;

    public VentanaPrincipal() {
        inicio();
        setTitle("Lectura de Archivos");
        setSize(440, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etiquetaRuta = new JLabel("Archivo:");
        etiquetaRuta.setBounds(20, 20, 60, 23);
        campoRuta = new JTextField();
        campoRuta.setBounds(85, 20, 230, 23);

        examinar = new JButton("Examinar");
        examinar.setBounds(325, 20, 90, 23);
        examinar.addActionListener(this);

        leer = new JButton("Leer archivo");
        leer.setBounds(20, 55, 190, 28);
        leer.addActionListener(this);

        limpiar = new JButton("Limpiar");
        limpiar.setBounds(225, 55, 190, 28);
        limpiar.addActionListener(this);

        areaContenido = new JTextArea();
        areaContenido.setEditable(false);
        scroll = new JScrollPane(areaContenido);
        scroll.setBounds(20, 95, 395, 215);

        contenedor.add(etiquetaRuta);
        contenedor.add(campoRuta);
        contenedor.add(examinar);
        contenedor.add(leer);
        contenedor.add(limpiar);
        contenedor.add(scroll);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == examinar) {
            JFileChooser selector = new JFileChooser();
            if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                campoRuta.setText(selector.getSelectedFile().getAbsolutePath());
            }
        }
        if (evento.getSource() == leer) {
            try {
                LeerArchivo lector = new LeerArchivo();
                String contenido = lector.leer(campoRuta.getText());
                areaContenido.setText(contenido);
            } catch (IOException e) {
                areaContenido.setText("No se pudo leer el archivo.");
            }
        }
        if (evento.getSource() == limpiar) {
            campoRuta.setText("");
            areaContenido.setText("");
        }
    }
}
