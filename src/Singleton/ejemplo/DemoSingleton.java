package Singleton.ejemplo;

import java.util.Date;

public class DemoSingleton {
    public static void main(String[] args) {

        System.out.println("--- Prueba del Patrón Singleton ---");

        // 1. El cliente pide la primera instancia
        RelojQueAtrasa relojA = RelojQueAtrasa.getInstance();
        Date horaA_inicial = relojA.getHora();
        System.out.println("Instancia 1 (A): Hora al inicio: " + horaA_inicial);

        // Esperamos un tiempo para que el hilo del reloj avance su hora interna
        try {
            // Dormimos 3 segundos para que el run() avance al menos una vez (sleep 2000ms)
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 2. El cliente pide la "segunda" instancia. En realidad, obtiene la misma.
        RelojQueAtrasa relojB = RelojQueAtrasa.getInstance();
        Date horaB_avanzada = relojB.getHora();
        System.out.println("Instancia 2 (B): Hora tras esperar 3s: " + horaB_avanzada);

        // Verificación de la identidad del objeto
        // En un Singleton, ambas referencias deben ser el mismo objeto en memoria.
        if (relojA == relojB) {
            System.out.println("\n✅ Éxito del Singleton: Ambas referencias son el mismo objeto.");
        } else {
            System.out.println("\n❌ Falla del Singleton: Se crearon múltiples instancias.");
        }

        // Verificación de la sincronización de la hora
        if (horaA_inicial.before(horaB_avanzada)) {
            System.out.println("✅ Sincronización: La hora consultada por B (" + horaB_avanzada.getTime() + ") es posterior a la hora inicial de A.");
        }
    }
}