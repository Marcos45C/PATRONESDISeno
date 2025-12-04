package Strategy.Ejer5;

public class DescCantidad implements EstrategiaDescuento {
    @Override
    public double calcularDescuento( double cantidad) {
        return (cantidad-(cantidad*5)/100);
    }
}

