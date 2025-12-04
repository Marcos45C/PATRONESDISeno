package Strategy.Ej2Strategy;
import java.util.List;

/**
 * La interfaz Estrategia. Define el contrato para todos los algoritmos de layout.
 */
public interface EstrategiaLayout {
    void aplicarLayout(List<String> componentesVisuales);
}
