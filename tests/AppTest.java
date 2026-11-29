public class AppTest {

    private static int aprobadas = 0;

    /** Compara dos textos y falla con un mensaje claro si no coinciden. */
    private static void verificar(String caso, String esperado, String real) {
        if (!esperado.equals(real)) {
            throw new AssertionError(caso + ": esperado \"" + esperado + "\", recibido \"" + real + "\"");
        }
        aprobadas++;
        System.out.println("OK: " + caso);
    }

    /** Falla si la condición no se cumple. */
    private static void verificarQue(String caso, boolean condicion) {
        if (!condicion) {
            throw new AssertionError(caso + ": la condición no se cumplió");
        }
        aprobadas++;
        System.out.println("OK: " + caso);
    }

    public static void main(String[] args) {
        // Pruebas de titulo()
        verificar("nombre normal", "Hola, Error", App.titulo("Ana"));
        verificar("espacios externos", "Hola, Ana", App.titulo("  Ana  "));
        verificar("nombre nulo", "Hola, Jenkins", App.titulo(null));
        verificar("nombre vacío", "Hola, Jenkins", App.titulo("   "));

        // Pruebas de generarHtml()
        String html = App.generarHtml("Hola, Ana", "Mensaje de prueba");
        verificarQue("el HTML incluye el título", html.contains("<h1>Hola, Ana</h1>"));
        verificarQue("el HTML incluye el mensaje", html.contains("<p>Mensaje de prueba</p>"));

        System.out.println(aprobadas + " pruebas unitarias aprobadas");
    }
}