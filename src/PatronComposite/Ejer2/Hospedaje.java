package PatronComposite.Ejer2;

// Hospedaje.java (Hoja)
public class Hospedaje extends Producto {
    private int cantNoches;

    public Hospedaje(double precioPorNoche, int noches) {
        super(precioPorNoche * noches);
        this.cantNoches = noches;
    }

    // El valor del hospedaje es su costo base (ya calculado en el constructor).
    @Override
    public double getValor() {
        return this.valor;
    }
}