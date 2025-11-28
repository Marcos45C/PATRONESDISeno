package PatronComposite.Ejer2;
public abstract class Producto {
    // Atributo base que todos los productos tienen.
    protected double valor;

    public Producto(double valor) {
        this.valor = valor;
    }

    // Método polimórfico clave
    public abstract double getValor();
}