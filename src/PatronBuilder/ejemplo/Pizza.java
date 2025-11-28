package PatronBuilder.ejemplo;

public class Pizza {
    private final String tamano;          // Requerido
    private final boolean masaFina;       // Opcional
    private final boolean tieneQuesoExtra; // Opcional
    private final boolean tienePepinillos; // Opcional
    private final String salsa;           // Opcional

    // Constructor privado que recibe el Builder
    private Pizza(Builder builder) {
        this.tamano = builder.tamano;
        this.masaFina = builder.masaFina;
        this.tieneQuesoExtra = builder.tieneQuesoExtra;
        this.tienePepinillos = builder.tienePepinillos;
        this.salsa = builder.salsa;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "tamano='" + tamano + '\'' +
                ", masaFina=" + masaFina +
                ", tieneQuesoExtra=" + tieneQuesoExtra +
                ", tienePepinillos=" + tienePepinillos +
                ", salsa='" + salsa + '\'' +
                '}';
    }

    // --- Clase Builder Estática Interna ---
    public static class Builder {
        // Campos que se copiarán a Pizza
        private final String tamano; // ÚNICO campo REQUERIDO
        private boolean masaFina = false;
        private boolean tienePepinillos = false;
        private boolean tieneQuesoExtra = false;
        private String salsa = "Tomate clásica";

        // Constructor del Builder que recibe parámetros REQUERIDOS
        public Builder(String tamano) {
            this.tamano = tamano;
        }

        // Métodos para establecer parámetros OPCIONALES. Devuelven 'this' para encadenamiento.
        public Builder conMasaFina() {
            this.masaFina = true;
            return this;
        }

        // Métodos para establecer parámetros OPCIONALES. Devuelven 'this' para encadenamiento.
        public Builder conPepino() {
            this.tienePepinillos = true;
            return this;
        }

        public Builder conQuesoExtra() {
            this.tieneQuesoExtra = true;
            return this;
        }

        public Builder cambiarSalsa(String nuevaSalsa) {
            this.salsa = nuevaSalsa;
            return this;
        }

        // Método FINAL para construir y devolver la instancia de Pizza
        public Pizza build() {
            if (tamano == null || tamano.isEmpty()) {
                throw new IllegalStateException("El tamaño de la pizza es obligatorio.");
            }
            return new Pizza(this);
        }
    }
}
