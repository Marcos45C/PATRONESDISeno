package Strategy.parical2Profe;

// Estrategia 2: Envío Aéreo
public class EnvioAereo implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        // Fórmula: (Distancia * 1.00) + (Peso * 3.00) + 20.00 tasa fija
        return (distancia * 1.00) + (peso * 3.00) + 20.00;
    }
}