package Strategy.Ej2Strategy;
import java.util.List;

/**
 * Estrategia Concreta para la distribución posicional (BorderLayout).
 */
public class BorderLayoutStrategy implements EstrategiaLayout {
    @Override
    public void aplicarLayout(List<String> componentesVisuales) {
        System.out.println("--- Aplicando BorderLayout ---");
        if (componentesVisuales.size() >= 5) {
            // Asumiendo los 5 componentes estándar del BorderLayout (Norte, Sur, Este, Oeste, Centro)
            System.out.println("NORTE: " + componentesVisuales.get(0));
            System.out.println("SUR: " + componentesVisuales.get(1));
            System.out.println("ESTE: " + componentesVisuales.get(2));
            System.out.println("OESTE: " + componentesVisuales.get(3));
            System.out.println("CENTRO: " + componentesVisuales.get(4));
        } else {
            System.out.println("Distribución simple posicional (BorderLayout) para " + componentesVisuales.size() + " gráficos.");
        }
        System.out.println("--------------------------");
    }
}

