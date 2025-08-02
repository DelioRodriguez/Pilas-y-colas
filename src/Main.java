import navegador.NavegadorWeb;
import banco.Banco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NavegadorWeb navegador = new NavegadorWeb();
        Banco banco = new Banco();

        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Navegador Web");
            System.out.println("2. Atención Banco");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    menuNavegador(sc, navegador);
                    break;
                case 2:
                    menuBanco(sc, banco);
                    break;
                case 0:
                    System.out.println("Gracias por usar el programa.");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    public static void menuNavegador(Scanner sc, NavegadorWeb navegador) {
        while (true) {
            System.out.println("\n--- Navegador Web ---");
            System.out.println("1. Visitar nueva página");
            System.out.println("2. Regresar página anterior");
            System.out.println("3. Mostrar historial");
            System.out.println("0. Volver al menú principal");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese URL: ");
                    String url = sc.nextLine();
                    navegador.visitarPagina(url);
                    break;
                case 2:
                    navegador.regresarPaginaAnterior();
                    break;
                case 3:
                    navegador.mostrarHistorial();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    public static void menuBanco(Scanner sc, Banco banco) {
        while (true) {
            System.out.println("\n--- Atención Banco ---");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Atender siguiente cliente");
            System.out.println("3. Mostrar clientes en espera");
            System.out.println("4. Mostrar cliente actual");
            System.out.println("0. Volver al menú principal");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del cliente: ");
                    String nombre = sc.nextLine();
                    banco.agregarCliente(nombre);
                    break;
                case 2:
                    banco.atenderCliente();
                    break;
                case 3:
                    banco.mostrarClientesEnEspera();
                    break;
                case 4:
                    banco.mostrarClienteActual();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}
