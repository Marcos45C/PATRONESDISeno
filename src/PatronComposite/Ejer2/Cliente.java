package PatronComposite.Ejer2;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private List<Producto> productos = new ArrayList<>(); // Almacena Componentes [6]

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    /**
     * Calcula el valor total de los productos contratados por el cliente.
     * Esta iteración es posible gracias al Polimorfismo del Patrón Composite.
     */
    public double getValorTotalContratado() {
        double total = 0;
        // Bucle for que itera y suma los valores, dependiendo del tipo de objeto
        // (Hoja o Compuesto), se aplica la lógica correspondiente.
        for (Producto p : productos) {
            total += p.getValor();
        }
        return total;
    }

    public static void main(String[] args) {
        Cliente docenteEstresado = new Cliente("Laura Gómez");

        // 1. Crear productos simples
        Producto pasaje1 = new Pasaje(2000.0);
        Producto alojamiento1 = new Hospedaje(100.0, 5); // 5 noches

        // 2. Crear un paquete (Composite) que contiene los productos simples
        PaqueteTuristico paqueteCaribe = new PaqueteTuristico();
        paqueteCaribe.add(new Pasaje(3000.0));
        paqueteCaribe.add(new Hospedaje(150.0, 7)); // 7 noches

        // 3. Crear un sub-paquete (Composición recursiva)
        PaqueteTuristico paqueteExcursion = new PaqueteTuristico();
        paqueteExcursion.add(new Pasaje(500.0));

        paqueteCaribe.add(paqueteExcursion); // Paquete dentro de otro paquete

        // 4. Agregar todo al cliente
        docenteEstresado.agregarProducto(pasaje1);
        docenteEstresado.agregarProducto(alojamiento1);
        docenteEstresado.agregarProducto(paqueteCaribe);

        double total = docenteEstresado.getValorTotalContratado();

        System.out.println("Costo del Pasaje individual: " + pasaje1.getValor());
        System.out.println("Costo del Alojamiento individual: " + alojamiento1.getValor());
        System.out.println("Costo del Paquete Caribe (con 5% desc.): " + paqueteCaribe.getValor());
        System.out.printf("\nValor total contratado por %s: %.2f\n", docenteEstresado.nombre, total);
    }
}