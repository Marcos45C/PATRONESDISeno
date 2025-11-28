package TemplateMethod;
public abstract class HouseTemplate {

    // 1. EL MÉTODO PLANTILLA (SKELETON)
    // Es declarado 'final' para que las subclases no puedan sobreescribir el orden de los pasos [3].
    public final void buildHouse(){
        buildFoundation();
        buildPillars();
        buildWalls();
        buildWindows();
        System.out.println("House is built.");
    }

    // 2. PASOS INVARIANTES (Implementación Común)
    // La implementación por defecto de los cimientos y ventanas [3].
    private void buildWindows() {
        System.out.println("Building Glass Windows");
    }

    private void buildFoundation() {
        System.out.println("Building foundation with cement, iron rods and sand");
    }

    // 3. PASOS VARIANTES (Ganchos Abstractos)
    // Métodos a ser implementados obligatoriamente por las subclases [3].
    public abstract void buildWalls();
    public abstract void buildPillars();
}