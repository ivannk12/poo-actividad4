/**
 * Esta clase denominada Vendedor modela un vendedor que tiene como atributos un
 * nombre, apellidos y una edad. La edad se valida mediante el lanzamiento de
 * excepciones de tipo IllegalArgumentException.
 * @version 1.0/2026
 */
public class Vendedor {

    String nombre;     // Atributo que identifica el nombre de un vendedor
    String apellidos;  // Atributo que identifica los apellidos de un vendedor
    int edad;          // Atributo que identifica la edad de un vendedor

    /**
     * Constructor de la clase Vendedor
     * @param nombre Nombre del vendedor
     * @param apellidos Apellidos del vendedor
     */
    Vendedor(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    /**
     * Devuelve los datos del vendedor en una cadena de texto.
     * @return Cadena con los valores de los atributos del vendedor
     */
    String imprimir() {
        return "Nombre del vendedor = " + nombre + "\n"
             + "Apellidos del vendedor = " + apellidos + "\n"
             + "Edad del vendedor = " + edad;
    }

    /**
     * Verifica que la edad de un vendedor sea apropiada. Si no lo es, se generan
     * las excepciones correspondientes.
     * @param edad Edad a verificar
     * @throws IllegalArgumentException Si la edad es menor a 18, negativa o mayor a 120
     */
    void verificarEdad(int edad) {
        if (edad < 18) { // El vendedor debe tener una edad mayor de 18 anios
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 anios.");
        }
        if (edad >= 0 && edad <= 120) { // La edad debe estar entre 0 y 120
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120.");
        }
    }
}
