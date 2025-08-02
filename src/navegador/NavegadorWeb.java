package navegador;

import java.util.Stack;

/**
 * Clase que simula el funcionamiento básico de un navegador web
 * con capacidades para visitar páginas, regresar a páginas anteriores
 * y mostrar el historial de navegación.
 */
public class NavegadorWeb {
    /** Pila que almacena las URLs de las páginas visitadas anteriormente */
    private Stack<String> historial = new Stack<>();
    /** URL de la página actual que se está visualizando */
    private String paginaActual = null;

    /**
     * Navega a una nueva página web.
     * Guarda la página actual en el historial si existe una página abierta.
     * 
     * @param url La dirección URL de la página a visitar
     */
    public void visitarPagina(String url) {
        if (paginaActual != null) {
            historial.push(paginaActual);
        }
        paginaActual = url;
        System.out.println("Visitaste: " + paginaActual);
    }

    /**
     * Regresa a la página anterior en el historial de navegación.
     * Si el historial está vacío, muestra un mensaje indicándolo.
     */
    public void regresarPaginaAnterior() {
        if (historial.isEmpty()) {
            System.out.println("No hay páginas anteriores.");
            return;
        }
        paginaActual = historial.pop();
        System.out.println("Regresaste a: " + paginaActual);
    }

    /**
     * Muestra el historial completo de navegación en orden cronológico inverso
     * (de la más reciente a la más antigua) y la página actual.
     */
    public void mostrarHistorial() {
        System.out.println("Historial:");
        for (int i = historial.size() - 1; i >= 0; i--) {
            System.out.println("- " + historial.get(i));
        }
        System.out.println("> Página actual: " + (paginaActual != null ? paginaActual : "Ninguna"));
    }
}
