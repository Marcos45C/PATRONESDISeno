package Strategy.parical2Profe;

public  class CalculadorDeEnvios {
    // Referencia a la interfaz, no a una clase concreta
    private EstrategiaEnvio estrategia;
    // Constructor que permite definir una estrategia inicial
    public CalculadorDeEnvios(EstrategiaEnvio estrategiaInicial) {
        this.estrategia = estrategiaInicial;
    }
    // Metodo para cambiar la estrategia dinámicamente (Runtime)
    public void setEstrategia(EstrategiaEnvio nuevaEstrategia) {
        this.estrategia = nuevaEstrategia;
    }
    // El metodo que usa el cliente. Delega la lógica a la estrategia.
    public double calcular(double distancia, double peso) {
        if (estrategia == null) {
            throw new IllegalStateException("No se ha definido una estrategia de envío.");
        }
        return estrategia.calcularCosto(distancia, peso);
    }
}
