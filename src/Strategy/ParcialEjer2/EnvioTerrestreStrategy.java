package Strategy.ParcialEjer2;

public class EnvioTerrestreStrategy implements CostoEnvioStrategy {
    @Override
    public double calcularCosto(double peso, double distancia) {
        // Fórmula: (Distancia * 0.50 USD) + (Peso * 1.50 USD)
        double costo = (distancia * 0.50) + (peso * 1.50);
        return costo;
    }
}