package PatronBuilder.ejemplo;

public class DemoBuilder {
    public static void main(String[] args) {
        // 1. Crear una Pizza simple (solo con el campo requerido)
        Pizza pizzaSimple = new Pizza.Builder("Mediana").build();
        System.out.println("Pizza Simple: " + pizzaSimple);

        // 2. Crear una Pizza compleja usando el encadenamiento
        Pizza pizzaEspecial = new Pizza.Builder("Grande") // Constructor Builder
                .conMasaFina()     // Método opcional 1
                .conQuesoExtra()   // Método opcional 2
                .conPepino()
                .cambiarSalsa("Pesto") // Método opcional 3
                .build();           // Construir el objeto final

        System.out.println("\nPizza Especial: " + pizzaEspecial);
    }
}