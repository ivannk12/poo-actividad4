/**
 * Esta clase denominada CalculosNumericos permite realizar dos calculos
 * matematicos: el logaritmo neperiano de un valor y la raiz cuadrada de un
 * valor. Si el valor no es valido se genera una excepcion aritmetica.
 * @version 1.0/2026
 */
public class CalculosNumericos {

    /**
     * Calcula el logaritmo neperiano de un valor numerico.
     * @param valor Valor al cual se le calculara el logaritmo neperiano
     * @return Logaritmo neperiano del valor
     * @throws ArithmeticException Si el valor no es positivo
     */
    static double calcularLogaritmoNeperiano(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un numero positivo");
        }
        return Math.log(valor);
    }

    /**
     * Calcula la raiz cuadrada de un valor numerico.
     * @param valor Valor al cual se le calculara la raiz cuadrada
     * @return Raiz cuadrada del valor
     * @throws ArithmeticException Si el valor no es positivo
     */
    static double calcularRaizCuadrada(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un numero positivo");
        }
        return Math.sqrt(valor);
    }
}
