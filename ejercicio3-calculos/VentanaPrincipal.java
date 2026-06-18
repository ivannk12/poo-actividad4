import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Esta clase denominada VentanaPrincipal define una interfaz grafica que recibe
 * un valor numerico y calcula su logaritmo neperiano y su raiz cuadrada,
 * gestionando con multiples catch las posibles excepciones.
 * @version 1.0/2026
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    Container contenedor;
    JLabel etiquetaValor, resultadoLogaritmo, resultadoRaiz, mensaje;
    JTextField campoValor;
    JButton calcular, limpiar;

    public VentanaPrincipal() {
        inicio();
        setTitle("Calculos Numericos");
        setSize(360, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etiquetaValor = new JLabel("Valor numerico:");
        etiquetaValor.setBounds(20, 20, 120, 23);
        campoValor = new JTextField();
        campoValor.setBounds(145, 20, 185, 23);

        calcular = new JButton("Calcular");
        calcular.setBounds(20, 55, 150, 28);
        calcular.addActionListener(this);

        limpiar = new JButton("Limpiar");
        limpiar.setBounds(180, 55, 150, 28);
        limpiar.addActionListener(this);

        resultadoLogaritmo = new JLabel("Logaritmo neperiano = ");
        resultadoLogaritmo.setBounds(20, 105, 320, 23);

        resultadoRaiz = new JLabel("Raiz cuadrada = ");
        resultadoRaiz.setBounds(20, 135, 320, 23);

        mensaje = new JLabel(" ");
        mensaje.setForeground(Color.RED);
        mensaje.setBounds(20, 170, 320, 40);

        contenedor.add(etiquetaValor);
        contenedor.add(campoValor);
        contenedor.add(calcular);
        contenedor.add(limpiar);
        contenedor.add(resultadoLogaritmo);
        contenedor.add(resultadoRaiz);
        contenedor.add(mensaje);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            try {
                double valor = Double.parseDouble(campoValor.getText());
                double log = CalculosNumericos.calcularLogaritmoNeperiano(valor);
                double raiz = CalculosNumericos.calcularRaizCuadrada(valor);
                resultadoLogaritmo.setText("Logaritmo neperiano = " + String.format("%.4f", log));
                resultadoRaiz.setText("Raiz cuadrada = " + String.format("%.4f", raiz));
                mensaje.setText(" ");
            } catch (NumberFormatException ex) {
                resultadoLogaritmo.setText("Logaritmo neperiano = ");
                resultadoRaiz.setText("Raiz cuadrada = ");
                mensaje.setText("El valor debe ser numerico.");
            } catch (ArithmeticException ex) {
                resultadoLogaritmo.setText("Logaritmo neperiano = ");
                resultadoRaiz.setText("Raiz cuadrada = ");
                mensaje.setText(ex.getMessage());
            }
        }
        if (evento.getSource() == limpiar) {
            campoValor.setText("");
            resultadoLogaritmo.setText("Logaritmo neperiano = ");
            resultadoRaiz.setText("Raiz cuadrada = ");
            mensaje.setText(" ");
        }
    }
}
