package PatronBuilder.ParcialMal.ejer2;

public class Transporte {
    private final int distancia;          // Requerido
    private final int peso;                 //requerido
    private final boolean Standard;
    private final boolean Express;
    private final boolean CargaPesada;

    // Constructor privado que recibe el Builder
    Transporte(CalculadorDeEnvios builder) {
        this.distancia = builder.distancia;
        this.peso = builder.peso;
        this.Standard = builder.Standard;
        this.Express = builder.Express;
        this.CargaPesada = builder.CargaPesada;
    }


    @Override
    public String toString() {
        return "Transporte=" +
                "distancia='" + distancia + '\'' +
                ", peso=" + peso +
                ", Standard=" + Standard +
                ", Express=" + Express +
                ", CargaPesada='" + CargaPesada + '\'' +
                '}';
    }

    ///
    public static class CalculadorDeEnvios {
        private final int distancia; // requerido
        private final int peso;// requerido
        private boolean Standard = false;
        private boolean Express = false;
        private boolean CargaPesada = false;


        public CalculadorDeEnvios(int distancia, int peso) {
            this.distancia = distancia;
            this.peso = peso;
        }


        public CalculadorDeEnvios Standard() {
            this.Standard = true;
            return this;
        }
        public CalculadorDeEnvios Express() {
            this.Express = true;
            return this;
        }
        public CalculadorDeEnvios CargaPesada() {
            this.CargaPesada = true;
            return this;
        }

        public Transporte builder() {
            if (distancia == 0  | peso == 0 )  {
                throw new IllegalStateException("La distancia es obligatoria.");
            }
            return new Transporte(this);
        }
    }

}
