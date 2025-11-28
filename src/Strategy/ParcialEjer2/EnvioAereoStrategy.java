package Strategy.ParcialEjer2;
//espress
public class EnvioAereoStrategy implements CostoEnvioStrategy {
    private static final double TASA_FIJA_DESPEGUE = 20.00;

    @Override
    public double calcularCosto(double peso, double distancia) {
        // Fórmula: (Distancia * 1.00 USD) + (Peso * 3.00 USD) + 20.00 USD
        double costo = (distancia * 1.00) + (peso * 3.00) + TASA_FIJA_DESPEGUE;
        return costo;
    }
}