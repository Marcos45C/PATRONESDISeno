package Strategy.ParcialEjer2;

// DemoGlobalLogic.java
import java.text.DecimalFormat;

public class DemoGlobalLogic {
    public static void main(String[] args) {

        // Formato para mostrar costos
        DecimalFormat df = new DecimalFormat("0.00 USD");

        // 1. Crear un paquete (10 kg y 100 km)
        Paquete paquete = new Paquete(10.0, 100.0);
        System.out.println("Paquete a enviar: " + paquete);

        // 2. Instanciar el contexto (CalculadorDeEnvios)
        // Se inicializa con la opción más común: Envío Terrestre
        CalculadorDeEnvios calculador = new CalculadorDeEnvios(new EnvioTerrestreStrategy());

        // 3. Asignar el envío Terrestre e imprimir el costo.
        double costoTerrestre = calculador.calcularCosto(paquete.getPesoKg(), paquete.getDistanciaKm());
        System.out.println("Costo Envío Terrestre (Standard): " + df.format(costoTerrestre));

        // 4. Cambiar dinámicamente la forma de envío a Aéreo (Express) e imprimir el nuevo costo.
        calculador.setStrategy(new EnvioAereoStrategy());
        double costoAereo = calculador.calcularCosto(paquete.getPesoKg(), paquete.getDistanciaKm());
        System.out.println("Costo Envío Aéreo (Express): " + df.format(costoAereo));

        // 5. Cambiar dinámicamente a Marítimo (Carga Pesada) e imprimir el costo final.
        calculador.setStrategy(new EnvioMaritimoStrategy());
        double costoMaritimo = calculador.calcularCosto(paquete.getPesoKg(), paquete.getDistanciaKm());
        System.out.println("Costo Envío Marítimo (Carga Pesada): " + df.format(costoMaritimo));
    }
}