package Strategy.Ejer5;

public class DescPorcentualFijo implements  EstrategiaDescuento {
    @Override
    public double calcularDescuento( double cantidad) {
        return (cantidad-(cantidad*10)/100);
    }
}


/*
valorProducto = 2000
descuento = 10

valorfinalD= valorProducto - (valorProducto*descuento)/100


 */
