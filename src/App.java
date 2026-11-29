import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Aplicación de ejemplo para el pipeline CI/CD.
 * Genera una página HTML estática que Jenkins despliega en el servidor Nginx de pruebas.
 */
public class App {

    /** Texto visible en la página. Cambiarlo permite comprobar un nuevo despliegue. */
    static final String MENSAJE = "Version 2: Desplegado por Jenkins en el entorno de pruebas.";

    /**
     * Construye el saludo del título.
     * Elimina los espacios externos y, si el nombre es nulo o vacío, usa "Jenkins".
     */
    static String titulo(String nombre) {
        String limpio = nombre == null ? "" : nombre.strip();
        return "Hola, " + (limpio.isEmpty() ? "Jenkins" : limpio);
    }

    /** Devuelve el documento HTML completo con el título y el mensaje indicados. */
    static String generarHtml(String titulo, String mensaje) {
        return """
            <!doctype html>
            <html lang="es">
            <meta charset="utf-8">
            <title>Proyecto CI/CD</title>
            <h1>%s</h1>
            <p>%s</p>
            </html>
            """.formatted(titulo, mensaje);
    }

    /**
     * Punto de entrada: escribe el HTML en la ruta recibida como primer argumento.
     * Uso: java -cp build/classes App build/site/index.html
     */
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Uso: java App <ruta-de-salida.html>");
            System.exit(2); // Código distinto de cero: Jenkins marca la etapa como fallida.
        }

        Path salida = Path.of(args[0]).toAbsolutePath();
        Files.createDirectories(salida.getParent());
        Files.writeString(salida, generarHtml(titulo("Jenkins"), MENSAJE));
        System.out.println("HTML generado en " + salida);
    }
}