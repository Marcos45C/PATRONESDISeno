package PatronAdapter.Ejer2;

// EstacionMeteorologica.java
import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {

    private List<Sensor> sensores; // El atributo espera la interfaz Target [4]

    public EstacionMeteorologica() {
        this.sensores = new ArrayList<>();
        // Agregar el Adaptador como si fuera un sensor normal
        sensores.add(new DeutschSensorAdapter());
        // Aquí se podrían agregar otros sensores que implementen Sensor (SensorXX1, SensorXX2, etc. [4])
    }

    public void verSensores() { // Método que itera sobre los sensores [4]
        System.out.println("--- Reporte de Sensores ---");
        for (Sensor sensor : sensores) {
            // La estación llama al método getTemperatura() polimórficamente
            double temp = sensor.getTemperatura();
            double hum = sensor.getHumedad();

            System.out.printf("Temperatura: %.2f C, Humedad: %.2f%%\n", temp, hum);
        }
    }

    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica();
        estacion.verSensores();
    }
}