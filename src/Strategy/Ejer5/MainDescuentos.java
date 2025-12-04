package Strategy.Ejer5;



public class MainDescuentos {
    public static void main(String[] args) {
        // Datos del paquete
        double cantidad = 100; // km

        // 1. Instanciamos el contexto con la estrategia por defecto (Terrestre)
        CalculadoraDescuento calculador = new CalculadoraDescuento(new DescCantidad());
        System.out.println("Descuento CANTIDAD");
        System.out.println("total= $" + calculador.calcular(cantidad));
        System.out.println("---------------------------");
        // 2. Cambiamos dinámicamente a Aéreo
        calculador.setEstrategia(new DescPorcentualFijo());
        System.out.println("Estrategia: Descuento Porcentaje Fijo");
        System.out.println("total: $" + calculador.calcular(cantidad));
        System.out.println("---------------------------");
        // 3. Cambiamos dinámicamente a Marítimo
        calculador.setEstrategia(new DescClienteVip());
        System.out.println("Estrategia: Descuento Fijo");
        System.out.println("total: $" + calculador.calcular(cantidad));
    }
}