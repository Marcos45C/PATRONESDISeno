package Strategy.ParcialEjer2;

public class CalculadorDeEnvios {

    // Referencia a la estrategia (puede cambiar dinámicamente)
    private CostoEnvioStrategy strategy;

    // Constructor (se puede inicializar con una estrategia por defecto)
    public CalculadorDeEnvios(CostoEnvioStrategy estrategiaInicial) {
        this.strategy = estrategiaInicial;
    }

    /**
     * Permite cambiar la estrategia dinámicamente en tiempo de ejecución.
     */
    public void setStrategy(CostoEnvioStrategy nuevaEstrategia) {
        System.out.println("\n--- Estrategia de envío cambiada ---");
        this.strategy = nuevaEstrategia;
    }

    /**
     * Delega el cálculo del costo a la estrategia configurada actualmente.
     */
    public double calcularCosto(double peso, double distancia) {
        // El Contexto delega la lógica de negocio a la Estrategia
        return strategy.calcularCosto(peso, distancia);
    }
}