/**
 * Esta clase denominada PruebaExcepciones lanza diferentes excepciones en
 * situaciones especificas del programa. Los mensajes que se generan ayudan a
 * identificar la porcion de codigo que se ejecuto o no.
 * @version 1.0/2026
 */
public class PruebaExcepciones {

    /**
     * Ejecuta dos bloques try/catch/finally que generan y capturan excepciones.
     * En lugar de imprimir en consola, devuelve el texto producido para
     * mostrarlo en la interfaz grafica.
     * @return Cadena con la traza de ejecucion del programa
     */
    String ejecutar() {
        String salida = "";

        // Primer bloque try
        try {
            salida = salida + "Ingresando al primer try\n";
            int cero = 0;
            double cociente = 10000 / cero; // Se lanza una excepcion
            salida = salida + "Despues de la division: " + cociente + "\n";
        } catch (ArithmeticException e) { // Se captura la excepcion
            salida = salida + "Division por cero\n";
        } finally {
            // La sentencia finally siempre se ejecuta, ocurra o no una excepcion
            salida = salida + "Ingresando al primer finally\n";
        }

        // Segundo bloque try
        try {
            salida = salida + "Ingresando al segundo try\n";
            Object objeto = null;
            objeto.toString(); // Se lanza una excepcion
            salida = salida + "Imprimiendo objeto\n";
        } catch (ArithmeticException e) { // La excepcion lanzada no es de este tipo
            salida = salida + "Division por cero\n";
        } catch (Exception e) { // Se captura la excepcion
            salida = salida + "Ocurrio una excepcion\n";
        } finally {
            salida = salida + "Ingresando al segundo finally\n";
        }

        return salida;
    }
}
