package Strategy.ParcialEjer2;

public class Paquete {
    private double pesoKg;
    private double distanciaKm;

    public Paquete(double pesoKg, double distanciaKm) {
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public double getPesoKg() { return pesoKg; }
    public double getDistanciaKm() { return distanciaKm; }

    @Override
    public String toString() {
        return "Paquete [Peso: " + pesoKg + " kg, Distancia: " + distanciaKm + " km]";
    }
}