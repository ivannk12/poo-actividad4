/**
 * Esta clase denominada EquipoMaraton modela un equipo de programadores que
 * participara en una maraton de programacion. Un equipo cuenta con un nombre, la
 * universidad a la que pertenece, el lenguaje de programacion que utilizara, el
 * tamanio del equipo y un array de programadores (maximo tres).
 * @version 1.0/2026
 */
public class EquipoMaraton {

    String nombreEquipo;          // Nombre del equipo de la maraton
    String universidad;           // Universidad a la que pertenece el equipo
    String lenguajeProgramacion;  // Lenguaje de programacion que utilizara
    Programador[] programadores;  // Programadores que conforman el equipo
    int tamanoEquipo;             // Tamanio actual del equipo

    /**
     * Constructor de la clase EquipoMaraton
     * @param nombreEquipo Nombre del equipo
     * @param universidad Universidad a la que pertenece el equipo
     * @param lenguajeProgramacion Lenguaje de programacion que utilizara
     */
    EquipoMaraton(String nombreEquipo, String universidad, String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        tamanoEquipo = 0;                      // El tamanio inicial es cero
        programadores = new Programador[3];    // Crea un array para tres programadores
    }

    /**
     * Determina si el array de programadores del equipo esta lleno.
     * @return true si el equipo esta completo
     */
    boolean estaLleno() {
        return tamanoEquipo == programadores.length;
    }

    /**
     * Anade un programador al array de programadores.
     * @param programador Programador a agregar
     * @throws Exception Si el equipo ya esta completo
     */
    void agregar(Programador programador) throws Exception {
        if (estaLleno()) {
            throw new Exception("El equipo esta completo. No se pudo agregar programador.");
        }
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    /**
     * Valida un campo de texto: no debe contener digitos ni superar 20 caracteres.
     * @param campo Campo a validar
     * @throws Exception Si el campo tiene digitos o supera los 20 caracteres
     */
    static void validarCampo(String campo) throws Exception {
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre no puede tener digitos.");
            }
        }
        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 caracteres.");
        }
    }
}
