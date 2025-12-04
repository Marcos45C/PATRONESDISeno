package Strategy.parical2Profe;

// Estrategia 1: Envío Terrestre
public class EnvioTerrestre implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        // Fórmula: (Distancia * 0.50) + (Peso * 1.50)
        return (distancia * 0.50) + (peso * 1.50);
    }
}
