package Strategy.Ej2Strategy;
public class DemoStrategy {
    public static void main(String[] args) {
        // 1. Inicializar la herramienta con una estrategia por defecto (FlowLayout)
        HerramientaVisualizacion herramienta = new HerramientaVisualizacion(new FlowLayoutStrategy());
        
        // Agregar gráficos
        herramienta.agregarGrafico("Barras");
        herramienta.agregarGrafico("Circular");
        herramienta.agregarGrafico("Líneas");
        
        // 2. Dibujar con la primera estrategia (FlowLayout)
        herramienta.dibujar();

        // 3. Cambiar la estrategia en tiempo de ejecución a BorderLayout
        herramienta.setEstrategiaLayout(new BorderLayoutStrategy());
        
        // Agregar más gráficos para ver cómo reacciona la nueva estrategia
        herramienta.agregarGrafico("Scatter");
        herramienta.agregarGrafico("Mapa");
        
        // 4. Dibujar con la nueva estrategia (BorderLayout)
        herramienta.dibujar();
    }
}
