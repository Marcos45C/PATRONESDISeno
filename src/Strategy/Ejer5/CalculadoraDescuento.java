package Strategy.Ejer5;

public  class CalculadoraDescuento {
    // Referencia a la interfaz, no a una clase concreta
    private EstrategiaDescuento estrategia;

    // Constructor que permite definir una estrategia inicial
    public CalculadoraDescuento(EstrategiaDescuento estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }
    // Metodo para cambiar la estrategia dinámicamente (Runtime)
    public void setEstrategia(EstrategiaDescuento nuevaEstrategia) {
        this.estrategia = nuevaEstrategia;
    }
    // El metodo que usa el cliente. Delega la lógica a la estrategia.
    public double calcular( double cantidad) {
        if (estrategia == null) {
            throw new IllegalStateException("No se ha definido una estrategia de envío.");
        }
        return estrategia.calcularDescuento(cantidad);
    }
}

/*
public class CarritoDeCompras {
    private PoliticaDeDescuento estrategia;
    // Suponemos que también tiene una lista de ítems y la información del cliente.
    private double totalBruto;
    private boolean esClienteVIP;
    // ... otros atributos necesarios (ítems, unidades) ...

    public CarritoDeCompras(double totalBruto, boolean esVIP) {
        this.totalBruto = totalBruto;
        this.esClienteVIP = esVIP;
        // Estrategia por defecto (quizás SinDescuento)
    }

    // Metodo para cambiar la estrategia en tiempo de ejecución (intercambiabilidad)
    public void setPolitica(PoliticaDeDescuento nuevaEstrategia) {
        this.estrategia = nuevaEstrategia;
    }

    // Lógica principal que delega el comportamiento (Contexto)
    public double calcularPrecioFinal() {
        if (estrategia == null) {
            return totalBruto;
        }
        // DELEGACIÓN: El Carrito delega la responsabilidad de calcular
        // el descuento al objeto de estrategia configurado.
        return this.estrategia.aplicarDescuento(this, totalBruto);
    }

    // Métodos accesorios para que las estrategias lean la información del carrito:
    public double getTotalBruto() { return totalBruto; }
    public boolean esVIP() { return esClienteVIP; }
    // Asumimos un método para obtener el número de unidades totales:

*/