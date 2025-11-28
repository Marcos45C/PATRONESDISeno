package PatronComposite.Ejer2;

import java.util.ArrayList;
import java.util.List;

// PaqueteTuristico.java (Compuesto)
public class PaqueteTuristico extends Producto {

    // El paquete contiene una colección de otros Productos (Composite)
    private List<Producto> productos = new ArrayList<>();
    private static final double DESCUENTO = 0.05; // 5% [1]

    public PaqueteTuristico() {
        // Inicialización simple del paquete (el valor se calcula recursivamente)
        super(0);
    }

    public void add(Producto p) {
        this.productos.add(p);
    }

    public void remove(Producto p) {
        this.productos.remove(p);
    }

    /**
     * Calcula el valor total del paquete, sumando los valores de sus componentes
     * y aplicando el descuento del 5%.
     */
    @Override
    public double getValor() {
        double subtotal = 0;

        // Iteración recursiva sobre los hijos
        for (Producto p : productos) {
            subtotal += p.getValor();
        }

        // Aplicar el descuento del 5% sobre el costo del paquete [1]
        double valorConDescuento = subtotal * (1.0 - DESCUENTO);
        return valorConDescuento;
    }
}