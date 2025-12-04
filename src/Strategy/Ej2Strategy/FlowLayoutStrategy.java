package Strategy.Ej2Strategy;
import java.util.List;

/**
 * Estrategia Concreta para la distribución secuencial (FlowLayout).
 */
public class FlowLayoutStrategy implements EstrategiaLayout {
    @Override
    public void aplicarLayout(List<String> componentesVisuales) {
        System.out.println("--- Aplicando FlowLayout ---");
        System.out.print("Componentes distribuidos de izquierda a derecha: ");
        for (String componente : componentesVisuales) {
            System.out.print("[" + componente + "] ");
        }
        System.out.println("\n--------------------------");
    }
}

