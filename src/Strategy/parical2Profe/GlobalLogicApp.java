package Strategy.parical2Profe;

public class GlobalLogicApp {
    public static void main(String[] args) {
        // Datos del paquete
        double distancia = 100.0; // km
        double peso = 10.0; // kg
        System.out.println("--- Sistema de Envíos GlobalLogic ---");
        System.out.println("Paquete: " + peso + "kg viajando " + distancia +
                "km\n");
        // 1. Instanciamos el contexto con la estrategia por defecto (Terrestre)
        CalculadorDeEnvios calculador = new CalculadorDeEnvios(new
                EnvioTerrestre());
        System.out.println("Estrategia: Terrestre");
        System.out.println("Costo: $" + calculador.calcular(distancia, peso));
        System.out.println("---------------------------");
        // 2. Cambiamos dinámicamente a Aéreo
        calculador.setEstrategia(new EnvioAereo());
        System.out.println("Estrategia: Aérea (Cambio dinámico)");
        System.out.println("Costo: $" + calculador.calcular(distancia, peso));
        System.out.println("---------------------------");
        // 3. Cambiamos dinámicamente a Marítimo
        calculador.setEstrategia(new EnvioMaritimo());
        System.out.println("Estrategia: Marítima (Cambio dinámico)");
        System.out.println("Costo: $" + calculador.calcular(distancia, peso));
    }
}