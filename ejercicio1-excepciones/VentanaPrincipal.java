import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz grafica que
 * ejecuta el programa de prueba de excepciones y muestra en pantalla la traza
 * de ejecucion de los bloques try/catch/finally.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    Container contenedor;
    JLabel titulo;
    JTextArea areaResultado;
    JScrollPane scroll;
    JButton ejecutar, limpiar;

    public VentanaPrincipal() {
        inicio();
        setTitle("Prueba de Excepciones");
        setSize(360, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        titulo = new JLabel();
        titulo.setText("Resultado de la ejecucion:");
        titulo.setBounds(20, 15, 250, 23);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 45, 320, 180);

        ejecutar = new JButton();
        ejecutar.setText("Ejecutar programa");
        ejecutar.setBounds(20, 240, 180, 28);
        ejecutar.addActionListener(this);

        limpiar = new JButton();
        limpiar.setText("Limpiar");
        limpiar.setBounds(210, 240, 130, 28);
        limpiar.addActionListener(this);

        contenedor.add(titulo);
        contenedor.add(scroll);
        contenedor.add(ejecutar);
        contenedor.add(limpiar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == ejecutar) {
            PruebaExcepciones prueba = new PruebaExcepciones();
            areaResultado.setText(prueba.ejecutar());
        }
        if (evento.getSource() == limpiar) {
            areaResultado.setText("");
        }
    }
}
