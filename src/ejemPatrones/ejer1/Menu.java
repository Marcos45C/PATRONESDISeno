package ejemPatrones.ejer1;


import java.util.Scanner;

public class Menu {
    Pedido pedido;

    public Menu(Pedido pedido) {
        this.pedido = pedido;
    }

    public void display() {
        Scanner scanner = new Scanner(System.in);
        char opcion;
        String mensajeOpciones = "Realizar acción: " +
                "a) intentarpagar, d) enviar, j) cancelar, p) estadoPedido, s) salir";

        while (true) {
            System.out.println(mensajeOpciones);
            opcion = scanner.next().charAt(0);
            switch (opcion) {
                case 'a': pedido.intentarpagar(); break;
                case 'd': pedido.enviar(); break;
                case 'j': pedido.cancelar(); break;
                case 'p': pedido.estadoPedido(); break;
                case 's': System.out.println("Hasta pronto!"); System.exit(0);
                default: System.out.println("Opcion no válida");
            }
        }
    }
}

