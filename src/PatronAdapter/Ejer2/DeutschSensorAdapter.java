package PatronAdapter.Ejer2;

/**
 * Adaptador que convierte la interfaz de DeutschSensor a la interfaz Sensor.
 */
public class DeutschSensorAdapter implements Sensor {

    // El Adaptador mantiene una referencia al objeto Adaptee (DeutschSensor)
    private DeutschSensor deutschSensor;

    public DeutschSensorAdapter() {
        this.deutschSensor = new DeutschSensor();
    }

    @Override
    public double getTemperatura() {
        // 1. Obtiene la temperatura en Fahrenheit (del Adaptee)
        double tempFahrenheit = deutschSensor.bekommenTemperatur();

        // 2. Aplica la fórmula de conversión a Celsius: C = (F - 32) * (5/9) [1]
        double tempCelsius = (tempFahrenheit - 32) * (5.0 / 9.0);

        System.out.println("ADAPTADOR: Convirtiendo " + tempFahrenheit + " F a " + tempCelsius + " C.");

        // 3. Retorna el valor en la unidad esperada (Celsius)
        return tempCelsius;
    }

    @Override
    public double getHumedad() {
        // La humedad se delega directamente si las unidades son compatibles
        return deutschSensor.bekommenFeuchtigkeit();
    }
}