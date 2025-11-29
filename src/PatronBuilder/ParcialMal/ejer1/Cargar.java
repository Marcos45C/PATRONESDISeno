package PatronBuilder.ParcialMal.ejer1;

public class Cargar {
    private final boolean word;
    private final boolean excel;
    private final boolean drawio;

    // Constructor privado que recibe el Builder
    Cargar(Cargar.CalculadorDeEnvios builder) {
        this.word = builder.word;
        this.excel = builder.excel;
        this.drawio = builder.drawio;
    }


    @Override
    public String toString() {
        return "Cargar=" +

                ", word=" + word +
                ", excel=" + excel +
                ", drawio='" + drawio + '\'' +
                '}';
    }

    ///
    public static class CalculadorDeEnvios {

        private boolean word = false;
        private boolean excel = false;
        private boolean drawio = false;


        public CalculadorDeEnvios word() {
            this.word = true;
            return this;
        }

        public CalculadorDeEnvios excel() {
            this.excel = true;
            return this;
        }

        public CalculadorDeEnvios drawio() {
            this.drawio = true;
            return this;
        }

        public Cargar builder() {

            return new Cargar(this);
        }
    }

}
