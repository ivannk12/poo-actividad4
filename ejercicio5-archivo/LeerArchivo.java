import java.io.*;

/**
 * Esta clase denominada LeerArchivo tiene como objetivo leer los datos presentes
 * en un archivo de texto con extension .txt utilizando un flujo de bytes
 * (FileInputStream, InputStreamReader y BufferedReader).
 * @version 1.0/2026
 */
public class LeerArchivo {

    /**
     * Lee un archivo de texto y devuelve su contenido en una cadena.
     * @param nombreArchivo Ruta del archivo de texto a leer
     * @return Contenido del archivo
     * @throws IOException Si no se puede leer el archivo
     */
    String leer(String nombreArchivo) throws IOException {
        String contenido = "";
        FileInputStream archivo = new FileInputStream(nombreArchivo);  // Flujo de datos
        InputStreamReader conversor = new InputStreamReader(archivo);  // Flujo de lectura
        BufferedReader filtro = new BufferedReader(conversor);         // Buffer de lectura
        String linea = filtro.readLine();
        while (linea != null) {
            contenido = contenido + linea + "\n"; // Acumula una linea del archivo
            linea = filtro.readLine();            // Lee la siguiente linea
        }
        filtro.close(); // Cierra el archivo
        return contenido;
    }
}
