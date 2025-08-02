package banco;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Esta clase simula un sistema de atención bancaria.
 * Permite gestionar una cola de clientes en espera y llevar el seguimiento
 * del cliente que está siendo atendido actualmente.
 */
public class Banco {
    /** Cola que almacena los nombres de los clientes que están esperando ser atendidos */
    private Queue<String> colaClientes = new LinkedList<>();
    /** Nombre del cliente que está siendo atendido en este momento */
    private String clienteActual = null;

    /**
     * Añade un nuevo cliente a la cola de espera del banco.
     * 
     * @param nombre El nombre del cliente que se va a agregar a la cola
     */
    public void agregarCliente(String nombre) {
        colaClientes.add(nombre);
        System.out.println("Cliente agregado: " + nombre);
    }

    /**
     * Atiende al siguiente cliente de la cola de espera.
     * Si no hay clientes esperando, muestra un mensaje y establece el cliente actual como nulo.
     * Si hay clientes en la cola, extrae el primero y lo establece como el cliente actual.
     */
    public void atenderCliente() {
        if (colaClientes.isEmpty()) {
            System.out.println("No hay clientes en espera.");
            clienteActual = null;
        } else {
            clienteActual = colaClientes.poll();
            System.out.println("Atendiendo a: " + clienteActual);
        }
    }

    /**
     * Muestra la lista de todos los clientes que están actualmente en la cola de espera.
     * Si la cola está vacía, indica que no hay ningún cliente esperando.
     */
    public void mostrarClientesEnEspera() {
        System.out.println("Clientes en espera:");
        if (colaClientes.isEmpty()) {
            System.out.println("- Ninguno");
        } else {
            for (String cliente : colaClientes) {
                System.out.println("- " + cliente);
            }
        }
    }

    /**
     * Muestra el nombre del cliente que está siendo atendido en este momento.
     * Si no hay ningún cliente en atención, muestra "Ninguno".
     */
    public void mostrarClienteActual() {
        System.out.println("Cliente actual: " + (clienteActual != null ? clienteActual : "Ninguno"));
    }
}
