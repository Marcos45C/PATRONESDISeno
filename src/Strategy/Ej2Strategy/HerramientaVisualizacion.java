package Strategy.Ej2Strategy;
import java.util.ArrayList;
import java.util.List;

/**
 * Contexto. Mantiene una referencia a la EstrategiaLayout y delega la tarea.
 */
public class HerramientaVisualizacion {
    
    // Referencia al objeto Estrategia (el algoritmo actual)
    private EstrategiaLayout estrategiaLayout;
    
    // Lista de "gráficos" (aquí representados como Strings)
    private List<String> graficos = new ArrayList<>();

    // Constructor que inicializa con una estrategia por defecto
    public HerramientaVisualizacion(EstrategiaLayout estrategiaInicial) {
        this.estrategiaLayout = estrategiaInicial;
        System.out.println("Herramienta de visualización inicializada con: " 
                            + estrategiaInicial.getClass().getSimpleName());
    }

    /**
     * Permite al cliente cambiar la estrategia en tiempo de ejecución.
     */
    public void setEstrategiaLayout(EstrategiaLayout nuevaEstrategia) {
        this.estrategiaLayout = nuevaEstrategia;
        System.out.println("\n-- Estrategia de Layout cambiada a: " 
                            + nuevaEstrategia.getClass().getSimpleName() + " --");
    }

    public void agregarGrafico(String nombreGrafico) {
        this.graficos.add(nombreGrafico);
        System.out.println("Gráfico agregado: " + nombreGrafico);
    }

    /**
     * El método que delega la ejecución del algoritmo a la estrategia actual.
     */
    public void dibujar() {
        System.out.println("\n--- Iniciando Dibujo de Gráficos ---");
        // Delegamos la lógica de distribución a la estrategia actual
        estrategiaLayout.aplicarLayout(graficos);
        System.out.println("--- Dibujo finalizado ---");
    }
}

