package Singleton.ejemplo;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit; // Utilidad para manejo de tiempo

public class RelojQueAtrasa extends Thread {

    // 1. Referencia privada y estática para la única instancia [5]
    private static RelojQueAtrasa INSTANCIA;

    private Calendar hora;

    /**
     * 2. Constructor privado.
     * Fuerza el uso de getInstance() y prohíbe la instanciación directa [4, 5].
     */
    private RelojQueAtrasa() {
        this.hora = Calendar.getInstance();
        this.start(); // Inicia el hilo del reloj [3]
    }

    /**
     * 3. Punto de acceso global (Método estático de fábrica).
     * Devuelve la única instancia existente, creándola si es null (Lazy Initialization).
     * Nota: En un ambiente de múltiples hilos (como este, que extiende Thread [3]),
     * se podría requerir sincronización para evitar problemas [6].
     */
    public static RelojQueAtrasa getInstance() {
        if (INSTANCIA == null) {
            INSTANCIA = new RelojQueAtrasa();
        }
        return INSTANCIA;
    }

    @Override
    public void run() {
        while (true) {
            this.hora.add(Calendar.SECOND, 1);
            try {
                // Simula que el reloj atrasa durmiendo 2000ms por cada segundo avanzado [7]
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                // Manejo de excepción según la estructura original [7]
                e.printStackTrace();
            }
        }
    }

    /**
     * Devuelve la hora actual del reloj [7].
     * @return La hora actual.
     */
    public Date getHora() {
        return hora.getTime();
    }
}