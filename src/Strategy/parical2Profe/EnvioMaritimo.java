package Strategy.parical2Profe;

// Estrategia 3: Envío Marítimo
public class EnvioMaritimo implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        // Fórmula: (Distancia * 0.10) + (Peso * 5.00) + 50.00 tasa fija
        return (distancia * 0.10) + (peso * 5.00) + 50.00;
    }
}
