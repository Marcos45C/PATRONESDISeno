package Strategy.Ejer5;

public class DescClienteVip implements  EstrategiaDescuento {
    @Override
    public double calcularDescuento( double cantidad) {
        return (cantidad-(cantidad*15)/100);
    }
}