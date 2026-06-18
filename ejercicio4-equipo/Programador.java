/**
 * Esta clase denominada Programador modela un integrante de un equipo de
 * programadores que participara en una maraton de programacion. Un programador
 * cuenta con un nombre y apellidos.
 * @version 1.0/2026
 */
public class Programador {

    String nombre;     // Atributo que identifica el nombre de un programador
    String apellidos;  // Atributo que identifica los apellidos de un programador

    /**
     * Constructor de la clase Programador
     * @param nombre Nombre del programador
     * @param apellidos Apellidos del programador
     */
    Programador(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }
}
