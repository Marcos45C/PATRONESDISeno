package PatronComposite.Ejer2;

public class Pasaje extends Producto {
    public Pasaje(double costo) {
        super(costo);
    }

    // El valor del pasaje es su costo base.
    @Override
    public double getValor() {
        return this.valor;
    }
}