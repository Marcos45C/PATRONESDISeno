package Strategy.ParcialEjer2;
//carga pesada
public class EnvioMaritimoStrategy implements CostoEnvioStrategy {
    private static final double COSTO_FIJO_CONTENEDOR = 50.00;

    @Override
    public double calcularCosto(double peso, double distancia) {
        // Fórmula: (Distancia * 0.10 USD) + (Peso * 5.00 USD) + 50.00 USD
        double costo = (distancia * 0.10) + (peso * 5.00) + COSTO_FIJO_CONTENEDOR;
        return costo;
    }
}