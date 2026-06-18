import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz grafica que permite
 * crear un equipo de maraton de programacion y agregarle integrantes, validando
 * los campos y gestionando las excepciones correspondientes.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    Container contenedor;
    JLabel etNombreEquipo, etUniversidad, etLenguaje, etNombre, etApellidos;
    JTextField campoNombreEquipo, campoUniversidad, campoLenguaje, campoNombre, campoApellidos;
    JButton crearEquipo, agregar;
    JTextArea areaResultado;
    JScrollPane scroll;

    EquipoMaraton equipo; // Equipo actual sobre el que se trabaja

    public VentanaPrincipal() {
        inicio();
        setTitle("Equipo Maraton de Programacion");
        setSize(420, 470);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etNombreEquipo = new JLabel("Nombre del equipo:");
        etNombreEquipo.setBounds(20, 20, 150, 23);
        campoNombreEquipo = new JTextField();
        campoNombreEquipo.setBounds(180, 20, 210, 23);

        etUniversidad = new JLabel("Universidad:");
        etUniversidad.setBounds(20, 50, 150, 23);
        campoUniversidad = new JTextField();
        campoUniversidad.setBounds(180, 50, 210, 23);

        etLenguaje = new JLabel("Lenguaje:");
        etLenguaje.setBounds(20, 80, 150, 23);
        campoLenguaje = new JTextField();
        campoLenguaje.setBounds(180, 80, 210, 23);

        crearEquipo = new JButton("Crear equipo");
        crearEquipo.setBounds(20, 115, 370, 28);
        crearEquipo.addActionListener(this);

        etNombre = new JLabel("Nombre integrante:");
        etNombre.setBounds(20, 160, 150, 23);
        campoNombre = new JTextField();
        campoNombre.setBounds(180, 160, 210, 23);

        etApellidos = new JLabel("Apellidos integrante:");
        etApellidos.setBounds(20, 190, 160, 23);
        campoApellidos = new JTextField();
        campoApellidos.setBounds(180, 190, 210, 23);

        agregar = new JButton("Agregar integrante");
        agregar.setBounds(20, 225, 370, 28);
        agregar.addActionListener(this);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 270, 370, 150);

        contenedor.add(etNombreEquipo);
        contenedor.add(campoNombreEquipo);
        contenedor.add(etUniversidad);
        contenedor.add(campoUniversidad);
        contenedor.add(etLenguaje);
        contenedor.add(campoLenguaje);
        contenedor.add(crearEquipo);
        contenedor.add(etNombre);
        contenedor.add(campoNombre);
        contenedor.add(etApellidos);
        contenedor.add(campoApellidos);
        contenedor.add(agregar);
        contenedor.add(scroll);
    }

    private void mostrarEquipo() {
        String texto = "Equipo: " + equipo.nombreEquipo + "\n"
                     + "Universidad: " + equipo.universidad + "\n"
                     + "Lenguaje: " + equipo.lenguajeProgramacion + "\n"
                     + "Integrantes (" + equipo.tamanoEquipo + "/3):\n";
        for (int i = 0; i < equipo.tamanoEquipo; i++) {
            texto = texto + "  " + (i + 1) + ". "
                  + equipo.programadores[i].nombre + " "
                  + equipo.programadores[i].apellidos + "\n";
        }
        areaResultado.setText(texto);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == crearEquipo) {
            equipo = new EquipoMaraton(
                    campoNombreEquipo.getText(),
                    campoUniversidad.getText(),
                    campoLenguaje.getText());
            mostrarEquipo();
        }
        if (evento.getSource() == agregar) {
            if (equipo == null) {
                areaResultado.setText("Primero debe crear el equipo.");
                return;
            }
            try {
                String nombre = campoNombre.getText();
                String apellidos = campoApellidos.getText();
                EquipoMaraton.validarCampo(nombre);
                EquipoMaraton.validarCampo(apellidos);
                Programador programador = new Programador(nombre, apellidos);
                equipo.agregar(programador);
                mostrarEquipo();
                campoNombre.setText("");
                campoApellidos.setText("");
            } catch (Exception ex) {
                mostrarEquipo();
                areaResultado.append("\nExcepcion: " + ex.getMessage());
            }
        }
    }
}
