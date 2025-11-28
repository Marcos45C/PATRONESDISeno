package Strategy.ParcialEjer2;

public interface CostoEnvioStrategy {
    /**
     * Define el método que todas las estrategias concretas deben implementar.
     * @param peso Peso del paquete en kg.
     * @param distancia Distancia del envío en km.
     * @return El costo total del envío.
     */
    double calcularCosto(double peso, double distancia);
}